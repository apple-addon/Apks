package p931wb;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: wb.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.protocolactions.AnisetteProtocolAction", m24904f = "AnisetteProtocolAction.kt", m24905l = {C13449BR.isDarkBG}, m24906m = "syncMachine")
public final class C24654e extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C24651b f84093a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f84094b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24651b f84095c;

    /* JADX INFO: renamed from: d */
    public int f84096d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24654e(C24651b c24651b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f84095c = c24651b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f84094b = obj;
        this.f84096d |= Integer.MIN_VALUE;
        return this.f84095c.m30684d(this);
    }
}
