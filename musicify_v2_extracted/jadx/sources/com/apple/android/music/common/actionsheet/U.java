package com.apple.android.music.common.actionsheet;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC2871t;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import p338q8.AbstractC6142u5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/common/actionsheet/U;", "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;", "<init>", "()V", "b", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class U extends ActionSheetDialogFragment {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f40882H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public a f40883L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public MediaControllerCompat f40884M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public AbstractC6142u5 f40885Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public CollectionItemView f40886T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public String f40887U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final List<Integer> f40888V = p042bi.o.t(1, 2, 27, 30, 36, 33);

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends com.apple.android.music.common.r {

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public final CollectionItemView f40892T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public final U f40893U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public final String f40894V;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Dh.e {
            public a() {
            }

            @Override // Dh.e
            public final void accept(Object obj) {
                Intent shareIntent = (Intent) obj;
                kotlin.jvm.internal.l.g(shareIntent, "shareIntent");
                b bVar = b.this;
                Intent intentCreateChooser = Intent.createChooser(shareIntent, bVar.f40894V);
                intentCreateChooser.addFlags(268435456);
                if (shareIntent.resolveActivity(bVar.K().getPackageManager()) != null) {
                    com.apple.android.music.metrics.b.M(bVar.K());
                    bVar.K().startActivity(intentCreateChooser);
                }
            }
        }

        public b(CollectionItemView collectionItemView, U u9, String str) {
            super(u9.requireContext(), null);
            this.f40892T = collectionItemView;
            this.f40893U = u9;
            this.f40894V = str;
        }

        @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
        public final void z(int i10, View view, CollectionItemView shareOptionItem) {
            kotlin.jvm.internal.l.g(shareOptionItem, "shareOptionItem");
            CollectionItemView collectionItemView = this.f40892T;
            String url = collectionItemView.getUrl();
            if (url == null || url.length() == 0) {
                return;
            }
            String strD = Uri.parse(collectionItemView.getUrl()).getQueryParameterNames().isEmpty() ? A.c.d(collectionItemView.getUrl(), "?ls") : A.c.d(collectionItemView.getUrl(), "&ls");
            boolean zC = kotlin.jvm.internal.l.c(shareOptionItem.getId(), "whatsapp");
            U u9 = this.f40893U;
            if (zC) {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.TEXT", strD);
                intent.setType(AppleHeaderName.ContentTypePlainText);
                intent.setPackage("com.whatsapp");
                if (intent.resolveActivity(K().getPackageManager()) != null) {
                    com.apple.android.music.metrics.b.M(K());
                    K().startActivity(intent);
                }
            } else if (kotlin.jvm.internal.l.c(shareOptionItem.getId(), "messages") || kotlin.jvm.internal.l.c(shareOptionItem.getId(), "default.sms")) {
                Intent intent2 = new Intent("android.intent.action.VIEW");
                intent2.setData(Uri.parse("smsto:"));
                intent2.putExtra("sms_body", strD);
                if (intent2.resolveActivity(K().getPackageManager()) != null) {
                    com.apple.android.music.metrics.b.M(K());
                    K().startActivity(intent2);
                }
            } else if (kotlin.jvm.internal.l.c(shareOptionItem.getId(), "copyLink")) {
                com.apple.android.music.metrics.b.M(K());
                BaseActivity baseActivityK = K();
                kotlin.jvm.internal.l.f(baseActivityK, "getContext(...)");
                C4153i c4153i = C4153i.f51285a;
                Object systemService = baseActivityK.getSystemService("clipboard");
                kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("COPY_URL", strD));
                ActivityC2871t activity = u9.getActivity();
                BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                if (baseActivity != null) {
                    baseActivity.O0();
                }
            } else if (kotlin.jvm.internal.l.c(shareOptionItem.getId(), "moreOptions")) {
                com.apple.android.music.common.r.J(collectionItemView).j(new a(), Fh.a.f4432e);
            } else {
                S s10 = new S();
                Bundle bundle = new Bundle();
                bundle.putSerializable(S.f40853j, collectionItemView);
                bundle.putSerializable(S.f40854k, shareOptionItem);
                s10.setArguments(bundle);
                s10.show(u9.getParentFragmentManager(), "ShareProgressDialog");
            }
            ExtensionsKt.w(u9);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("BUNDLE_KEY_ITEM") : null;
        CollectionItemView collectionItemView = serializable instanceof CollectionItemView ? (CollectionItemView) serializable : null;
        if (collectionItemView == null) {
            throw new IllegalArgumentException("You must pass in a CollectionItemView to share through the arguments Bundle of this fragment!");
        }
        this.f40886T = collectionItemView;
        this.f40882H = this.f40888V.contains(Integer.valueOf(collectionItemView.getContentType()));
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("BUNDLE_KEY_TITLE")) == null) {
            throw new IllegalArgumentException("You must pass in a title for this fragment through the arguments Bundle!");
        }
        this.f40887U = string;
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        Context context = getContext();
        String str = this.f40887U;
        if (str == null) {
            kotlin.jvm.internal.l.m("shareSheetTitle");
            throw null;
        }
        V v9 = new V(context, str, null);
        CollectionItemView collectionItemView = this.f40886T;
        if (collectionItemView == null) {
            kotlin.jvm.internal.l.m("itemToShare");
            throw null;
        }
        String str2 = this.f40887U;
        if (str2 == null) {
            kotlin.jvm.internal.l.m("shareSheetTitle");
            throw null;
        }
        b bVar = new b(collectionItemView, this, str2);
        ActivityC2871t activityC2871tRequireActivity = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
        SharePlatformEpoxyController sharePlatformEpoxyController = new SharePlatformEpoxyController(activityC2871tRequireActivity, bVar);
        sharePlatformEpoxyController.setData(v9);
        AbstractC6142u5 abstractC6142u5 = (AbstractC6142u5) androidx.databinding.g.d(inflater, R.layout.fragment_share_action_sheet, viewGroup, false, androidx.databinding.g.f30585b);
        this.f40885Q = abstractC6142u5;
        if (abstractC6142u5 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        getActivity();
        abstractC6142u5.f73612Y.setLayoutManager(new LinearLayoutManager(1));
        AbstractC6142u5 abstractC6142u6 = this.f40885Q;
        if (abstractC6142u6 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        abstractC6142u6.f73612Y.setController(sharePlatformEpoxyController);
        AbstractC6142u5 abstractC6142u7 = this.f40885Q;
        if (abstractC6142u7 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        ScrollInterceptingEpoxyRecyclerView actionSheetList = abstractC6142u7.f73612Y;
        kotlin.jvm.internal.l.f(actionSheetList, "actionSheetList");
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c(actionSheetList, viewLifecycleOwner, null, false, 4);
        AbstractC6142u5 abstractC6142u8 = this.f40885Q;
        if (abstractC6142u8 != null) {
            return abstractC6142u8.f30564d;
        }
        kotlin.jvm.internal.l.m("binding");
        throw null;
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        AbstractC6142u5 abstractC6142u5 = this.f40885Q;
        if (abstractC6142u5 != null) {
            abstractC6142u5.f73612Y.z0();
        } else {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        a aVar;
        MediaControllerCompat mediaControllerCompat;
        kotlin.jvm.internal.l.g(dialog, "dialog");
        if (this.f40882H && (aVar = this.f40883L) != null && (mediaControllerCompat = this.f40884M) != null) {
            kotlin.jvm.internal.l.d(aVar);
            mediaControllerCompat.e(aVar);
        }
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        if (this.f40882H) {
            Context context = getContext();
            kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type android.app.Activity");
            this.f40884M = MediaControllerCompat.a((Activity) context);
            CollectionItemView collectionItemView = this.f40886T;
            if (collectionItemView == null) {
                kotlin.jvm.internal.l.m("itemToShare");
                throw null;
            }
            this.f40883L = new a(collectionItemView, this);
            MediaControllerCompat mediaControllerCompat = this.f40884M;
            if (mediaControllerCompat == null || mediaControllerCompat.b() == null) {
                return;
            }
            a aVar = this.f40883L;
            if (aVar != null) {
                MediaControllerCompat mediaControllerCompat2 = this.f40884M;
                kotlin.jvm.internal.l.d(mediaControllerCompat2);
                MediaMetadataCompat mediaMetadataCompatB = mediaControllerCompat2.b();
                kotlin.jvm.internal.l.f(mediaMetadataCompatB, "getMetadata(...)");
                aVar.a(mediaMetadataCompatB);
            }
            if (this.f40883L != null) {
                MediaControllerCompat mediaControllerCompat3 = this.f40884M;
                kotlin.jvm.internal.l.d(mediaControllerCompat3);
                mediaControllerCompat3.c();
            }
            MediaControllerCompat mediaControllerCompat4 = this.f40884M;
            if (mediaControllerCompat4 != null) {
                a aVar2 = this.f40883L;
                kotlin.jvm.internal.l.d(aVar2);
                mediaControllerCompat4.d(aVar2, new Handler(Looper.getMainLooper()));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends MediaControllerCompat.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final U f40889d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final CollectionItemView f40890e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f40891f = -1;

        public a(CollectionItemView collectionItemView, U u9) {
            this.f40889d = u9;
            this.f40890e = collectionItemView;
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.a
        public final void a(MediaMetadataCompat metadata) {
            kotlin.jvm.internal.l.g(metadata, "metadata");
            long j10 = metadata.f29199a.getLong(MediaSessionConstants.METADATA_KEY_PERSISTENT_ID, 0L);
            if (kotlin.jvm.internal.l.i(this.f40891f, -1) == 0) {
                this.f40891f = j10;
            }
            CollectionItemView collectionItemView = this.f40890e;
            collectionItemView.getPersistentId();
            if (j10 == 0 || collectionItemView.getPersistentId() == 0 || this.f40891f == j10 || j10 == collectionItemView.getPersistentId()) {
                return;
            }
            ExtensionsKt.w(this.f40889d);
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.a
        public final void b(PlaybackStateCompat playbackStateCompat) {
        }
    }
}
