package X8;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;

/* JADX INFO: renamed from: X8.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnLongClickListenerC2730n implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f26062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f26063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f26064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S0 f26065e;

    public /* synthetic */ ViewOnLongClickListenerC2730n(S0 s10, MediaEntity mediaEntity, int i10, String str, int i11) {
        this.f26061a = i11;
        this.f26065e = s10;
        this.f26062b = mediaEntity;
        this.f26063c = i10;
        this.f26064d = str;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        S0 s10 = this.f26065e;
        int i10 = this.f26063c;
        MediaEntity mediaEntity = this.f26062b;
        String str = this.f26064d;
        switch (this.f26061a) {
            case 0:
                Bundle bundleB = A.b.b(view);
                bundleB.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                Unit unit = Unit.f62964a;
                return s10.q(mediaEntity, view, i10, bundleB);
            default:
                Bundle bundleB2 = A.b.b(view);
                bundleB2.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                Unit unit2 = Unit.f62964a;
                return ((C3492t0) s10).q(mediaEntity, view, i10, bundleB2);
        }
    }
}
