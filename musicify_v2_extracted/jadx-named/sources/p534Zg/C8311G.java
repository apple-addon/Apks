package p534Zg;

import ai.C8541r;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p551ah.C8515a;
import p551ah.InterfaceC8517c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Zg.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "com.google.firebase.sessions.SessionLifecycleClient$sendLifecycleEvents$1", m24904f = "SessionLifecycleClient.kt", m24905l = {C13449BR.fullName}, m24906m = "invokeSuspend")
public final class C8311G extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f28875a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8310F f28876b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ArrayList f28877c;

    /* JADX INFO: renamed from: Zg.G$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return C13017o.m16732g(Long.valueOf(((Message) t9).getWhen()), Long.valueOf(((Message) t10).getWhen()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8311G(C8310F c8310f, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f28876b = c8310f;
        this.f28877c = arrayList;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C8311G(this.f28876b, this.f28877c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C8311G) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f28875a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C8515a c8515a = C8515a.f29489a;
            this.f28875a = 1;
            obj = c8515a.m11025b(this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        Map map = (Map) obj;
        if (!map.isEmpty()) {
            Collection collectionValues = map.values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC8517c) it.next()).mo11026a()) {
                        ArrayList arrayList = this.f28877c;
                        C8310F c8310f = this.f28876b;
                        for (Message message : C10083v.m14418E0(C10083v.m14444Z(C10076o.m14392v(C8310F.m10860a(c8310f, arrayList, 2), C8310F.m10860a(c8310f, arrayList, 1))), new a())) {
                            Messenger messenger = c8310f.f28870b;
                            LinkedBlockingDeque<Message> linkedBlockingDeque = c8310f.f28871c;
                            if (messenger != null) {
                                try {
                                    int i11 = message.what;
                                    messenger.send(message);
                                } catch (RemoteException unused) {
                                    int i12 = message.what;
                                    if (linkedBlockingDeque.offer(message)) {
                                        linkedBlockingDeque.size();
                                    }
                                }
                            } else if (linkedBlockingDeque.offer(message)) {
                                int i13 = message.what;
                                linkedBlockingDeque.size();
                            } else {
                                int i14 = message.what;
                            }
                        }
                        break;
                    }
                }
            }
        }
        return Unit.f64582a;
    }
}
