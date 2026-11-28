package p485X8;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.InterfaceC11585S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import p000A.C0001b;

/* JADX INFO: renamed from: X8.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnLongClickListenerC7736n implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26410a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f26411b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f26412c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f26413d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC11585S0 f26414e;

    public /* synthetic */ ViewOnLongClickListenerC7736n(InterfaceC11585S0 interfaceC11585S0, MediaEntity mediaEntity, int i10, String str, int i11) {
        this.f26410a = i11;
        this.f26414e = interfaceC11585S0;
        this.f26411b = mediaEntity;
        this.f26412c = i10;
        this.f26413d = str;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        InterfaceC11585S0 interfaceC11585S0 = this.f26414e;
        int i10 = this.f26412c;
        MediaEntity mediaEntity = this.f26411b;
        String str = this.f26413d;
        switch (this.f26410a) {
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
