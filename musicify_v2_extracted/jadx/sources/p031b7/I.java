package p031b7;

import android.os.Bundle;
import com.apple.android.music.playback.BR;
import java.util.Iterator;
import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.RadioMediaProvider", f = "RadioMediaProvider.kt", l = {BR.isPronunciationRtl}, m = "buildLiveNowRadioStations")
public final class I extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Y f35142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f35143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f35144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bundle f35145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Iterator f35146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f35147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Y f35148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f35149h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(Y y10, c cVar) {
        super(cVar);
        this.f35148g = y10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35147f = obj;
        this.f35149h |= Integer.MIN_VALUE;
        return this.f35148g.a(null, null, this);
    }
}
