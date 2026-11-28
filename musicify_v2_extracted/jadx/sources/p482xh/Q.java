package p482xh;

import C4.f;
import O1.c;
import com.apple.android.music.ui.modal.EnumC4126u0;
import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p150gi.i;
import p308oi.l;
import p506z0.A0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6870o<T> f83967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l<W<T>, Unit> f83968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f83969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f83970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A0 f83971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final A0 f83972f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p308oi.a<Float> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Q<T> f83973a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Q<T> q2) {
            super(0);
            this.f83973a = q2;
        }

        @Override // p308oi.a
        public final Float invoke() {
            Q<T> q2 = this.f83973a;
            return Float.valueOf(q2.f83971e.p() - q2.f83967a.f84075j.a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Q(C6870o<T> draggableState, l<? super W<T>, Unit> defineValues, c density) {
        kotlin.jvm.internal.l.g(draggableState, "draggableState");
        kotlin.jvm.internal.l.g(defineValues, "defineValues");
        kotlin.jvm.internal.l.g(density, "density");
        this.f83967a = draggableState;
        this.f83968b = defineValues;
        this.f83969c = density;
        this.f83970d = new LinkedHashSet();
        this.f83971e = new A0(Log.LOG_LEVEL_OFF);
        this.f83972f = new A0(Log.LOG_LEVEL_OFF);
        f.f(new a(this));
    }

    public static Object a(Q q2, EnumC4126u0 enumC4126u0, i iVar) {
        Object objC = C4609h0.c(q2.f83967a, enumC4126u0, q2.f83967a.f84076k.a(), iVar);
        return objC == p129fi.a.COROUTINE_SUSPENDED ? objC : Unit.f62964a;
    }

    public final T b() {
        return this.f83967a.f84072g.getValue();
    }
}
