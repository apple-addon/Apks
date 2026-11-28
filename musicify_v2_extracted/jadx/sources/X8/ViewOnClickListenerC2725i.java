package X8;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.common.S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import java.io.Serializable;
import kotlin.Unit;

/* JADX INFO: renamed from: X8.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC2725i implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S0 f26018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f26019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f26020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Serializable f26021e;

    public /* synthetic */ ViewOnClickListenerC2725i(S0 s10, MediaEntity mediaEntity, int i10, Serializable serializable, int i11) {
        this.f26017a = i11;
        this.f26018b = s10;
        this.f26019c = mediaEntity;
        this.f26020d = i10;
        this.f26021e = serializable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        S0 s10 = this.f26018b;
        int i10 = this.f26020d;
        MediaEntity mediaEntity = this.f26019c;
        Serializable serializable = this.f26021e;
        switch (this.f26017a) {
            case 0:
                Bundle bundleB = A.b.b(view);
                bundleB.putString(MediaEntity.KEY_RECOMMENDATION_ID, (String) serializable);
                Unit unit = Unit.f62964a;
                s10.j(mediaEntity, view, i10, bundleB);
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, ((Recommendation) serializable).getRecommendationId());
                kotlin.jvm.internal.l.d(view);
                s10.j(mediaEntity, view, i10, bundle);
                break;
        }
    }
}
