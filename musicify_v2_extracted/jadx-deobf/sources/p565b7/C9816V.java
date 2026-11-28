package p565b7;

import android.os.Bundle;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;

/* JADX INFO: renamed from: b7.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.RadioMediaProvider", m24904f = "RadioMediaProvider.kt", m24905l = {C13449BR.subTitle, C13449BR.thumbnailImageUrl, C13449BR.tileTitle}, m24906m = "provideChildrenForBroadcasters")
public final class C9816V extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f35761a;

    /* JADX INFO: renamed from: b */
    public List f35762b;

    /* JADX INFO: renamed from: c */
    public String f35763c;

    /* JADX INFO: renamed from: d */
    public Bundle f35764d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f35765e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C9819Y f35766f;

    /* JADX INFO: renamed from: g */
    public int f35767g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9816V(C9819Y c9819y, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35766f = c9819y;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35765e = obj;
        this.f35767g |= Integer.MIN_VALUE;
        return this.f35766f.m14152m(this, null, null);
    }
}
