package p485X8;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.InterfaceC11585S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import p000A.C0001b;

/* JADX INFO: renamed from: X8.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnLongClickListenerC7732l implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26388a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f26389b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f26390c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f26391d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC11585S0 f26392e;

    public /* synthetic */ ViewOnLongClickListenerC7732l(InterfaceC11585S0 interfaceC11585S0, MediaEntity mediaEntity, int i10, String str, int i11) {
        this.f26388a = i11;
        this.f26392e = interfaceC11585S0;
        this.f26389b = mediaEntity;
        this.f26390c = i10;
        this.f26391d = str;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        InterfaceC11585S0 interfaceC11585S0 = this.f26392e;
        int i10 = this.f26390c;
        MediaEntity mediaEntity = this.f26389b;
        String str = this.f26391d;
        switch (this.f26388a) {
            case 0:
                Bundle bundleM2b = C0001b.m2b(view);
                bundleM2b.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                Unit unit = Unit.f64582a;
                return interfaceC11585S0.mo2721q(mediaEntity, view, i10, bundleM2b);
            default:
                Bundle bundleM2b2 = C0001b.m2b(view);
                bundleM2b2.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
                Unit unit2 = Unit.f64582a;
                return ((C11950t0) interfaceC11585S0).mo2721q(mediaEntity, view, i10, bundleM2b2);
        }
    }
}
