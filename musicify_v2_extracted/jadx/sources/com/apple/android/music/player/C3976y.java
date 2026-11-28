package com.apple.android.music.player;

import com.apple.android.music.R;
import kotlin.Unit;
import p338q8.AbstractC6045o9;
import p446w0.M4;
import p447w1.C6546a;
import p447w1.C6561p;

/* JADX INFO: renamed from: com.apple.android.music.player.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3976y implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f47164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f47165c;

    public /* synthetic */ C3976y(int i10, Object obj, boolean z10) {
        this.f47163a = i10;
        this.f47164b = z10;
        this.f47165c = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f47163a) {
            case 0:
                Ud.c flexLine = (Ud.c) obj;
                kotlin.jvm.internal.l.g(flexLine, "flexLine");
                return Boolean.valueOf(!this.f47164b || ((AbstractC6045o9) this.f47165c).f73129Y.getChildAt(flexLine.f22640o).findViewById(R.id.lyrics_translation_line) == null);
            default:
                p447w1.L l = (p447w1.L) obj;
                if (!this.f47164b) {
                    p447w1.H.a(l);
                }
                M4 m10 = (M4) this.f47165c;
                p447w1.H.p(String.valueOf(p347qi.a.b(m10.f78387d.a() * 100) / 100.0f), l);
                l.d(C6561p.f80161i, new C6546a(null, new Sa.L(m10, 9)));
                return Unit.f62964a;
        }
    }
}
