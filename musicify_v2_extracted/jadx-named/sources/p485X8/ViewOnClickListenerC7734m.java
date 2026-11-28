package p485X8;

import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.groupings.EditorialGroupingEpoxyController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.player.C13606L0;
import kotlin.Unit;
import p000A.C0001b;
import p814p7.C21528a;

/* JADX INFO: renamed from: X8.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC7734m implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26394a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f26395b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f26396c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f26397d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f26398e;

    public /* synthetic */ ViewOnClickListenerC7734m(C11950t0 c11950t0, MediaEntity mediaEntity, int i10, String str) {
        this.f26397d = c11950t0;
        this.f26398e = mediaEntity;
        this.f26395b = i10;
        this.f26396c = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f26397d;
        int i10 = this.f26395b;
        Object obj2 = this.f26398e;
        switch (this.f26394a) {
            case 0:
                C21528a c21528a = (C21528a) obj;
                C13606L0.m17249x(c21528a, c21528a.getItemAtIndex(i10), ((EditorialGroupingEpoxyController) obj2).context, this.f26396c, new Pair[0], 16);
                break;
            default:
                Bundle bundleM2b = C0001b.m2b(view);
                bundleM2b.putString(MediaEntity.KEY_RECOMMENDATION_ID, this.f26396c);
                Unit unit = Unit.f64582a;
                ((C11950t0) obj).mo2719j((MediaEntity) obj2, view, i10, bundleM2b);
                break;
        }
    }

    public /* synthetic */ ViewOnClickListenerC7734m(C21528a c21528a, int i10, EditorialGroupingEpoxyController editorialGroupingEpoxyController, String str) {
        this.f26397d = c21528a;
        this.f26395b = i10;
        this.f26398e = editorialGroupingEpoxyController;
        this.f26396c = str;
    }
}
