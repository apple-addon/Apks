package p355Qj;

import ai.C8541r;
import bi.C10083v;
import ci.C10359b;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import p035Bd.C0354c;
import p150H.C1787a;
import p292Nj.C4075S;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Qj.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4897w0 implements InterfaceC4893u0 {

    /* JADX INFO: renamed from: a */
    public final long f16443a;

    /* JADX INFO: renamed from: Qj.w0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", m24904f = "SharingStarted.kt", m24905l = {C13449BR.hideSeparator, C13449BR.hideTitle, C13449BR.highlighted, C13449BR.hometown, C13449BR.horizontalMarginOverride}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super EnumC4889s0>, Integer, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f16444a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f16445b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ int f16446c;

        public a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super EnumC4889s0> interfaceC4866h, Integer num, Continuation<? super Unit> continuation) {
            int iIntValue = num.intValue();
            a aVar = C4897w0.this.new a(continuation);
            aVar.f16445b = interfaceC4866h;
            aVar.f16446c = iIntValue;
            return aVar.invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0067 A[PHI: r1
          0x0067: PHI (r1v3 Qj.h) = (r1v2 Qj.h), (r1v6 Qj.h) binds: [B:25:0x0064, B:13:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
        
            if (r1.emit(r11, r10) == r0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
        
            if (r1.emit(r11, r10) == r0) goto L32;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC4866h interfaceC4866h;
            EnumC4889s0 enumC4889s0;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f16444a;
            C4897w0 c4897w0 = C4897w0.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                interfaceC4866h = this.f16445b;
                if (this.f16446c > 0) {
                    EnumC4889s0 enumC4889s1 = EnumC4889s0.START;
                    this.f16444a = 1;
                } else {
                    long j10 = c4897w0.f16443a;
                    this.f16445b = interfaceC4866h;
                    this.f16444a = 2;
                    if (C4075S.m6178b(j10, this) != enumC18475a) {
                        c4897w0.getClass();
                        enumC4889s0 = EnumC4889s0.STOP;
                        this.f16445b = interfaceC4866h;
                        this.f16444a = 3;
                        if (interfaceC4866h.emit(enumC4889s0, this) != enumC18475a) {
                            c4897w0.getClass();
                            this.f16445b = interfaceC4866h;
                            this.f16444a = 4;
                            if (C4075S.m6178b(Long.MAX_VALUE, this) != enumC18475a) {
                                EnumC4889s0 enumC4889s2 = EnumC4889s0.STOP_AND_RESET_REPLAY_CACHE;
                                this.f16445b = null;
                                this.f16444a = 5;
                            }
                        }
                    }
                }
                return enumC18475a;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    interfaceC4866h = this.f16445b;
                    C8541r.m11034b(obj);
                    c4897w0.getClass();
                    enumC4889s0 = EnumC4889s0.STOP;
                    this.f16445b = interfaceC4866h;
                    this.f16444a = 3;
                    if (interfaceC4866h.emit(enumC4889s0, this) != enumC18475a) {
                        c4897w0.getClass();
                        this.f16445b = interfaceC4866h;
                        this.f16444a = 4;
                        if (C4075S.m6178b(Long.MAX_VALUE, this) != enumC18475a) {
                        }
                    }
                    return enumC18475a;
                }
                if (i10 == 3) {
                    interfaceC4866h = this.f16445b;
                    C8541r.m11034b(obj);
                    c4897w0.getClass();
                    this.f16445b = interfaceC4866h;
                    this.f16444a = 4;
                    if (C4075S.m6178b(Long.MAX_VALUE, this) != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i10 == 4) {
                    interfaceC4866h = this.f16445b;
                    C8541r.m11034b(obj);
                } else if (i10 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                EnumC4889s0 enumC4889s3 = EnumC4889s0.STOP_AND_RESET_REPLAY_CACHE;
                this.f16445b = null;
                this.f16444a = 5;
            }
            C8541r.m11034b(obj);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Qj.w0$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$2", m24904f = "SharingStarted.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<EnumC4889s0, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f16448a;

        public b() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(2, continuation);
            bVar.f16448a = obj;
            return bVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(EnumC4889s0 enumC4889s0, Continuation<? super Boolean> continuation) {
            return ((b) create(enumC4889s0, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return Boolean.valueOf(((EnumC4889s0) this.f16448a) != EnumC4889s0.START);
        }
    }

    public C4897w0(long j10) {
        this.f16443a = j10;
        if (j10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("stopTimeout(" + j10 + " ms) cannot be negative").toString());
    }

    @Override // p355Qj.InterfaceC4893u0
    /* JADX INFO: renamed from: b */
    public final InterfaceC4864g<EnumC4889s0> mo1723b(InterfaceC4899x0<Integer> interfaceC4899x0) {
        return C12947Q0.m16685o(new C4832F(C12947Q0.m16670H(interfaceC4899x0, new a(null)), new b(2, null)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4897w0) {
            return this.f16443a == ((C4897w0) obj).f16443a;
        }
        return false;
    }

    @IgnoreJRERequirement
    public final int hashCode() {
        return Long.hashCode(Long.MAX_VALUE) + (Long.hashCode(this.f16443a) * 31);
    }

    public final String toString() {
        C10359b c10359b = new C10359b(2);
        long j10 = this.f16443a;
        if (j10 > 0) {
            c10359b.add("stopTimeout=" + j10 + "ms");
        }
        return C1787a.m3020f(new StringBuilder("SharingStarted.WhileSubscribed("), C10083v.m14454j0(C0354c.m560d(c10359b), null, null, null, null, 63), ')');
    }
}
