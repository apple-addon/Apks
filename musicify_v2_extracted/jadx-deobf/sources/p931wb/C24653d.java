package p931wb;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: wb.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.protocolactions.AnisetteProtocolAction", m24904f = "AnisetteProtocolAction.kt", m24905l = {C13449BR.footnote}, m24906m = "startProvisioning")
public final class C24653d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C24651b f84087a;

    /* JADX INFO: renamed from: b */
    public int f84088b;

    /* JADX INFO: renamed from: c */
    public int f84089c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f84090d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24651b f84091e;

    /* JADX INFO: renamed from: f */
    public int f84092f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24653d(C24651b c24651b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f84091e = c24651b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f84090d = obj;
        this.f84092f |= Integer.MIN_VALUE;
        return this.f84091e.m30683c(this);
    }
}
