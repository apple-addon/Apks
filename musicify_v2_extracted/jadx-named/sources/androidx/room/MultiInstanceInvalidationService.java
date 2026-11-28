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
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Landroidx/room/MultiInstanceInvalidationService;", "Landroid/app/Service;", "<init>", "()V", "room-runtime_release"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class MultiInstanceInvalidationService extends Service {

    /* JADX INFO: renamed from: a */
    public int f34178a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f34179b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final RemoteCallbackListC9472b f34180c = new RemoteCallbackListC9472b();

    /* JADX INFO: renamed from: d */
    public final BinderC9471a f34181d = new BinderC9471a();

    /* JADX INFO: renamed from: androidx.room.MultiInstanceInvalidationService$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class BinderC9471a extends InterfaceC9489h.a {
        public BinderC9471a() {
            attachInterface(this, InterfaceC9489h.f34263b);
        }

        @Override // androidx.room.InterfaceC9489h
        /* JADX INFO: renamed from: D1 */
        public final void mo13824D1(int i10, String[] tables) {
            C19981l.m26525g(tables, "tables");
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (multiInstanceInvalidationService.f34180c) {
                try {
                    String str = (String) multiInstanceInvalidationService.f34179b.get(Integer.valueOf(i10));
                    if (str == null) {
                        return;
                    }
                    int iBeginBroadcast = multiInstanceInvalidationService.f34180c.beginBroadcast();
                    for (int i11 = 0; i11 < iBeginBroadcast; i11++) {
                        try {
                            Object broadcastCookie = multiInstanceInvalidationService.f34180c.getBroadcastCookie(i11);
                            C19981l.m26523e(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                            Integer num = (Integer) broadcastCookie;
                            int iIntValue = num.intValue();
                            String str2 = (String) multiInstanceInvalidationService.f34179b.get(num);
                            if (i10 != iIntValue && str.equals(str2)) {
                                try {
                                    multiInstanceInvalidationService.f34180c.getBroadcastItem(i11).mo13850d0(tables);
                                    Unit unit = Unit.f64582a;
                                } catch (RemoteException unused) {
                                }
                            }
                        } catch (Throwable th2) {
                            multiInstanceInvalidationService.f34180c.finishBroadcast();
                            throw th2;
                        }
                    }
                    multiInstanceInvalidationService.f34180c.finishBroadcast();
                    Unit unit2 = Unit.f64582a;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        @Override // androidx.room.InterfaceC9489h
        /* JADX INFO: renamed from: H3 */
        public final void mo13825H3(InterfaceC9488g callback, int i10) {
            C19981l.m26525g(callback, "callback");
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (multiInstanceInvalidationService.f34180c) {
                multiInstanceInvalidationService.f34180c.unregister(callback);
            }
        }

        @Override // androidx.room.InterfaceC9489h
        /* JADX INFO: renamed from: u2 */
        public final int mo13826u2(InterfaceC9488g callback, String str) {
            C19981l.m26525g(callback, "callback");
            int i10 = 0;
            if (str == null) {
                return 0;
            }
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (multiInstanceInvalidationService.f34180c) {
                try {
                    int i11 = multiInstanceInvalidationService.f34178a + 1;
                    multiInstanceInvalidationService.f34178a = i11;
                    if (multiInstanceInvalidationService.f34180c.register(callback, Integer.valueOf(i11))) {
                        multiInstanceInvalidationService.f34179b.put(Integer.valueOf(i11), str);
                        i10 = i11;
                    } else {
                        multiInstanceInvalidationService.f34178a--;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return i10;
        }
    }

    /* JADX INFO: renamed from: androidx.room.MultiInstanceInvalidationService$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class RemoteCallbackListC9472b extends RemoteCallbackList<InterfaceC9488g> {
        public RemoteCallbackListC9472b() {
        }

        @Override // android.os.RemoteCallbackList
        public final void onCallbackDied(IInterface iInterface, Object cookie) {
            InterfaceC9488g callback = (InterfaceC9488g) iInterface;
            C19981l.m26525g(callback, "callback");
            C19981l.m26525g(cookie, "cookie");
            MultiInstanceInvalidationService.this.f34179b.remove((Integer) cookie);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        C19981l.m26525g(intent, "intent");
        return this.f34181d;
    }
}
