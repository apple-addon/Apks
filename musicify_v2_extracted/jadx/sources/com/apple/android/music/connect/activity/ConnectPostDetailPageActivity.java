package com.apple.android.music.connect.activity;

import C3.C0993k;
import G8.p;
import J4.P0;
import Mh.m;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.databinding.g;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.R;
import com.apple.android.music.common.EnumC3570z;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.r;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ConnectPost;
import com.apple.android.music.model.ConnectPostResponse;
import com.apple.android.music.navigation.deeplink.C3833b;
import com.apple.android.music.player.L0;
import p224kb.C5252f;
import p413u3.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ConnectPostDetailPageActivity extends BaseActivity {

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public static final /* synthetic */ int f42904W0 = 0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public String f42905S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public ConnectPost f42906T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public Loader f42907U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public ConnectPostDetailViewModel f42908V0;

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final void I0() {
        boolean zH = ((p262mb.b) p262mb.a.f()).h(this);
        if (zH) {
            J0();
        } else {
            Q0();
        }
        if (zH) {
            this.f42907U0.e(true);
            if (this.f42908V0.getConnectPost() != null) {
                Y0(this.f42908V0.getConnectPost());
                return;
            }
            m mVarA = C5252f.a(this.f42905S0, null, null, ConnectPostResponse.class);
            this.f41152G0.c(mVarA.i(p502yh.a.a()).j(new p(this, 5), new P0(this, 1)));
        }
    }

    public final void Y0(ConnectPost connectPost) {
        this.f42908V0.setConnectPost(connectPost);
        this.f42907U0.b();
        CollectionItemView postItem = connectPost.getPostItem();
        Qb.a.f15781a.getClass();
        boolean zJ = Qb.a.j();
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.setFlags(603979776);
        if (postItem != null && zJ) {
            r.h0(postItem);
            L0.u(connectPost.getPostItem(), this, new Pair[0]);
        }
        startActivity(intent);
        M9.p.f12363f.e(new C3833b(R.id.action_pop_to_root, null, zJ ? EnumC3570z.HOME : EnumC3570z.NEW, null, false, 24));
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(R.style.AppTheme);
        super.onCreate(bundle);
        f0 viewModelStore = getViewModelStore();
        e0.c defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
        d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, getDefaultViewModelCreationExtras());
        p445vi.d dVarK = p287ni.a.k(ConnectPostDetailViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f42908V0 = (ConnectPostDetailViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        if (getIntent() != null) {
            this.f42905S0 = getIntent().getStringExtra("url");
        }
        String str = this.f42905S0;
        if (str == null || str.isEmpty()) {
            return;
        }
        g.e(this, R.layout.connect_detail_page_layout);
        this.f42907U0 = (Loader) findViewById(R.id.fuse_progress_indicator);
        I0();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final View y0() {
        return findViewById(R.id.content_layout);
    }
}
