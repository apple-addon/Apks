package androidx.paging;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.paging.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.SeparatorState", m24904f = "Separators.kt", m24905l = {C13449BR.nrPlayShareParticipantsText, C13449BR.secondarySubTitle, 382, 388, C13449BR.sidePadding, C13449BR.sourceData, C13449BR.textColor, C13449BR.timeCaption, C13449BR.transportButtonColorStates, 464}, m24906m = "onInsert")
public final class C9327k0 extends AbstractC18775c {

    /* JADX INFO: renamed from: H */
    public int f33279H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f33280L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C9323i0<Object, Object> f33281M;

    /* JADX INFO: renamed from: Q */
    public int f33282Q;

    /* JADX INFO: renamed from: a */
    public C9323i0 f33283a;

    /* JADX INFO: renamed from: b */
    public AbstractC9281C.b f33284b;

    /* JADX INFO: renamed from: c */
    public ArrayList f33285c;

    /* JADX INFO: renamed from: d */
    public ArrayList f33286d;

    /* JADX INFO: renamed from: e */
    public Object f33287e;

    /* JADX INFO: renamed from: f */
    public Object f33288f;

    /* JADX INFO: renamed from: g */
    public Object f33289g;

    /* JADX INFO: renamed from: h */
    public Object f33290h;

    /* JADX INFO: renamed from: j */
    public Object f33291j;

    /* JADX INFO: renamed from: k */
    public ArrayList f33292k;

    /* JADX INFO: renamed from: l */
    public boolean f33293l;

    /* JADX INFO: renamed from: x */
    public int f33294x;

    /* JADX INFO: renamed from: y */
    public int f33295y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9327k0(C9323i0 c9323i0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f33281M = c9323i0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f33280L = obj;
        this.f33282Q |= Integer.MIN_VALUE;
        return this.f33281M.m13210b(null, this);
    }
}
