package p031b7;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.RadioMediaProvider", f = "RadioMediaProvider.kt", l = {BR.querySummarizationLink, BR.querySummarizationTitle, 367}, m = "fetchGenreRadioStations")
public final class M extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Y f35169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f35170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f35171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bundle f35172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MediaEntity[] f35173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35175g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f35176h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Y f35177j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f35178k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(Y y10, c cVar) {
        super(cVar);
        this.f35177j = y10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35176h = obj;
        this.f35178k |= Integer.MIN_VALUE;
        return this.f35177j.e(this, null, null);
    }
}
