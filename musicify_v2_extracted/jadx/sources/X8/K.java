package X8;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class K implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3492t0 f25925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f25926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f25927c;

    public /* synthetic */ K(int i10, C3492t0 c3492t0, MediaEntity mediaEntity) {
        this.f25925a = c3492t0;
        this.f25926b = mediaEntity;
        this.f25927c = i10;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, null);
        kotlin.jvm.internal.l.d(view);
        return this.f25925a.q(this.f25926b, view, this.f25927c, bundle);
    }
}
