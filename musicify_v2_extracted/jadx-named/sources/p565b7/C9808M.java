package p565b7;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: b7.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.RadioMediaProvider", m24904f = "RadioMediaProvider.kt", m24905l = {C13449BR.querySummarizationLink, C13449BR.querySummarizationTitle, 367}, m24906m = "fetchGenreRadioStations")
public final class C9808M extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9819Y f35716a;

    /* JADX INFO: renamed from: b */
    public List f35717b;

    /* JADX INFO: renamed from: c */
    public ArrayList f35718c;

    /* JADX INFO: renamed from: d */
    public Bundle f35719d;

    /* JADX INFO: renamed from: e */
    public MediaEntity[] f35720e;

    /* JADX INFO: renamed from: f */
    public int f35721f;

    /* JADX INFO: renamed from: g */
    public int f35722g;

    /* JADX INFO: renamed from: h */
    public /* synthetic */ Object f35723h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C9819Y f35724j;

    /* JADX INFO: renamed from: k */
    public int f35725k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9808M(C9819Y c9819y, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35724j = c9819y;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35723h = obj;
        this.f35725k |= Integer.MIN_VALUE;
        return this.f35724j.m14144e(this, null, null);
    }
}
