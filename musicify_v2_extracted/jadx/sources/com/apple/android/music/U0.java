package com.apple.android.music;

import Nj.C1699g;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U0 implements p512z6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38224a = U0.class.getSimpleName();

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.apple.android.music.U0$a[], still in use, count: 1, list:
      (r0v1 com.apple.android.music.U0$a[]) from 0x0039: INVOKE (r0v1 com.apple.android.music.U0$a[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:58)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        DSID(1),
        DEVICE_ID(2),
        DEVICE_FPGUID(3),
        HAS_ACCOUNT(4),
        STOREFRONT_ID(5);

        private static final /* synthetic */ p169hi.a $ENTRIES;
        private final int key;

        static {
            $ENTRIES = C4609h0.e(aVarArr);
        }

        public a(int i10) {
            super(str, i);
            this.key = i10;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.SSAccountProvider$getAccountValue$1", f = "SSAccountProvider.kt", l = {37}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38225a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f38227c;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f38228a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.DSID.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.DEVICE_ID.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.DEVICE_FPGUID.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[a.HAS_ACCOUNT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[a.STOREFRONT_ID.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f38228a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f38227c = i10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return U0.this.new b(this.f38227c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super String> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar;
            Object l;
            p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f38225a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                a[] aVarArrValues = a.values();
                int length = aVarArrValues.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        aVar = null;
                        break;
                    }
                    aVar = aVarArrValues[i11];
                    if (aVar.ordinal() == this.f38227c) {
                        break;
                    }
                    i11++;
                }
                int i12 = aVar == null ? -1 : a.f38228a[aVar.ordinal()];
                l = "";
                if (i12 != -1) {
                    if (i12 == 1) {
                        l = new Long(J3.F.b());
                    } else if (i12 != 2 && i12 != 3) {
                        if (i12 == 4) {
                            l = "1";
                        } else {
                            if (i12 != 5) {
                                throw new p020ai.n();
                            }
                            this.f38225a = 1;
                            obj = mediaApi.f0(this);
                            if (obj == aVar2) {
                                return aVar2;
                            }
                        }
                    }
                }
                String str = U0.this.f38224a;
                Objects.toString(l);
                return String.valueOf(l);
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            l = obj;
            String str2 = U0.this.f38224a;
            Objects.toString(l);
            return String.valueOf(l);
        }
    }

    @Override // p512z6.c
    public final String a(int i10) {
        return (String) C1699g.d(p108ei.f.f57341a, new b(i10, null));
    }
}
