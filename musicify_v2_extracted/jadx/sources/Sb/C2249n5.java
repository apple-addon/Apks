package Sb;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.BaseContentItem;

/* JADX INFO: renamed from: Sb.n5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.TrackActionButtonStateHolder", f = "TrackActionButtonStateHolder.kt", l = {544, 548}, m = "queryLibraryItem")
public final class C2249n5 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2214i5 f20341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MediaEntity f20342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BaseContentItem f20343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f20344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2214i5 f20345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20346f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2249n5(C2214i5 c2214i5, p150gi.c cVar) {
        super(cVar);
        this.f20345e = c2214i5;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f20344d = obj;
        this.f20346f |= Integer.MIN_VALUE;
        return C2214i5.b(this.f20345e, null, this);
    }
}
