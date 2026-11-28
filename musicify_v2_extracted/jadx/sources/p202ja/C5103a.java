package p202ja;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: ja.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.AgeSignalPreferencesManager", f = "AgeSignalPreferencesManager.kt", l = {BR.marginTop, BR.maskCornerRadiusBottom, BR.negativeOptionDrawable, BR.networkBadgeUrl}, m = "migrateLegacyVerificationStatusIfNeeded$app_fuseRelease")
public final class C5103a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C5105b f60638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f60639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f60640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C5105b f60641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f60642e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5103a(C5105b c5105b, c cVar) {
        super(cVar);
        this.f60641d = c5105b;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60640c = obj;
        this.f60642e |= Integer.MIN_VALUE;
        return this.f60641d.b(this);
    }
}
