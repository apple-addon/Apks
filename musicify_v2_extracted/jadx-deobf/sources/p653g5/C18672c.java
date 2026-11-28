package p653g5;

import ai.C8537n;
import ai.C8541r;
import androidx.room.InterfaceC9463F;
import androidx.room.InterfaceC9464G;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import p279N5.C3874b0;
import p634f5.InterfaceC18405n;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p812p5.InterfaceC21518b;

/* JADX INFO: renamed from: g5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18672c implements InterfaceC9464G, InterfaceC18405n {

    /* JADX INFO: renamed from: a */
    public final C18670a f60166a;

    /* JADX INFO: renamed from: g5.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a<T> implements InterfaceC9463F<T>, InterfaceC18405n {
        public a() {
        }

        @Override // androidx.room.InterfaceC9500s
        /* JADX INFO: renamed from: c */
        public final Object mo13856c(String str, InterfaceC21233l interfaceC21233l, AbstractC18775c abstractC18775c) {
            return C18672c.this.mo13856c(str, interfaceC21233l, abstractC18775c);
        }

        @Override // p634f5.InterfaceC18405n
        /* JADX INFO: renamed from: d */
        public final InterfaceC21050a mo24564d() {
            return C18672c.this.f60166a;
        }
    }

    /* JADX INFO: renamed from: g5.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f60168a;

        static {
            int[] iArr = new int[InterfaceC9464G.a.values().length];
            try {
                iArr[InterfaceC9464G.a.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC9464G.a.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC9464G.a.EXCLUSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f60168a = iArr;
        }
    }

    public C18672c(C18670a c18670a) {
        this.f60166a = c18670a;
    }

    @Override // androidx.room.InterfaceC9464G
    /* JADX INFO: renamed from: a */
    public final Object mo13813a(InterfaceC9464G.a aVar, InterfaceC21237p interfaceC21237p, AbstractC18781i abstractC18781i) {
        return m24794e(aVar, interfaceC21237p, abstractC18781i);
    }

    @Override // androidx.room.InterfaceC9464G
    /* JADX INFO: renamed from: b */
    public final Object mo13814b(AbstractC18781i abstractC18781i) {
        return Boolean.valueOf(this.f60166a.f60164a.mo28209C0());
    }

    @Override // androidx.room.InterfaceC9500s
    /* JADX INFO: renamed from: c */
    public final Object mo13856c(String str, InterfaceC21233l interfaceC21233l, AbstractC18775c abstractC18775c) throws Exception {
        AbstractC18674e abstractC18674eMo24558J0 = this.f60166a.mo24558J0(str);
        try {
            Object objInvoke = interfaceC21233l.invoke(abstractC18674eMo24558J0);
            abstractC18674eMo24558J0.close();
            return objInvoke;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(abstractC18674eMo24558J0, th2);
                throw th3;
            }
        }
    }

    @Override // p634f5.InterfaceC18405n
    /* JADX INFO: renamed from: d */
    public final InterfaceC21050a mo24564d() {
        return this.f60166a;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0092  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m24794e(InterfaceC9464G.a aVar, InterfaceC21237p interfaceC21237p, AbstractC18775c abstractC18775c) throws Throwable {
        C18673d c18673d;
        C18672c c18672c;
        InterfaceC21518b interfaceC21518b;
        if (abstractC18775c instanceof C18673d) {
            c18673d = (C18673d) abstractC18775c;
            int i10 = c18673d.f60173e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c18673d.f60173e = i10 - Integer.MIN_VALUE;
            } else {
                c18673d = new C18673d(this, abstractC18775c);
            }
        } else {
            c18673d = new C18673d(this, abstractC18775c);
        }
        Object obj = c18673d.f60171c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c18673d.f60173e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            InterfaceC21518b interfaceC21518b2 = this.f60166a.f60164a;
            interfaceC21518b2.mo28209C0();
            int i12 = b.f60168a[aVar.ordinal()];
            if (i12 == 1) {
                interfaceC21518b2.mo28219j0();
            } else if (i12 == 2) {
                interfaceC21518b2.mo28215M();
            } else {
                if (i12 != 3) {
                    throw new C8537n();
                }
                interfaceC21518b2.mo28210D();
            }
            try {
                a aVar2 = new a();
                c18673d.f60169a = this;
                c18673d.f60170b = interfaceC21518b2;
                c18673d.f60173e = 1;
                Object objInvoke = interfaceC21237p.invoke(aVar2, c18673d);
                if (objInvoke == enumC18475a) {
                    return enumC18475a;
                }
                c18672c = this;
                interfaceC21518b = interfaceC21518b2;
                obj = objInvoke;
            } catch (Throwable th2) {
                th = th2;
                c18672c = this;
                interfaceC21518b = interfaceC21518b2;
                interfaceC21518b.mo28217Q();
                if (!interfaceC21518b.mo28209C0()) {
                    c18672c.getClass();
                }
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC21518b = c18673d.f60170b;
            c18672c = c18673d.f60169a;
            try {
                C8541r.m11034b(obj);
            } catch (Throwable th3) {
                th = th3;
                interfaceC21518b.mo28217Q();
                if (!interfaceC21518b.mo28209C0()) {
                    c18672c.getClass();
                }
                throw th;
            }
        }
        interfaceC21518b.mo28214K();
        interfaceC21518b.mo28217Q();
        if (!interfaceC21518b.mo28209C0()) {
            c18672c.getClass();
        }
        return obj;
    }
}
