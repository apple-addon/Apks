package p597d6;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p483X5.C7663b;
import p483X5.InterfaceC7664c;
import p577c6.InterfaceC10142h;
import p688i6.C19102g;
import p688i6.C19106k;

/* JADX INFO: renamed from: d6.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "coil.intercept.EngineInterceptor", m24904f = "EngineInterceptor.kt", m24905l = {C13449BR.hideDivider}, m24906m = "fetch")
public final class C18056e extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C18052a f58119a;

    /* JADX INFO: renamed from: b */
    public C7663b f58120b;

    /* JADX INFO: renamed from: c */
    public C19102g f58121c;

    /* JADX INFO: renamed from: d */
    public Object f58122d;

    /* JADX INFO: renamed from: e */
    public C19106k f58123e;

    /* JADX INFO: renamed from: f */
    public InterfaceC7664c f58124f;

    /* JADX INFO: renamed from: g */
    public InterfaceC10142h f58125g;

    /* JADX INFO: renamed from: h */
    public int f58126h;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f58127j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C18052a f58128k;

    /* JADX INFO: renamed from: l */
    public int f58129l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18056e(C18052a c18052a, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f58128k = c18052a;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f58127j = obj;
        this.f58129l |= Integer.MIN_VALUE;
        return this.f58128k.m24068d(null, null, null, null, null, this);
    }
}
