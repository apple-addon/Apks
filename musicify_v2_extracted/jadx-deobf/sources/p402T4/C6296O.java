package p402T4;

import ai.C8541r;
import androidx.paging.AbstractC9335o0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.C4828D;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: T4.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6296O implements InterfaceC4864g<C6355y> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4828D f21138a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f21139b;

    /* JADX INFO: renamed from: T4.O$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4866h f21140a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f21141b;

        /* JADX INFO: renamed from: T4.O$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$lambda$5$$inlined$map$1$2", m24904f = "PageFetcherSnapshot.kt", m24905l = {C13449BR.isExplicit}, m24906m = "emit")
        public static final class C26027a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Object f21142a;

            /* JADX INFO: renamed from: b */
            public int f21143b;

            public C26027a(Continuation continuation) {
                super(continuation);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f21142a = obj;
                this.f21143b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC4866h interfaceC4866h, int i10) {
            this.f21140a = interfaceC4866h;
            this.f21141b = i10;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            C26027a c26027a;
            if (continuation instanceof C26027a) {
                c26027a = (C26027a) continuation;
                int i10 = c26027a.f21143b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c26027a.f21143b = i10 - Integer.MIN_VALUE;
                } else {
                    c26027a = new C26027a(continuation);
                }
            } else {
                c26027a = new C26027a(continuation);
            }
            Object obj2 = c26027a.f21142a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c26027a.f21143b;
            if (i11 == 0) {
                C8541r.m11034b(obj2);
                C6355y c6355y = new C6355y(this.f21141b, (AbstractC9335o0) obj);
                c26027a.f21143b = 1;
                if (this.f21140a.emit(c6355y, c26027a) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj2);
            }
            return Unit.f64582a;
        }
    }

    public C6296O(C4828D c4828d, int i10) {
        this.f21138a = c4828d;
        this.f21139b = i10;
    }

    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super C6355y> interfaceC4866h, Continuation continuation) {
        Object objCollect = this.f21138a.collect(new a(interfaceC4866h, this.f21139b), continuation);
        return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
    }
}
