package p202ja;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import com.apple.android.music.model.subscription.MusicStatus;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.q;
import p020ai.r;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e1 implements InterfaceC1832g<MusicStatus> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g f60800a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h f60801a;

        /* JADX INFO: renamed from: ja.e1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "com.apple.android.music.preferences.SubscriptionPreferencesManager$subscriptionStatusFlow$$inlined$map$1$2", f = "SubscriptionPreferencesManager.kt", l = {50}, m = "emit")
        public static final class C0726a extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f60802a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f60803b;

            public C0726a(Continuation continuation) {
                super(continuation);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f60802a = obj;
                this.f60803b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC1833h interfaceC1833h) {
            this.f60801a = interfaceC1833h;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            C0726a c0726a;
            Object objA;
            MusicStatus musicStatus;
            if (continuation instanceof C0726a) {
                c0726a = (C0726a) continuation;
                int i10 = c0726a.f60803b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0726a.f60803b = i10 - Integer.MIN_VALUE;
                } else {
                    c0726a = new C0726a(continuation);
                }
            } else {
                c0726a = new C0726a(continuation);
            }
            Object obj2 = c0726a.f60802a;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = c0726a.f60803b;
            if (i11 == 0) {
                r.b(obj2);
                String str = (String) obj;
                a1.f60659a.getClass();
                if (str.length() == 0) {
                    musicStatus = MusicStatus.DISABLED;
                } else {
                    try {
                        objA = MusicStatus.valueOf(str);
                    } catch (Throwable th2) {
                        objA = r.a(th2);
                    }
                    Object obj3 = MusicStatus.DISABLED;
                    if (objA instanceof q.a) {
                        objA = obj3;
                    }
                    musicStatus = (MusicStatus) objA;
                }
                c0726a.f60803b = 1;
                if (this.f60801a.emit(musicStatus, c0726a) == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj2);
            }
            return Unit.f62964a;
        }
    }

    public e1(InterfaceC1832g interfaceC1832g) {
        this.f60800a = interfaceC1832g;
    }

    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super MusicStatus> interfaceC1833h, Continuation continuation) {
        Object objCollect = this.f60800a.collect(new a(interfaceC1833h), continuation);
        return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
    }
}
