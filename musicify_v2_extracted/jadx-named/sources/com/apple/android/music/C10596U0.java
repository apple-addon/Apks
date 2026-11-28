package com.apple.android.music;

import ai.C8537n;
import ai.C8541r;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p195J3.C2454F;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p625ei.C18311f;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;
import p990z6.InterfaceC25752c;

/* JADX INFO: renamed from: com.apple.android.music.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10596U0 implements InterfaceC25752c {

    /* JADX INFO: renamed from: a */
    public final String f39380a = C10596U0.class.getSimpleName();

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
    /* JADX INFO: renamed from: com.apple.android.music.U0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        DSID(1),
        DEVICE_ID(2),
        DEVICE_FPGUID(3),
        HAS_ACCOUNT(4),
        STOREFRONT_ID(5);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private final int key;

        static {
            $ENTRIES = C17167h0.m21477e(aVarArr);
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

    /* JADX INFO: renamed from: com.apple.android.music.U0$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.SSAccountProvider$getAccountValue$1", m24904f = "SSAccountProvider.kt", m24905l = {37}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: a */
        public int f39381a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f39383c;

        /* JADX INFO: renamed from: com.apple.android.music.U0$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f39384a;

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
                f39384a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f39383c = i10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C10596U0.this.new b(this.f39383c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            a aVar;
            Object l;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f39381a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                a[] aVarArrValues = a.values();
                int length = aVarArrValues.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        aVar = null;
                        break;
                    }
                    aVar = aVarArrValues[i11];
                    if (aVar.ordinal() == this.f39383c) {
                        break;
                    }
                    i11++;
                }
                int i12 = aVar == null ? -1 : a.f39384a[aVar.ordinal()];
                l = "";
                if (i12 != -1) {
                    if (i12 == 1) {
                        l = new Long(C2454F.m3864b());
                    } else if (i12 != 2 && i12 != 3) {
                        if (i12 == 4) {
                            l = "1";
                        } else {
                            if (i12 != 5) {
                                throw new C8537n();
                            }
                            this.f39381a = 1;
                            obj = mediaApi.mo30609f0(this);
                            if (obj == enumC18475a) {
                                return enumC18475a;
                            }
                        }
                    }
                }
                String str = C10596U0.this.f39380a;
                Objects.toString(l);
                return String.valueOf(l);
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            l = obj;
            String str2 = C10596U0.this.f39380a;
            Objects.toString(l);
            return String.valueOf(l);
        }
    }

    @Override // p990z6.InterfaceC25752c
    /* JADX INFO: renamed from: a */
    public final String mo15214a(int i10) {
        return (String) C4101g.m6222d(C18311f.f58862a, new b(i10, null));
    }
}
