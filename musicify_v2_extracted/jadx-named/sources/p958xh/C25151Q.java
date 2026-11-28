package p958xh;

import com.apple.android.music.p586ui.modal.EnumC15469u0;
import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p295O1.InterfaceC4289c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.C25506A0;

/* JADX INFO: renamed from: xh.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25151Q<T> {

    /* JADX INFO: renamed from: a */
    public final C25175o<T> f85825a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<C25156W<T>, Unit> f85826b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4289c f85827c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashSet f85828d;

    /* JADX INFO: renamed from: e */
    public final C25506A0 f85829e;

    /* JADX INFO: renamed from: f */
    public final C25506A0 f85830f;

    /* JADX INFO: renamed from: xh.Q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<Float> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C25151Q<T> f85831a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C25151Q<T> c25151q) {
            super(0);
            this.f85831a = c25151q;
        }

        @Override // p803oi.InterfaceC21222a
        public final Float invoke() {
            C25151Q<T> c25151q = this.f85831a;
            return Float.valueOf(c25151q.f85829e.mo31950p() - c25151q.f85825a.f85933j.mo31756a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C25151Q(C25175o<T> draggableState, InterfaceC21233l<? super C25156W<T>, Unit> defineValues, InterfaceC4289c density) {
        C19981l.m26525g(draggableState, "draggableState");
        C19981l.m26525g(defineValues, "defineValues");
        C19981l.m26525g(density, "density");
        this.f85825a = draggableState;
        this.f85826b = defineValues;
        this.f85827c = density;
        this.f85828d = new LinkedHashSet();
        this.f85829e = new C25506A0(Log.LOG_LEVEL_OFF);
        this.f85830f = new C25506A0(Log.LOG_LEVEL_OFF);
        C0558f.m1091f(new a(this));
    }

    /* JADX INFO: renamed from: a */
    public static Object m31287a(C25151Q c25151q, EnumC15469u0 enumC15469u0, AbstractC18781i abstractC18781i) {
        Object objM21475c = C17167h0.m21475c(c25151q.f85825a, enumC15469u0, c25151q.f85825a.f85934k.mo31756a(), abstractC18781i);
        return objM21475c == EnumC18475a.COROUTINE_SUSPENDED ? objM21475c : Unit.f64582a;
    }

    /* JADX INFO: renamed from: b */
    public final T m31288b() {
        return this.f85825a.f85930g.getValue();
    }
}
