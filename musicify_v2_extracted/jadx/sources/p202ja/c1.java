package p202ja;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c1 implements InterfaceC1832g<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g f60772a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h f60773a;

        /* JADX INFO: renamed from: ja.c1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "com.apple.android.music.preferences.SubscriptionPreferencesManager$cipOfferProductCodeOrNullFlow$$inlined$map$1$2", f = "SubscriptionPreferencesManager.kt", l = {50}, m = "emit")
        public static final class C0725a extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f60774a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f60775b;

            public C0725a(Continuation continuation) {
                super(continuation);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f60774a = obj;
                this.f60775b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC1833h interfaceC1833h) {
            this.f60773a = interfaceC1833h;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            C0725a c0725a;
            if (continuation instanceof C0725a) {
                c0725a = (C0725a) continuation;
                int i10 = c0725a.f60775b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0725a.f60775b = i10 - Integer.MIN_VALUE;
                } else {
                    c0725a = new C0725a(continuation);
                }
            } else {
                c0725a = new C0725a(continuation);
            }
            Object obj2 = c0725a.f60774a;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = c0725a.f60775b;
            if (i11 == 0) {
                r.b(obj2);
                String str = (String) obj;
                if (str.length() == 0) {
                    str = null;
                }
                c0725a.f60775b = 1;
                if (this.f60773a.emit(str, c0725a) == aVar) {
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

    public c1(InterfaceC1832g interfaceC1832g) {
        this.f60772a = interfaceC1832g;
    }

    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super String> interfaceC1833h, Continuation continuation) {
        Object objCollect = this.f60772a.collect(new a(interfaceC1833h), continuation);
        return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
    }
}
