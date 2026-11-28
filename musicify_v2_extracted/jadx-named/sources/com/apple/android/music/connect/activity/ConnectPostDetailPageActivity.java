package com.apple.android.music.connect.activity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.databinding.C8878g;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import com.apple.android.music.R;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.EnumC12179z;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ConnectPost;
import com.apple.android.music.model.ConnectPostResponse;
import com.apple.android.music.navigation.deeplink.C13394b;
import com.apple.android.music.player.C13606L0;
import ni.C20883a;
import p047C3.C0532k;
import p138G8.C1595p;
import p196J4.C2615P0;
import p262M9.C3671p;
import p270Mh.C3759m;
import p347Qb.C4777a;
import p734kb.C19892f;
import p766mb.C20602b;
import p766mb.InterfaceC20601a;
import p890u3.C23411d;
import p979yh.C25431a;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ConnectPostDetailPageActivity extends BaseActivity {

    /* JADX INFO: renamed from: W0 */
    public static final /* synthetic */ int f44112W0 = 0;

    /* JADX INFO: renamed from: S0 */
    public String f44113S0;

    /* JADX INFO: renamed from: T0 */
    public ConnectPost f44114T0;

    /* JADX INFO: renamed from: U0 */
    public Loader f44115U0;

    /* JADX INFO: renamed from: V0 */
    public ConnectPostDetailViewModel f44116V0;

    @Override // com.apple.android.music.common.activity.BaseActivity
    /* JADX INFO: renamed from: I0 */
    public final void mo15964I0() {
        boolean zMo27165h = ((C20602b) InterfaceC20601a.m27159f()).mo27165h(this);
        if (zMo27165h) {
            m15965J0();
        } else {
            m15971Q0();
        }
        if (zMo27165h) {
            this.f44115U0.m16163e(true);
            if (this.f44116V0.getConnectPost() != null) {
                m16227Y0(this.f44116V0.getConnectPost());
                return;
            }
            C3759m c3759mM26350a = C19892f.m26350a(this.f44113S0, null, null, ConnectPostResponse.class);
            this.f42344G0.mo316c(c3759mM26350a.m32294i(C25431a.m31570a()).m32295j(new C1595p(this, 5), new C2615P0(this, 1)));
        }
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m16227Y0(ConnectPost connectPost) {
        this.f44116V0.setConnectPost(connectPost);
        this.f44115U0.m16160b();
        CollectionItemView postItem = connectPost.getPostItem();
        C4777a.f15977a.getClass();
        boolean zM7056j = C4777a.m7056j();
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.setFlags(603979776);
        if (postItem != null && zM7056j) {
            C11931r.m16058h0(postItem);
            C13606L0.m17246u(connectPost.getPostItem(), this, new Pair[0]);
        }
        startActivity(intent);
        C3671p.f12515f.mo6950e(new C13394b(R.id.action_pop_to_root, null, zM7056j ? EnumC12179z.HOME : EnumC12179z.NEW, null, false, 24));
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.ActivityC11278p, androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(R.style.AppTheme);
        super.onCreate(bundle);
        C9167f0 viewModelStore = getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(ConnectPostDetailViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f44116V0 = (ConnectPostDetailViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        if (getIntent() != null) {
            this.f44113S0 = getIntent().getStringExtra("url");
        }
        String str = this.f44113S0;
        if (str == null || str.isEmpty()) {
            return;
        }
        C8878g.m11716e(this, R.layout.connect_detail_page_layout);
        this.f44115U0 = (Loader) findViewById(R.id.fuse_progress_indicator);
        mo15964I0();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    /* JADX INFO: renamed from: y0 */
    public final View mo15807y0() {
        return findViewById(R.id.content_layout);
    }
}
