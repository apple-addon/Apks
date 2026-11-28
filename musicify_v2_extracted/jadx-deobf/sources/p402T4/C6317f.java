package p402T4;

import ai.C8541r;
import androidx.paging.C9302W;
import androidx.paging.C9347z;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.C4894v;
import p355Qj.C4900y;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: T4.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6317f<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4866h f21246a;

    /* JADX INFO: renamed from: T4.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.paging.CachedPagingDataKt$cachedIn$$inlined$map$1$2", m24904f = "CachedPagingData.kt", m24905l = {C13449BR.isExplicit}, m24906m = "emit")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f21247a;

        /* JADX INFO: renamed from: b */
        public int f21248b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f21247a = obj;
            this.f21248b |= Integer.MIN_VALUE;
            return C6317f.this.emit(null, this);
        }
    }

    public C6317f(InterfaceC4866h interfaceC4866h) {
        this.f21246a = interfaceC4866h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f21248b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f21248b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f21247a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f21248b;
        if (i11 == 0) {
            C8541r.m11034b(obj2);
            C6288G c6288g = (C6288G) obj;
            C4894v c4894v = new C4894v(new C4900y(c6288g.f21113b.f33211e, new C6286E(c6288g, null)), new C6287F(c6288g, null));
            C9302W<T> c9302w = c6288g.f21112a;
            C9302W c9302w2 = new C9302W(c4894v, c9302w.f33135b, c9302w.f33136c, new C9347z(c6288g));
            aVar.f21248b = 1;
            if (this.f21246a.emit(c9302w2, aVar) == enumC18475a) {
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
