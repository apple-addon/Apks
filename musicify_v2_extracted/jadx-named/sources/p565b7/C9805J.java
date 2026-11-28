package p565b7;

import android.os.Bundle;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: b7.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.RadioMediaProvider", m24904f = "RadioMediaProvider.kt", m24905l = {200, C13449BR.isDescriptionEnabled}, m24906m = "buildRecentlyPlayed")
public final class C9805J extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9819Y f35697a;

    /* JADX INFO: renamed from: b */
    public List f35698b;

    /* JADX INFO: renamed from: c */
    public List f35699c;

    /* JADX INFO: renamed from: d */
    public Iterator f35700d;

    /* JADX INFO: renamed from: e */
    public Bundle f35701e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f35702f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C9819Y f35703g;

    /* JADX INFO: renamed from: h */
    public int f35704h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9805J(C9819Y c9819y, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35703g = c9819y;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35702f = obj;
        this.f35704h |= Integer.MIN_VALUE;
        return this.f35703g.m14141b(null, this);
    }
}
