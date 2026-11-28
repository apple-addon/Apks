package com.apple.android.music.common.fragment;

import android.view.View;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import eightbitlab.com.blurview.BlurView;
import kotlin.Unit;
import p338q8.Q4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f41554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f41555c;

    public /* synthetic */ h(Object obj, int i10, Object obj2) {
        this.f41553a = i10;
        this.f41554b = obj;
        this.f41555c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f41555c;
        Object obj3 = this.f41554b;
        switch (this.f41553a) {
            case 0:
                BlurView blurView = (BlurView) obj;
                kotlin.jvm.internal.l.g(blurView, "<this>");
                blurView.b(((Q4) obj3).f70865X).c().d(((View) obj2).getBackground());
                break;
            case 1:
                PlayerLyricsViewModel.e highlightProps = (PlayerLyricsViewModel.e) obj;
                kotlin.jvm.internal.l.g(highlightProps, "highlightProps");
                ((com.apple.android.music.player.A) obj3).W((com.apple.android.music.player.A.a) obj2, highlightProps.f47123a, highlightProps.f47124b, highlightProps.f47127e, highlightProps.f47130h);
                break;
            default:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                ((p319p9.h) obj3).f68190b.insert(_connection, (p319p9.a) obj2);
                break;
        }
        return Unit.f62964a;
    }
}
