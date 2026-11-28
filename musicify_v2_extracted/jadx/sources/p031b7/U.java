package p031b7;

import android.os.Bundle;
import com.apple.android.music.playback.BR;
import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.RadioMediaProvider", f = "RadioMediaProvider.kt", l = {BR.isTitleEditable, BR.labelViews, BR.minHeightCollapsingToolbar}, m = "provideChildrenForAudioOnDemand")
public final class U extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Y f35207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f35208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f35209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bundle f35210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f35211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Y f35212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35213g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(Y y10, c cVar) {
        super(cVar);
        this.f35212f = y10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35211e = obj;
        this.f35213g |= Integer.MIN_VALUE;
        return this.f35212f.l(null, 0, null, this);
    }
}
