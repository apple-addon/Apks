package p402T4;

import androidx.paging.C9286H;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;
import p537Zj.C8348c;

/* JADX INFO: renamed from: T4.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.PageFetcherSnapshot", m24904f = "PageFetcherSnapshot.kt", m24905l = {647, 658, C13449BR.stationProviderName, C13449BR.subtitle, 679, 720, 472, 741, 495, 521, 752}, m24906m = "doLoad")
public final class C6299S extends AbstractC18775c {

    /* JADX INFO: renamed from: H */
    public int f21158H;

    /* JADX INFO: renamed from: a */
    public C9286H f21159a;

    /* JADX INFO: renamed from: b */
    public EnumC6285D f21160b;

    /* JADX INFO: renamed from: c */
    public C6355y f21161c;

    /* JADX INFO: renamed from: d */
    public Object f21162d;

    /* JADX INFO: renamed from: e */
    public Object f21163e;

    /* JADX INFO: renamed from: f */
    public Object f21164f;

    /* JADX INFO: renamed from: g */
    public Object f21165g;

    /* JADX INFO: renamed from: h */
    public Object f21166h;

    /* JADX INFO: renamed from: j */
    public Object f21167j;

    /* JADX INFO: renamed from: k */
    public Object f21168k;

    /* JADX INFO: renamed from: l */
    public C8348c f21169l;

    /* JADX INFO: renamed from: x */
    public /* synthetic */ Object f21170x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ C9286H<Object, Object> f21171y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6299S(C9286H<Object, Object> c9286h, Continuation<? super C6299S> continuation) {
        super(continuation);
        this.f21171y = c9286h;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f21170x = obj;
        this.f21158H |= Integer.MIN_VALUE;
        return C9286H.m13129b(this.f21171y, null, null, this);
    }
}
