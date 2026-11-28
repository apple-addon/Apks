package p355Qj;

import ai.C8531h;
import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.coroutines.Continuation;
import p402T4.C6315e;

/* JADX INFO: renamed from: Qj.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4829D0<T> implements InterfaceC4879n0<T> {

    /* JADX INFO: renamed from: a */
    public final C4881o0 f16144a;

    /* JADX INFO: renamed from: b */
    public final C6315e f16145b;

    /* JADX INFO: renamed from: Qj.D0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.SubscribedSharedFlow", m24904f = "Share.kt", m24905l = {C13449BR.spotlightTitle}, m24906m = "collect")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f16146a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C4829D0<T> f16147b;

        /* JADX INFO: renamed from: c */
        public int f16148c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C4829D0<T> c4829d0, Continuation<? super a> continuation) {
            super(continuation);
            this.f16147b = c4829d0;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f16146a = obj;
            this.f16148c |= Integer.MIN_VALUE;
            return this.f16147b.collect(null, this);
        }
    }

    public C4829D0(C4881o0 c4881o0, C6315e c6315e) {
        this.f16144a = c4881o0;
        this.f16145b = c6315e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super T> interfaceC4866h, Continuation<?> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16148c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16148c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f16146a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16148c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C4827C0 c4827c0 = new C4827C0(interfaceC4866h, this.f16145b);
            aVar.f16148c = 1;
            if (C4881o0.m7109l(this.f16144a, c4827c0, aVar) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }

    @Override // p355Qj.InterfaceC4879n0
    /* JADX INFO: renamed from: d */
    public final List<T> mo7097d() {
        return this.f16144a.mo7097d();
    }
}
