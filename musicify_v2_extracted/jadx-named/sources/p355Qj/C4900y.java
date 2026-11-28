package p355Qj;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p376Rj.C5508w;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Qj.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4900y implements InterfaceC4864g<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18781i f16454a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4864g f16455b;

    /* JADX INFO: renamed from: Qj.y$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1", m24904f = "Emitters.kt", m24905l = {112, C13449BR.displayTextTitle}, m24906m = "collect")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f16456a;

        /* JADX INFO: renamed from: b */
        public int f16457b;

        /* JADX INFO: renamed from: d */
        public C4900y f16459d;

        /* JADX INFO: renamed from: e */
        public InterfaceC4866h f16460e;

        /* JADX INFO: renamed from: f */
        public C5508w f16461f;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f16456a = obj;
            this.f16457b |= Integer.MIN_VALUE;
            return C4900y.this.collect(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4900y(InterfaceC4864g interfaceC4864g, InterfaceC21237p interfaceC21237p) {
        this.f16454a = (AbstractC18781i) interfaceC21237p;
        this.f16455b = interfaceC4864g;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        if (r5.collect(r6, r0) == r1) goto L27;
     */
    /* JADX WARN: Type inference failed for: r2v2, types: [gi.i, oi.p] */
    @Override // p355Qj.InterfaceC4864g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object collect(InterfaceC4866h<? super Object> interfaceC4866h, Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        C5508w c5508w;
        C4900y c4900y;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16457b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16457b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f16456a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16457b;
        if (i11 != 0) {
            if (i11 == 1) {
                c5508w = aVar.f16461f;
                interfaceC4866h = aVar.f16460e;
                c4900y = aVar.f16459d;
                try {
                    C8541r.m11034b(obj);
                    c5508w.releaseIntercepted();
                    InterfaceC4864g interfaceC4864g = c4900y.f16455b;
                    aVar.f16459d = null;
                    aVar.f16460e = null;
                    aVar.f16461f = null;
                    aVar.f16457b = 2;
                } catch (Throwable th2) {
                    th = th2;
                    c5508w.releaseIntercepted();
                    throw th;
                }
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        C5508w c5508w2 = new C5508w(interfaceC4866h, aVar.getContext());
        try {
            ?? r10 = this.f16454a;
            aVar.f16459d = this;
            aVar.f16460e = interfaceC4866h;
            aVar.f16461f = c5508w2;
            aVar.f16457b = 1;
            if (r10.invoke(c5508w2, aVar) != enumC18475a) {
                c4900y = this;
                c5508w = c5508w2;
                c5508w.releaseIntercepted();
                InterfaceC4864g interfaceC4864g2 = c4900y.f16455b;
                aVar.f16459d = null;
                aVar.f16460e = null;
                aVar.f16461f = null;
                aVar.f16457b = 2;
            }
            return enumC18475a;
        } catch (Throwable th3) {
            th = th3;
            c5508w = c5508w2;
            c5508w.releaseIntercepted();
            throw th;
        }
    }
}
