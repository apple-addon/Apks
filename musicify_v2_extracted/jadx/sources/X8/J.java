package X8;

import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.player.L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class J implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f25917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity[] f25918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f25919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3492t0 f25920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f25921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f25922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m0 f25923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f25924h;

    public /* synthetic */ J(String str, MediaEntity[] mediaEntityArr, MediaEntity mediaEntity, C3492t0 c3492t0, int i10, String str2, m0 m0Var, String str3) {
        this.f25917a = str;
        this.f25918b = mediaEntityArr;
        this.f25919c = mediaEntity;
        this.f25920d = c3492t0;
        this.f25921e = i10;
        this.f25922f = str2;
        this.f25923g = m0Var;
        this.f25924h = str3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean zC = kotlin.jvm.internal.l.c(this.f25917a, "327");
        MediaEntity mediaEntity = this.f25919c;
        C3492t0 c3492t0 = this.f25920d;
        int i10 = this.f25921e;
        String str = this.f25924h;
        if (!zC) {
            Bundle bundle = new Bundle();
            bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
            kotlin.jvm.internal.l.d(view);
            c3492t0.j(mediaEntity, view, i10, bundle);
            return;
        }
        p318p7.a aVar = new p318p7.a(this.f25918b, null, null);
        if (mediaEntity.getContentType() == 9) {
            c3492t0.a0(aVar.getItemAtIndex(i10), view, i10, null);
            return;
        }
        String str2 = this.f25922f;
        m0 m0Var = this.f25923g;
        if (str2 == null || str2.length() == 0) {
            L0.v(aVar, aVar.getItemAtIndex(i10), m0Var.f26051a, str, null, new Pair[0]);
        } else {
            L0.v(aVar, aVar.getItemAtIndex(i10), m0Var.f26051a, str, null, new Pair("sectionName", str2));
        }
    }
}
