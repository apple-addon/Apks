package p565b7;

import android.os.Bundle;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;

/* JADX INFO: renamed from: b7.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.RadioMediaProvider", m24904f = "RadioMediaProvider.kt", m24905l = {C13449BR.isTitleEditable, C13449BR.labelViews, C13449BR.minHeightCollapsingToolbar}, m24906m = "provideChildrenForAudioOnDemand")
public final class C9815U extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9819Y f35754a;

    /* JADX INFO: renamed from: b */
    public List f35755b;

    /* JADX INFO: renamed from: c */
    public String f35756c;

    /* JADX INFO: renamed from: d */
    public Bundle f35757d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f35758e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C9819Y f35759f;

    /* JADX INFO: renamed from: g */
    public int f35760g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9815U(C9819Y c9819y, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35759f = c9819y;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35758e = obj;
        this.f35760g |= Integer.MIN_VALUE;
        return this.f35759f.m14151l(null, 0, null, this);
    }
}
