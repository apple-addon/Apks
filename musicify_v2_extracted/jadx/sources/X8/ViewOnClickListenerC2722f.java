package X8;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;

/* JADX INFO: renamed from: X8.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC2722f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f25998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f25999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f26000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S0 f26001e;

    public /* synthetic */ ViewOnClickListenerC2722f(S0 s10, MediaEntity mediaEntity, int i10, String str, int i11) {
        this.f25997a = i11;
        this.f26001e = s10;
        this.f25998b = mediaEntity;
        this.f25999c = i10;
        this.f26000d = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        S0 s10 = this.f26001e;
        int i10 = this.f25999c;
        MediaEntity mediaEntity = this.f25998b;
        String str = this.f26000d;
        switch (this.f25997a) {
            case 0:
                Bundle bundleB = A.b.b(view);
                bundleB.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                Unit unit = Unit.f62964a;
                s10.j(mediaEntity, view, i10, bundleB);
                break;
            default:
                Bundle bundleB2 = A.b.b(view);
                bundleB2.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                Unit unit2 = Unit.f62964a;
                ((C3492t0) s10).j(mediaEntity, view, i10, bundleB2);
                break;
        }
    }
}
