package p485X8;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: X8.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnLongClickListenerC7695K implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11950t0 f26274a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f26275b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f26276c;

    public /* synthetic */ ViewOnLongClickListenerC7695K(int i10, C11950t0 c11950t0, MediaEntity mediaEntity) {
        this.f26274a = c11950t0;
        this.f26275b = mediaEntity;
        this.f26276c = i10;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, null);
        C19981l.m26522d(view);
        return this.f26274a.mo2721q(this.f26275b, view, this.f26276c, bundle);
    }
}
