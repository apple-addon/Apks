package X8;

import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.groupings.EditorialGroupingEpoxyController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.player.L0;
import kotlin.Unit;

/* JADX INFO: renamed from: X8.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC2729m implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26045a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f26047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f26048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f26049e;

    public /* synthetic */ ViewOnClickListenerC2729m(C3492t0 c3492t0, MediaEntity mediaEntity, int i10, String str) {
        this.f26048d = c3492t0;
        this.f26049e = mediaEntity;
        this.f26046b = i10;
        this.f26047c = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f26048d;
        int i10 = this.f26046b;
        Object obj2 = this.f26049e;
        switch (this.f26045a) {
            case 0:
                p318p7.a aVar = (p318p7.a) obj;
                L0.x(aVar, aVar.getItemAtIndex(i10), ((EditorialGroupingEpoxyController) obj2).context, this.f26047c, new Pair[0], 16);
                break;
            default:
                Bundle bundleB = A.b.b(view);
                bundleB.putString(MediaEntity.KEY_RECOMMENDATION_ID, this.f26047c);
                Unit unit = Unit.f62964a;
                ((C3492t0) obj).j((MediaEntity) obj2, view, i10, bundleB);
                break;
        }
    }

    public /* synthetic */ ViewOnClickListenerC2729m(p318p7.a aVar, int i10, EditorialGroupingEpoxyController editorialGroupingEpoxyController, String str) {
        this.f26048d = aVar;
        this.f26046b = i10;
        this.f26049e = editorialGroupingEpoxyController;
        this.f26047c = str;
    }
}
