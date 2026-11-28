package p355Qj;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.google.android.gms.internal.measurement.C17183j2;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p376Rj.C5508w;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Qj.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4894v implements InterfaceC4864g<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4864g f16420a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18781i f16421b;

    /* JADX INFO: renamed from: Qj.v$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", m24904f = "Emitters.kt", m24905l = {110, C13449BR.downloaded, 124}, m24906m = "collect")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f16422a;

        /* JADX INFO: renamed from: b */
        public int f16423b;

        /* JADX INFO: renamed from: d */
        public Object f16425d;

        /* JADX INFO: renamed from: e */
        public InterfaceC4866h f16426e;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f16422a = obj;
            this.f16423b |= Integer.MIN_VALUE;
            return C4894v.this.collect(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4894v(InterfaceC4864g interfaceC4864g, InterfaceC21238q interfaceC21238q) {
        this.f16420a = interfaceC4864g;
        this.f16421b = (AbstractC18781i) interfaceC21238q;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v5, types: [gi.i, oi.q] */
    /* JADX WARN: Type inference failed for: r9v3, types: [gi.i, oi.q] */
    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super Object> interfaceC4866h, Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        C5508w c5508w;
        C5508w c5508w2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16423b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16423b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f16422a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16423b;
        try {
            try {
                if (i11 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4864g interfaceC4864g = this.f16420a;
                    aVar.f16425d = this;
                    aVar.f16426e = interfaceC4866h;
                    aVar.f16423b = 1;
                    if (interfaceC4864g.collect(interfaceC4866h, aVar) != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i11 != 1) {
                    if (i11 == 2) {
                        Throwable th2 = (Throwable) aVar.f16425d;
                        C8541r.m11034b(obj);
                        throw th2;
                    }
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5508w2 = (C5508w) aVar.f16425d;
                    try {
                        C8541r.m11034b(obj);
                        c5508w2.releaseIntercepted();
                        return Unit.f64582a;
                    } catch (Throwable th3) {
                        th = th3;
                        c5508w2.releaseIntercepted();
                        throw th;
                    }
                }
                interfaceC4866h = aVar.f16426e;
                this = (C4894v) aVar.f16425d;
                C8541r.m11034b(obj);
                ?? r10 = this.f16421b;
                aVar.f16425d = c5508w;
                aVar.f16426e = null;
                aVar.f16423b = 3;
                if (r10.invoke(c5508w, null, aVar) != enumC18475a) {
                    c5508w2 = c5508w;
                    c5508w2.releaseIntercepted();
                    return Unit.f64582a;
                }
            } catch (Throwable th4) {
                th = th4;
                c5508w2 = c5508w;
                c5508w2.releaseIntercepted();
                throw th;
            }
            c5508w = new C5508w(interfaceC4866h, aVar.getContext());
        } catch (Throwable th5) {
            C4894v c4894v = this;
            C4831E0 c4831e0 = new C4831E0(th5);
            ?? r11 = c4894v.f16421b;
            aVar.f16425d = th5;
            aVar.f16426e = null;
            aVar.f16423b = 2;
            if (C17183j2.m21552c(c4831e0, r11, th5, aVar) != enumC18475a) {
                throw th5;
            }
        }
        return enumC18475a;
    }
}
