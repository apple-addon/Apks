package p485X8;

import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.player.C13606L0;
import kotlin.jvm.internal.C19981l;
import p814p7.C21528a;

/* JADX INFO: renamed from: X8.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC7694J implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f26266a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity[] f26267b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity f26268c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C11950t0 f26269d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f26270e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f26271f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C7735m0 f26272g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String f26273h;

    public /* synthetic */ ViewOnClickListenerC7694J(String str, MediaEntity[] mediaEntityArr, MediaEntity mediaEntity, C11950t0 c11950t0, int i10, String str2, C7735m0 c7735m0, String str3) {
        this.f26266a = str;
        this.f26267b = mediaEntityArr;
        this.f26268c = mediaEntity;
        this.f26269d = c11950t0;
        this.f26270e = i10;
        this.f26271f = str2;
        this.f26272g = c7735m0;
        this.f26273h = str3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean zM26521c = C19981l.m26521c(this.f26266a, "327");
        MediaEntity mediaEntity = this.f26268c;
        C11950t0 c11950t0 = this.f26269d;
        int i10 = this.f26270e;
        String str = this.f26273h;
        if (!zM26521c) {
            Bundle bundle = new Bundle();
            bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, str);
            C19981l.m26522d(view);
            c11950t0.mo2719j(mediaEntity, view, i10, bundle);
            return;
        }
        C21528a c21528a = new C21528a(this.f26267b, null, null);
        if (mediaEntity.getContentType() == 9) {
            c11950t0.m16077a0(c21528a.getItemAtIndex(i10), view, i10, null);
            return;
        }
        String str2 = this.f26271f;
        C7735m0 c7735m0 = this.f26272g;
        if (str2 == null || str2.length() == 0) {
            C13606L0.m17247v(c21528a, c21528a.getItemAtIndex(i10), c7735m0.f26400a, str, null, new Pair[0]);
        } else {
            C13606L0.m17247v(c21528a, c21528a.getItemAtIndex(i10), c7735m0.f26400a, str, null, new Pair("sectionName", str2));
        }
    }
}
