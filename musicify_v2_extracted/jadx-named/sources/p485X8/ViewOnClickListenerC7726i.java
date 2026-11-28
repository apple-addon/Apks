package p485X8;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.common.InterfaceC11585S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;

/* JADX INFO: renamed from: X8.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC7726i implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26366a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC11585S0 f26367b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity f26368c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f26369d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Serializable f26370e;

    public /* synthetic */ ViewOnClickListenerC7726i(InterfaceC11585S0 interfaceC11585S0, MediaEntity mediaEntity, int i10, Serializable serializable, int i11) {
        this.f26366a = i11;
        this.f26367b = interfaceC11585S0;
        this.f26368c = mediaEntity;
        this.f26369d = i10;
        this.f26370e = serializable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC11585S0 interfaceC11585S0 = this.f26367b;
        int i10 = this.f26369d;
        MediaEntity mediaEntity = this.f26368c;
        Serializable serializable = this.f26370e;
        switch (this.f26366a) {
            case 0:
                Bundle bundleM2b = C0001b.m2b(view);
                bundleM2b.putString(MediaEntity.KEY_RECOMMENDATION_ID, (String) serializable);
                Unit unit = Unit.f64582a;
                interfaceC11585S0.mo2719j(mediaEntity, view, i10, bundleM2b);
                break;
            default:
                Bundle bundle = new Bundle();
                bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, ((Recommendation) serializable).getRecommendationId());
                C19981l.m26522d(view);
                interfaceC11585S0.mo2719j(mediaEntity, view, i10, bundle);
                break;
        }
    }
}
