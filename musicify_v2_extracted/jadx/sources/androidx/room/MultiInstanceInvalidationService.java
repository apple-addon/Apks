package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/room/MultiInstanceInvalidationService;", "Landroid/app/Service;", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MultiInstanceInvalidationService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f33665b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f33666c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f33667d = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends InterfaceC2974h.a {
        public a() {
            attachInterface(this, InterfaceC2974h.f33748b);
        }

        @Override // androidx.room.InterfaceC2974h
        public final void D1(int i10, String[] tables) {
            kotlin.jvm.internal.l.g(tables, "tables");
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (multiInstanceInvalidationService.f33666c) {
                try {
                    String str = (String) multiInstanceInvalidationService.f33665b.get(Integer.valueOf(i10));
                    if (str == null) {
                        return;
                    }
                    int iBeginBroadcast = multiInstanceInvalidationService.f33666c.beginBroadcast();
                    for (int i11 = 0; i11 < iBeginBroadcast; i11++) {
                        try {
                            Object broadcastCookie = multiInstanceInvalidationService.f33666c.getBroadcastCookie(i11);
                            kotlin.jvm.internal.l.e(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                            Integer num = (Integer) broadcastCookie;
                            int iIntValue = num.intValue();
                            String str2 = (String) multiInstanceInvalidationService.f33665b.get(num);
                            if (i10 != iIntValue && str.equals(str2)) {
                                try {
                                    multiInstanceInvalidationService.f33666c.getBroadcastItem(i11).d0(tables);
                                    Unit unit = Unit.f62964a;
                                } catch (RemoteException unused) {
                                }
                            }
                        } catch (Throwable th2) {
                            multiInstanceInvalidationService.f33666c.finishBroadcast();
                            throw th2;
                        }
                    }
                    multiInstanceInvalidationService.f33666c.finishBroadcast();
                    Unit unit2 = Unit.f62964a;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        @Override // androidx.room.InterfaceC2974h
        public final void H3(InterfaceC2973g callback, int i10) {
            kotlin.jvm.internal.l.g(callback, "callback");
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (multiInstanceInvalidationService.f33666c) {
                multiInstanceInvalidationService.f33666c.unregister(callback);
            }
        }

        @Override // androidx.room.InterfaceC2974h
        public final int u2(InterfaceC2973g callback, String str) {
            kotlin.jvm.internal.l.g(callback, "callback");
            int i10 = 0;
            if (str == null) {
                return 0;
            }
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (multiInstanceInvalidationService.f33666c) {
                try {
                    int i11 = multiInstanceInvalidationService.f33664a + 1;
                    multiInstanceInvalidationService.f33664a = i11;
                    if (multiInstanceInvalidationService.f33666c.register(callback, Integer.valueOf(i11))) {
                        multiInstanceInvalidationService.f33665b.put(Integer.valueOf(i11), str);
                        i10 = i11;
                    } else {
                        multiInstanceInvalidationService.f33664a--;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return i10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends RemoteCallbackList<InterfaceC2973g> {
        public b() {
        }

        @Override // android.os.RemoteCallbackList
        public final void onCallbackDied(IInterface iInterface, Object cookie) {
            InterfaceC2973g callback = (InterfaceC2973g) iInterface;
            kotlin.jvm.internal.l.g(callback, "callback");
            kotlin.jvm.internal.l.g(cookie, "cookie");
            MultiInstanceInvalidationService.this.f33665b.remove((Integer) cookie);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        kotlin.jvm.internal.l.g(intent, "intent");
        return this.f33667d;
    }
}
