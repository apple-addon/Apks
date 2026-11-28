package com.apple.android.music.common.fragment;

import android.view.View;
import com.apple.android.music.player.C13583A;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import eightbitlab.com.blurview.BlurView;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p815p9.C21534a;
import p815p9.C21541h;
import p829q8.AbstractC22146Q4;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11890h implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42746a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f42747b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f42748c;

    public /* synthetic */ C11890h(Object obj, int i10, Object obj2) {
        this.f42746a = i10;
        this.f42747b = obj;
        this.f42748c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f42748c;
        Object obj3 = this.f42747b;
        switch (this.f42746a) {
            case 0:
                BlurView blurView = (BlurView) obj;
                C19981l.m26525g(blurView, "<this>");
                blurView.m24335b(((AbstractC22146Q4) obj3).f72573X).mo3102c().mo3103d(((View) obj2).getBackground());
                break;
            case 1:
                PlayerLyricsViewModel.C13896e highlightProps = (PlayerLyricsViewModel.C13896e) obj;
                C19981l.m26525g(highlightProps, "highlightProps");
                ((C13583A) obj3).m17179W((C13583A.a) obj2, highlightProps.f48401a, highlightProps.f48402b, highlightProps.f48405e, highlightProps.f48408h);
                break;
            default:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                ((C21541h) obj3).f69877b.insert(_connection, (C21534a) obj2);
                break;
        }
        return Unit.f64582a;
    }
}
