package com.apple.android.music.settings.fragment;

import android.content.Context;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11378b;
import java.util.ArrayList;
import p712ja.C19388L0;

/* JADX INFO: renamed from: com.apple.android.music.settings.fragment.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14809p extends C11378b.c {

    /* JADX INFO: renamed from: g */
    public final a f50577g;

    /* JADX INFO: renamed from: h */
    public final Context f50578h;

    /* JADX INFO: renamed from: i */
    public final boolean f50579i;

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo4034b(View view, boolean z10);
    }

    public C14809p(Context context, a aVar) {
        this.f50579i = false;
        this.f50577g = aVar;
        this.f50578h = context;
        this.f50579i = !"-1".equals((String) C19388L0.m25696a().m25679d(C19388L0.f62085e, "-1"));
    }

    @Override // com.apple.android.music.commerce.fragments.C11378b.c
    /* JADX INFO: renamed from: a */
    public final C11378b mo15725a() {
        ArrayList<C11378b.d> arrayList = new ArrayList<>();
        Context context = this.f50578h;
        String string = context.getString(R.string.explicit_dialog_action_not_now);
        String string2 = this.f50579i ? context.getString(R.string.settings) : context.getString(R.string.explicit_dialog_action_allow);
        arrayList.add(new C11378b.d(string, new ViewOnClickListenerC14807n(this)));
        arrayList.add(new C11378b.d(string2, new ViewOnClickListenerC14808o(this)));
        this.f41408c = arrayList;
        return C11378b.m15723e1(this);
    }
}
