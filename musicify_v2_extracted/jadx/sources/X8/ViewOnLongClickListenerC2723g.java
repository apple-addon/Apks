package X8;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;

/* JADX INFO: renamed from: X8.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnLongClickListenerC2723g implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f26005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f26006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f26007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S0 f26008e;

    public /* synthetic */ ViewOnLongClickListenerC2723g(S0 s10, MediaEntity mediaEntity, int i10, String str, int i11) {
        this.f26004a = i11;
        this.f26008e = s10;
        this.f26005b = mediaEntity;
        this.f26006c = i10;
        this.f26007d = str;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        S0 s10 = this.f26008e;
        int i10 = this.f26006c;
        MediaEntity mediaEntity = this.f26005b;
        String str = this.f26007d;
        switch (this.f26004a) {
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
