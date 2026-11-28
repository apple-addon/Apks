package p565b7;

import com.apple.android.music.model.FcKind;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: b7.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.RadioMediaProvider", m24904f = "RadioMediaProvider.kt", m24905l = {FcKind.MULTIPLY_RADIO_LIVE_SHOW}, m24906m = "fetchPageData")
public final class C9810O extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9819Y f35736a;

    /* JADX INFO: renamed from: b */
    public C9819Y f35737b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f35738c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9819Y f35739d;

    /* JADX INFO: renamed from: e */
    public int f35740e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9810O(C9819Y c9819y, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35739d = c9819y;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35738c = obj;
        this.f35740e |= Integer.MIN_VALUE;
        return this.f35739d.m14146g(this);
    }
}
