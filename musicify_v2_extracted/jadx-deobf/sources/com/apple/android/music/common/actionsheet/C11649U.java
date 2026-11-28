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
import androidx.databinding.C8878g;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.InterfaceC9131C;
import androidx.recyclerview.widget.LinearLayoutManager;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p083Dh.InterfaceC0873e;
import p126Fh.C1434a;
import p829q8.AbstractC22667u5;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/common/actionsheet/U;", "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;", "<init>", "()V", "b", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C11649U extends ActionSheetDialogFragment {

    /* JADX INFO: renamed from: H */
    public boolean f42073H;

    /* JADX INFO: renamed from: L */
    public a f42074L;

    /* JADX INFO: renamed from: M */
    public MediaControllerCompat f42075M;

    /* JADX INFO: renamed from: Q */
    public AbstractC22667u5 f42076Q;

    /* JADX INFO: renamed from: T */
    public CollectionItemView f42077T;

    /* JADX INFO: renamed from: U */
    public String f42078U;

    /* JADX INFO: renamed from: V */
    public final List<Integer> f42079V = C10076o.m14390t(1, 2, 27, 30, 36, 33);

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.U$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends C11931r {

        /* JADX INFO: renamed from: T */
        public final CollectionItemView f42083T;

        /* JADX INFO: renamed from: U */
        public final C11649U f42084U;

        /* JADX INFO: renamed from: V */
        public final String f42085V;

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.U$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC0873e {
            public a() {
            }

            @Override // p083Dh.InterfaceC0873e
            public final void accept(Object obj) {
                Intent shareIntent = (Intent) obj;
                C19981l.m26525g(shareIntent, "shareIntent");
                b bVar = b.this;
                Intent intentCreateChooser = Intent.createChooser(shareIntent, bVar.f42085V);
                intentCreateChooser.addFlags(268435456);
                if (shareIntent.resolveActivity(bVar.m16067K().getPackageManager()) != null) {
                    EnumC13331b.m16906M(bVar.m16067K());
                    bVar.m16067K().startActivity(intentCreateChooser);
                }
            }
        }

        public b(CollectionItemView collectionItemView, C11649U c11649u, String str) {
            super(c11649u.requireContext(), null);
            this.f42083T = collectionItemView;
            this.f42084U = c11649u;
            this.f42085V = str;
        }

        @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
        /* JADX INFO: renamed from: z */
        public final void mo2737z(int i10, View view, CollectionItemView shareOptionItem) {
            C19981l.m26525g(shareOptionItem, "shareOptionItem");
            CollectionItemView collectionItemView = this.f42083T;
            String url = collectionItemView.getUrl();
            if (url == null || url.length() == 0) {
                return;
            }
            String strM10d = Uri.parse(collectionItemView.getUrl()).getQueryParameterNames().isEmpty() ? C0002c.m10d(collectionItemView.getUrl(), "?ls") : C0002c.m10d(collectionItemView.getUrl(), "&ls");
            boolean zM26521c = C19981l.m26521c(shareOptionItem.getId(), "whatsapp");
            C11649U c11649u = this.f42084U;
            if (zM26521c) {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.TEXT", strM10d);
                intent.setType(AppleHeaderName.ContentTypePlainText);
                intent.setPackage("com.whatsapp");
                if (intent.resolveActivity(m16067K().getPackageManager()) != null) {
                    EnumC13331b.m16906M(m16067K());
                    m16067K().startActivity(intent);
                }
            } else if (C19981l.m26521c(shareOptionItem.getId(), "messages") || C19981l.m26521c(shareOptionItem.getId(), "default.sms")) {
                Intent intent2 = new Intent("android.intent.action.VIEW");
                intent2.setData(Uri.parse("smsto:"));
                intent2.putExtra("sms_body", strM10d);
                if (intent2.resolveActivity(m16067K().getPackageManager()) != null) {
                    EnumC13331b.m16906M(m16067K());
                    m16067K().startActivity(intent2);
                }
            } else if (C19981l.m26521c(shareOptionItem.getId(), "copyLink")) {
                EnumC13331b.m16906M(m16067K());
                BaseActivity baseActivityM16067K = m16067K();
                C19981l.m26524f(baseActivityM16067K, "getContext(...)");
                C15564i c15564i = C15564i.f52666a;
                Object systemService = baseActivityM16067K.getSystemService("clipboard");
                C19981l.m26523e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("COPY_URL", strM10d));
                ActivityC9033t activity = c11649u.getActivity();
                BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                if (baseActivity != null) {
                    baseActivity.m15969O0();
                }
            } else if (C19981l.m26521c(shareOptionItem.getId(), "moreOptions")) {
                C11931r.m16052J(collectionItemView).m32279j(new a(), C1434a.f4452e);
            } else {
                C11639S c11639s = new C11639S();
                Bundle bundle = new Bundle();
                bundle.putSerializable(C11639S.f42043j, collectionItemView);
                bundle.putSerializable(C11639S.f42044k, shareOptionItem);
                c11639s.setArguments(bundle);
                c11639s.show(c11649u.getParentFragmentManager(), "ShareProgressDialog");
            }
            ExtensionsKt.m19317w(c11649u);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("BUNDLE_KEY_ITEM") : null;
        CollectionItemView collectionItemView = serializable instanceof CollectionItemView ? (CollectionItemView) serializable : null;
        if (collectionItemView == null) {
            throw new IllegalArgumentException("You must pass in a CollectionItemView to share through the arguments Bundle of this fragment!");
        }
        this.f42077T = collectionItemView;
        this.f42073H = this.f42079V.contains(Integer.valueOf(collectionItemView.getContentType()));
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("BUNDLE_KEY_TITLE")) == null) {
            throw new IllegalArgumentException("You must pass in a title for this fragment through the arguments Bundle!");
        }
        this.f42078U = string;
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        Context context = getContext();
        String str = this.f42078U;
        if (str == null) {
            C19981l.m26531m("shareSheetTitle");
            throw null;
        }
        C11650V c11650v = new C11650V(context, str, null);
        CollectionItemView collectionItemView = this.f42077T;
        if (collectionItemView == null) {
            C19981l.m26531m("itemToShare");
            throw null;
        }
        String str2 = this.f42078U;
        if (str2 == null) {
            C19981l.m26531m("shareSheetTitle");
            throw null;
        }
        b bVar = new b(collectionItemView, this, str2);
        ActivityC9033t activityC9033tRequireActivity = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
        SharePlatformEpoxyController sharePlatformEpoxyController = new SharePlatformEpoxyController(activityC9033tRequireActivity, bVar);
        sharePlatformEpoxyController.setData(c11650v);
        AbstractC22667u5 abstractC22667u5 = (AbstractC22667u5) C8878g.m11715d(inflater, R.layout.fragment_share_action_sheet, viewGroup, false, C8878g.f31039b);
        this.f42076Q = abstractC22667u5;
        if (abstractC22667u5 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        getActivity();
        abstractC22667u5.f75320Y.setLayoutManager(new LinearLayoutManager(1));
        AbstractC22667u5 abstractC22667u6 = this.f42076Q;
        if (abstractC22667u6 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC22667u6.f75320Y.setController(sharePlatformEpoxyController);
        AbstractC22667u5 abstractC22667u7 = this.f42076Q;
        if (abstractC22667u7 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        ScrollInterceptingEpoxyRecyclerView actionSheetList = abstractC22667u7.f75320Y;
        C19981l.m26524f(actionSheetList, "actionSheetList");
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C11934a.m16096c(actionSheetList, viewLifecycleOwner, null, false, 4);
        AbstractC22667u5 abstractC22667u8 = this.f42076Q;
        if (abstractC22667u8 != null) {
            return abstractC22667u8.f31017d;
        }
        C19981l.m26531m("binding");
        throw null;
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        AbstractC22667u5 abstractC22667u5 = this.f42076Q;
        if (abstractC22667u5 != null) {
            abstractC22667u5.f75320Y.m14892z0();
        } else {
            C19981l.m26531m("binding");
            throw null;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        a aVar;
        MediaControllerCompat mediaControllerCompat;
        C19981l.m26525g(dialog, "dialog");
        if (this.f42073H && (aVar = this.f42074L) != null && (mediaControllerCompat = this.f42075M) != null) {
            C19981l.m26522d(aVar);
            mediaControllerCompat.m11090e(aVar);
        }
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        if (this.f42073H) {
            Context context = getContext();
            C19981l.m26523e(context, "null cannot be cast to non-null type android.app.Activity");
            this.f42075M = MediaControllerCompat.m11086a((Activity) context);
            CollectionItemView collectionItemView = this.f42077T;
            if (collectionItemView == null) {
                C19981l.m26531m("itemToShare");
                throw null;
            }
            this.f42074L = new a(collectionItemView, this);
            MediaControllerCompat mediaControllerCompat = this.f42075M;
            if (mediaControllerCompat == null || mediaControllerCompat.m11087b() == null) {
                return;
            }
            a aVar = this.f42074L;
            if (aVar != null) {
                MediaControllerCompat mediaControllerCompat2 = this.f42075M;
                C19981l.m26522d(mediaControllerCompat2);
                MediaMetadataCompat mediaMetadataCompatM11087b = mediaControllerCompat2.m11087b();
                C19981l.m26524f(mediaMetadataCompatM11087b, "getMetadata(...)");
                aVar.mo11099a(mediaMetadataCompatM11087b);
            }
            if (this.f42074L != null) {
                MediaControllerCompat mediaControllerCompat3 = this.f42075M;
                C19981l.m26522d(mediaControllerCompat3);
                mediaControllerCompat3.m11088c();
            }
            MediaControllerCompat mediaControllerCompat4 = this.f42075M;
            if (mediaControllerCompat4 != null) {
                a aVar2 = this.f42074L;
                C19981l.m26522d(aVar2);
                mediaControllerCompat4.m11089d(aVar2, new Handler(Looper.getMainLooper()));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.U$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends MediaControllerCompat.AbstractC8568a {

        /* JADX INFO: renamed from: d */
        public final C11649U f42080d;

        /* JADX INFO: renamed from: e */
        public final CollectionItemView f42081e;

        /* JADX INFO: renamed from: f */
        public long f42082f = -1;

        public a(CollectionItemView collectionItemView, C11649U c11649u) {
            this.f42080d = c11649u;
            this.f42081e = collectionItemView;
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.AbstractC8568a
        /* JADX INFO: renamed from: a */
        public final void mo11099a(MediaMetadataCompat metadata) {
            C19981l.m26525g(metadata, "metadata");
            long j10 = metadata.f29615a.getLong(MediaSessionConstants.METADATA_KEY_PERSISTENT_ID, 0L);
            if (C19981l.m26527i(this.f42082f, -1) == 0) {
                this.f42082f = j10;
            }
            CollectionItemView collectionItemView = this.f42081e;
            collectionItemView.getPersistentId();
            if (j10 == 0 || collectionItemView.getPersistentId() == 0 || this.f42082f == j10 || j10 == collectionItemView.getPersistentId()) {
                return;
            }
            ExtensionsKt.m19317w(this.f42080d);
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.AbstractC8568a
        /* JADX INFO: renamed from: b */
        public final void mo11100b(PlaybackStateCompat playbackStateCompat) {
        }
    }
}
