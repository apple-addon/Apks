package p597d6;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p483X5.C7663b;
import p483X5.InterfaceC7664c;
import p523Z5.InterfaceC8222i;
import p577c6.C10147m;
import p688i6.C19102g;
import p688i6.C19106k;

/* JADX INFO: renamed from: d6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "coil.intercept.EngineInterceptor", m24904f = "EngineInterceptor.kt", m24905l = {C13449BR.isActionModeActive}, m24906m = "decode")
public final class C18053b extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C18052a f58088a;

    /* JADX INFO: renamed from: b */
    public C10147m f58089b;

    /* JADX INFO: renamed from: c */
    public C7663b f58090c;

    /* JADX INFO: renamed from: d */
    public C19102g f58091d;

    /* JADX INFO: renamed from: e */
    public Object f58092e;

    /* JADX INFO: renamed from: f */
    public C19106k f58093f;

    /* JADX INFO: renamed from: g */
    public InterfaceC7664c f58094g;

    /* JADX INFO: renamed from: h */
    public InterfaceC8222i f58095h;

    /* JADX INFO: renamed from: j */
    public int f58096j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object f58097k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C18052a f58098l;

    /* JADX INFO: renamed from: x */
    public int f58099x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18053b(C18052a c18052a, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f58098l = c18052a;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f58097k = obj;
        this.f58099x |= Integer.MIN_VALUE;
        return C18052a.m24066b(this.f58098l, null, null, null, null, null, null, this);
    }
}
