package p565b7;

import android.os.Bundle;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: b7.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.RadioMediaProvider", m24904f = "RadioMediaProvider.kt", m24905l = {C13449BR.isPronunciationRtl}, m24906m = "buildLiveNowRadioStations")
public final class C9804I extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9819Y f35689a;

    /* JADX INFO: renamed from: b */
    public List f35690b;

    /* JADX INFO: renamed from: c */
    public List f35691c;

    /* JADX INFO: renamed from: d */
    public Bundle f35692d;

    /* JADX INFO: renamed from: e */
    public Iterator f35693e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f35694f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C9819Y f35695g;

    /* JADX INFO: renamed from: h */
    public int f35696h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9804I(C9819Y c9819y, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35695g = c9819y;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35694f = obj;
        this.f35696h |= Integer.MIN_VALUE;
        return this.f35695g.m14140a(null, null, this);
    }
}
