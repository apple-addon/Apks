package com.apple.android.music.settings.fragment;

import android.content.Context;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import java.util.ArrayList;
import p202ja.L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p extends C3368b.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f49209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f49210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f49211i;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void b(View view, boolean z10);
    }

    public p(Context context, a aVar) {
        this.f49211i = false;
        this.f49209g = aVar;
        this.f49210h = context;
        this.f49211i = !"-1".equals((String) L0.a().d(L0.f60511e, "-1"));
    }

    @Override // com.apple.android.music.commerce.fragments.C3368b.c
    public final C3368b a() {
        ArrayList<C3368b.d> arrayList = new ArrayList<>();
        Context context = this.f49210h;
        String string = context.getString(R.string.explicit_dialog_action_not_now);
        String string2 = this.f49211i ? context.getString(R.string.settings) : context.getString(R.string.explicit_dialog_action_allow);
        arrayList.add(new C3368b.d(string, new n(this)));
        arrayList.add(new C3368b.d(string2, new o(this)));
        this.f40225c = arrayList;
        return C3368b.e1(this);
    }
}
