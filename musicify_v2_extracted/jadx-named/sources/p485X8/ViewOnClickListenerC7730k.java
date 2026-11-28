package p485X8;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.InterfaceC11585S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import p000A.C0001b;

/* JADX INFO: renamed from: X8.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC7730k implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26381a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f26382b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f26383c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f26384d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC11585S0 f26385e;

    public /* synthetic */ ViewOnClickListenerC7730k(InterfaceC11585S0 interfaceC11585S0, MediaEntity mediaEntity, int i10, String str, int i11) {
        this.f26381a = i11;
        this.f26385e = interfaceC11585S0;
        this.f26382b = mediaEntity;
        this.f26383c = i10;
        this.f26384d = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC11585S0 interfaceC11585S0 = this.f26385e;
        int i10 = this.f26383c;
        MediaEntity mediaEntity = this.f26382b;
        String str = this.f26384d;
        switch (this.f26381a) {
            case 0:
                Bundle bundleM2b = C0001b.m2b(view);
                bundleM2b.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                Unit unit = Unit.f64582a;
                interfaceC11585S0.mo2719j(mediaEntity, view, i10, bundleM2b);
                break;
            default:
                Bundle bundleM2b2 = C0001b.m2b(view);
                bundleM2b2.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                Unit unit2 = Unit.f64582a;
                ((C11950t0) interfaceC11585S0).mo2719j(mediaEntity, view, i10, bundleM2b2);
                break;
        }
    }
}
