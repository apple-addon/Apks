package com.apple.android.music.collection.mediaapi.controller;

import ai.C8537n;
import ai.C8543t;
import ai.InterfaceC8527d;
import ai.InterfaceC8534k;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.appcompat.app.DialogInterfaceC8598d;
import androidx.constraintlayout.widget.C8839c;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9130B;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9142L;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bb.ViewOnClickListenerC9909c;
import bb.ViewOnClickListenerC9910d;
import bi.AbstractC10052D;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import bi.C10085x;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10395M;
import com.airbnb.epoxy.C10438o;
import com.airbnb.epoxy.C10447q;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10413c0;
import com.airbnb.epoxy.InterfaceC10419e0;
import com.airbnb.epoxy.InterfaceC10421f0;
import com.airbnb.epoxy.InterfaceC10425h0;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C10550C1;
import com.apple.android.music.C10560F0;
import com.apple.android.music.C10570I1;
import com.apple.android.music.C10571J;
import com.apple.android.music.C10574K;
import com.apple.android.music.C10577L;
import com.apple.android.music.C12445i1;
import com.apple.android.music.C13439o1;
import com.apple.android.music.C13446p;
import com.apple.android.music.C14176q;
import com.apple.android.music.C15603v1;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.collection.mediaapi.viewmodel.C11148b;
import com.apple.android.music.collection.mediaapi.viewmodel.C11155i;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11154h;
import com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.common.DialogInterfaceOnClickListenerC11947s;
import com.apple.android.music.common.DialogInterfaceOnClickListenerC11949t;
import com.apple.android.music.common.DialogInterfaceOnClickListenerC11951u;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.common.actionsheet.ActionSheetDialogFragment;
import com.apple.android.music.common.actionsheet.C11656a0;
import com.apple.android.music.common.actionsheet.C11721s;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.LibraryAlbum;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicVideo;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.Work;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Views;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.profiles.C14086e;
import com.apple.android.music.profiles.ViewOnClickListenerC14073V;
import com.apple.android.music.radio2.ViewOnLongClickListenerC14254o;
import com.apple.android.music.settings2.fragment.ViewOnClickListenerC14887E;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.flexbox.FlexboxLayout;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p006A6.C0080f;
import p006A6.C0087m;
import p046C2.C0476b;
import p046C2.C0477c;
import p046C2.C0478d;
import p046C2.C0480f;
import p098Ea.C1053l;
import p118F9.C1355a;
import p134G4.C1505A;
import p134G4.C1524f;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p157H6.C1901b;
import p160Ha.InterfaceC1910a;
import p201J9.InterfaceC2854a;
import p262M9.C3671p;
import p298O4.C4360Q;
import p347Qb.C4777a;
import p485X8.ViewOnClickListenerC7688D;
import p505Y7.C7943b;
import p505Y7.TextureViewSurfaceTextureListenerC7945d;
import p579c8.C10150a;
import p609e.ActivityC18198i;
import p640fb.ViewOnClickListenerC18438a;
import p689i7.EnumC19125j;
import p712ja.C19465u0;
import p733ka.C19876d;
import p739kk.C19958b;
import p763m7.C20587f;
import p763m7.C20591j;
import p792o7.C21059B;
import p792o7.C21062E;
import p792o7.C21109n;
import p792o7.C21117r;
import p792o7.InterfaceC21058A;
import p792o7.ViewOnClickListenerC21105l;
import p792o7.ViewOnClickListenerC21107m;
import p792o7.ViewOnClickListenerC21111o;
import p803oi.InterfaceC21222a;
import p828q7.C21857a;
import p828q7.C21859c;
import p829q8.AbstractC22026J3;
import p829q8.AbstractC22075M1;
import p829q8.AbstractC22077M3;
import p829q8.AbstractC22088Me;
import p829q8.AbstractC22111O3;
import p829q8.AbstractC22262X2;
import p829q8.AbstractC22362cf;
import p829q8.AbstractC22540me;
import p829q8.AbstractC22543n0;
import p829q8.AbstractC22544n1;
import p829q8.AbstractC22645t0;
import p865s3.AbstractC23015a;
import p902ui.C23534e;
import p902ui.C23539j;
import p943x2.ViewTreeObserverOnPreDrawListenerC24898t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0002¨\u0001\b\u0007\u0018\u0000 Å\u00012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00012\u00020\u0005:\u0002Æ\u0001B=\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0016J)\u0010\u001a\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010#\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00142\b\u0010%\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0014¢\u0006\u0004\b(\u0010\u0016J#\u0010+\u001a\u00020\u00142\b\u0010*\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b+\u0010,J/\u00105\u001a\u00020\u00142\u0006\u0010.\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J%\u00109\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0006\u00108\u001a\u00020\u0004¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\u00020\u00042\u0006\u0010;\u001a\u00020)¢\u0006\u0004\b<\u0010=J!\u0010?\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0016¢\u0006\u0004\b?\u0010@J!\u0010A\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0016¢\u0006\u0004\bA\u0010@J!\u0010B\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0016¢\u0006\u0004\bB\u0010@J!\u0010C\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0016¢\u0006\u0004\bC\u0010@J!\u0010D\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0016¢\u0006\u0004\bD\u0010@J\u0015\u0010F\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u0002¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020\u0014¢\u0006\u0004\bH\u0010\u0016J\u0019\u0010K\u001a\u0004\u0018\u00010J2\u0006\u0010I\u001a\u00020\u0002H\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010O\u001a\u00020\u00142\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bO\u0010PJ\u0019\u0010R\u001a\u00020\u00142\b\u0010N\u001a\u0004\u0018\u00010QH\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010T\u001a\u00020\u00142\u0006\u0010I\u001a\u00020)H\u0002¢\u0006\u0004\bT\u0010UJ+\u0010Z\u001a\u00020\u00142\u0006\u0010W\u001a\u00020V2\b\u0010X\u001a\u0004\u0018\u00010\u00042\b\u0010Y\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bZ\u0010[J'\u0010\\\u001a\u00020\u0014*\u00020V2\b\u0010X\u001a\u0004\u0018\u00010\u00042\b\u0010Y\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\\\u0010[J3\u0010b\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00022\u0006\u0010^\u001a\u00020]2\u0012\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040`0_H\u0002¢\u0006\u0004\bb\u0010cJ-\u0010g\u001a\u0004\u0018\u00010\u00042\u0006\u0010^\u001a\u00020]2\b\u0010d\u001a\u0004\u0018\u00010\u00042\b\u0010f\u001a\u0004\u0018\u00010eH\u0002¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u0002H\u0002¢\u0006\u0004\bi\u0010GJ'\u0010k\u001a\u00020!2\u0006\u0010I\u001a\u00020\u00022\u000e\u0010j\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010`H\u0002¢\u0006\u0004\bk\u0010lJ\u0017\u0010n\u001a\u00020m2\u0006\u0010I\u001a\u00020\u0002H\u0002¢\u0006\u0004\bn\u0010oJ\u0019\u0010p\u001a\u0004\u0018\u00010\u00042\u0006\u0010;\u001a\u00020)H\u0002¢\u0006\u0004\bp\u0010=J\u0019\u0010q\u001a\u0004\u0018\u00010\u00042\u0006\u0010;\u001a\u00020)H\u0002¢\u0006\u0004\bq\u0010=J\u0019\u0010s\u001a\u00020\u00142\b\u0010r\u001a\u0004\u0018\u00010QH\u0002¢\u0006\u0004\bs\u0010SJ\u0019\u0010t\u001a\u00020\u00142\b\u0010r\u001a\u0004\u0018\u00010QH\u0002¢\u0006\u0004\bt\u0010SJ\u0017\u0010v\u001a\u00020!2\u0006\u0010u\u001a\u00020)H\u0002¢\u0006\u0004\bv\u0010wJ'\u0010}\u001a\u00020\u00142\u0006\u0010x\u001a\u00020\u00042\u0006\u0010z\u001a\u00020y2\u0006\u0010|\u001a\u00020{H\u0002¢\u0006\u0004\b}\u0010~J!\u0010\u007f\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0002¢\u0006\u0004\b\u007f\u0010@J\u0012\u0010\u0080\u0001\u001a\u000203H\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001a\u0010\u0082\u0001\u001a\u0002032\u0006\u0010x\u001a\u00020\u0004H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0019\u0010\u0084\u0001\u001a\u00020\u00142\u0006\u0010>\u001a\u00020!H\u0002¢\u0006\u0005\b\u0084\u0001\u0010$J\u0011\u0010\u0085\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u0085\u0001\u0010\u0016JB\u0010\u008a\u0001\u001a\u00020!2\u0007\u0010\u0086\u0001\u001a\u00020)2\u001c\u0010\u0088\u0001\u001a\u0017\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u0003\u0018\u00010\u0087\u00012\u0007\u0010\u0089\u0001\u001a\u00020!H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u008c\u0001R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\t\u0010\u008d\u0001R\u001a\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\u000f\n\u0005\b\u000b\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u0091\u0001R\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u0092\u0001R\u001b\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001e\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u000e\n\u0005\b\"\u0010\u0095\u0001\u0012\u0005\b\u0096\u0001\u0010\u0016R\u0017\u0010\u0097\u0001\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0095\u0001R\u0017\u0010\u0098\u0001\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0095\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R$\u0010\u0088\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020!0\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u009d\u0001R\u0018\u0010\u009f\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0018\u0010¢\u0001\u001a\u00030¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R&\u0010¤\u0001\u001a\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020!0\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010\u009d\u0001R\u001b\u0010¥\u0001\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R!\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040`0_8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\ba\u0010§\u0001R\u001a\u0010©\u0001\u001a\u00030¨\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R,\u0010¬\u0001\u001a\u0005\u0018\u00010«\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R(\u0010I\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bI\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0005\bµ\u0001\u0010GR\u001b\u0010¶\u0001\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u0017\u0010¸\u0001\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010\u0095\u0001R\u0017\u0010¹\u0001\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010\u0095\u0001R\u0017\u0010º\u0001\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010\u0095\u0001R\u0018\u0010¾\u0001\u001a\u00030»\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b¼\u0001\u0010½\u0001R\u0017\u0010¿\u0001\u001a\u0002038BX\u0082\u0004¢\u0006\b\u001a\u0006\b¿\u0001\u0010\u0081\u0001R\u0017\u0010Â\u0001\u001a\u00020!8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÀ\u0001\u0010Á\u0001R\u0018\u0010Ä\u0001\u001a\u00030»\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÃ\u0001\u0010½\u0001¨\u0006É\u0001²\u0006\u000e\u0010È\u0001\u001a\u00030Ç\u00018\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "Lcom/apple/android/music/mediaapi/models/Album;", "", "", "LHa/a;", "Le/i;", "context", "Lo7/A;", "callbacks", "Lcom/apple/android/music/collection/mediaapi/controller/b;", "albumPresenter", "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "floatingElementsViewModel", "Landroid/os/Bundle;", "arguments", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(Le/i;Lo7/A;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Landroid/os/Bundle;Landroidx/lifecycle/C;)V", "", "pauseMotion", "()V", "restartMotion", "data", "data2", "buildModels", "(Lcom/apple/android/music/mediaapi/models/Album;Ljava/util/Set;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "", "launchMode", "setLaunchMode", "(I)V", "bannerTitle", "setUpsellBannerTitle", "(Ljava/lang/String;)V", "clearCachedHeader", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "albumCollection", "onActionButtonClicked", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Integer;)V", "Landroidx/fragment/app/t;", "activity", "Lcom/apple/android/music/model/CollectionItemView;", LookupType.ITEM, "LF9/a;", "filter", "", "libraryMode", "showActionSheet", "(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;LF9/a;Z)V", "Landroid/content/Context;", "shareTitle", "shareItem", "(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)V", "track", "constructTrackItemId", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "position", "onAddToLibraryItemActionSwiped", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "onDownloadItemActionSwiped", "onDeleteFromLibraryItemActionSwiped", "onPlayNextItemActionSwiped", "onAddToQueueItemActionSwiped", "autoPlayAlbum", "automaticPlay", "(Lcom/apple/android/music/mediaapi/models/Album;)V", "clear", Relationship.ALBUM_RELATIONSHIP_KEY, "Lcom/airbnb/epoxy/l;", "buildHeaderModelInternal", "(Lcom/apple/android/music/mediaapi/models/Album;)Lcom/airbnb/epoxy/l;", "Lq8/n1;", "buttonGroup", "setupPlaybackButtonListeners", "(Lq8/n1;)V", "Landroid/view/ViewGroup;", "clearPlaybackButtonListeners", "(Landroid/view/ViewGroup;)V", "handleAlbumActionButtonClick", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroid/view/TextureView;", "motionView", "videoAssetUrl", "albumName", "startCatalogHeaderMotionIfNeeded", "(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V", "createAndAssignMotionManager", "Lcom/apple/android/music/model/ArtworkVariantType;", "artworkTokenFlavor", "Landroidx/lifecycle/MutableLiveData;", "", "liveImageUrls", "populateNonUberArtwork", "(Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/model/ArtworkVariantType;Landroidx/lifecycle/MutableLiveData;)V", "libraryArtworkToken", "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;", "editorialVideo", "getMotionAssetUrl", "(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;)Ljava/lang/String;", "buildModelsInternal", "albumTracks", "getTrackCount", "(Lcom/apple/android/music/mediaapi/models/Album;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "", "getDurationInMillis", "(Lcom/apple/android/music/mediaapi/models/Album;)J", "getItemTitle", "getTrackSubTitle", "container", "setAudioBadgingListeners", "clearAudioBadgingListeners", "entity", "getInstanceCount", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "key", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "view", "Lm7/j;", TtmlNode.TAG_STYLE, "addExtraSection", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lm7/j;)V", "onSwipeItem", "isMediaLibraryReady", "()Z", "isDirectlyRelatedContentSection", "(Ljava/lang/String;)Z", "putBackSwipedItem", "postError", "mediaEntity", "", "idsToIndex", "defaultIndex", "getMediaEntityIndex", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;I)I", "Le/i;", "Lo7/A;", "Lcom/apple/android/music/collection/mediaapi/controller/b;", "getAlbumPresenter", "()Lcom/apple/android/music/collection/mediaapi/controller/b;", "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "Landroid/os/Bundle;", "staticUpsellBannerTitle", "Ljava/lang/String;", "I", "getLaunchMode$annotations", "STANDARD_SWOOSH_ITEMS_COLUMN_COUNT", "PROFILE_SWOOSH_ITEMS_COLUMN_COUNT", "Lo7/E;", "albumPageViewController", "Lo7/E;", "", "Ljava/util/Map;", "Lcom/airbnb/epoxy/M;", "mVisibilityTracker", "Lcom/airbnb/epoxy/M;", "LY7/b;", "mMotionMgrRegistry", "LY7/b;", "mDuplicateIds", "currentlyPreviewingSuggestedItem", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroidx/lifecycle/MutableLiveData;", "com/apple/android/music/collection/mediaapi/controller/AlbumPageController$n", "mModelBuildLstnr", "Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$n;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "pageData", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getPageData", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "setPageData", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "Lcom/apple/android/music/mediaapi/models/Album;", "getAlbum", "()Lcom/apple/android/music/mediaapi/models/Album;", "setAlbum", "cachedHeader", "Lcom/airbnb/epoxy/l;", "endSpacing", "itemSpacing", "peek", "Lm7/f;", "getColorScheme", "()Lm7/f;", "colorScheme", "isDarkArtwork", "getArtworkBGColor", "()I", "artworkBGColor", "getArtworkColorScheme", "artworkColorScheme", "Companion", "b", "Lcom/apple/android/music/common/MainActivityViewModel;", "mainViewModel", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AlbumPageController extends Typed2EpoxyController<Album, Set<? extends String>> implements InterfaceC1910a {
    public static final int $stable = 8;
    public static final String HEADER_KEY = "Header";
    private static final String TAG = "AlbumPageController";
    private final int PROFILE_SWOOSH_ITEMS_COLUMN_COUNT;
    private final int STANDARD_SWOOSH_ITEMS_COLUMN_COUNT;
    private Album album;
    private final C21062E albumPageViewController;
    private final C10746b albumPresenter;
    private final Bundle arguments;
    private AbstractC10432l cachedHeader;
    private InterfaceC21058A callbacks;
    private final ActivityC18198i context;
    private MediaEntity currentlyPreviewingSuggestedItem;
    private final int endSpacing;
    private final FloatingElementsViewModel floatingElementsViewModel;
    private final Map<String, Integer> idsToIndex;
    private final int itemSpacing;
    private int launchMode;
    private final MutableLiveData<String[]> liveImageUrls;
    private final Map<String, Integer> mDuplicateIds;
    private C10693n mModelBuildLstnr;
    private final C7943b mMotionMgrRegistry;
    private final C10395M mVisibilityTracker;
    private MediaApiResponse pageData;
    private final int peek;
    private String staticUpsellBannerTitle;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.AlbumPageController$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10680a implements InterfaceC9130B {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC9131C f39607a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AlbumPageController f39608b;

        public C10680a(InterfaceC9131C interfaceC9131C, AlbumPageController albumPageController) {
            this.f39607a = interfaceC9131C;
            this.f39608b = albumPageController;
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_STOP)
        public final void pauseAllMotion() {
            this.f39608b.pauseMotion();
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_DESTROY)
        public final void removeSelf() {
            String unused = AlbumPageController.TAG;
            this.f39607a.getLifecycle().mo12772d(this);
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_START)
        public final void restartMotionOnVisibleCards() {
            this.f39608b.restartMotion();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.AlbumPageController$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10682c extends C10574K {

        /* JADX INFO: renamed from: f0 */
        public final /* synthetic */ Album f39610f0;

        public C10682c(Album album) {
            this.f39610f0 = album;
        }

        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public final void mo2366u(AbstractC10432l.a vh2) {
            String str;
            C19981l.m26525g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f38088a;
            AbstractC22026J3 abstractC22026J3 = viewDataBinding instanceof AbstractC22026J3 ? (AbstractC22026J3) viewDataBinding : null;
            if (abstractC22026J3 == null || (str = abstractC22026J3.f71950s0) == null) {
                return;
            }
            TextureView videoTexture = abstractC22026J3.f71947p0;
            C19981l.m26524f(videoTexture, "videoTexture");
            AlbumPageController.this.createAndAssignMotionManager(videoTexture, str, this.f39610f0.getTitle());
        }

        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public final void mo10216v(AbstractC10432l.a vh2) {
            C19981l.m26525g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f38088a;
            AbstractC22026J3 abstractC22026J3 = viewDataBinding instanceof AbstractC22026J3 ? (AbstractC22026J3) viewDataBinding : null;
            if (abstractC22026J3 != null) {
                TextureView textureView = abstractC22026J3.f71947p0;
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView.getSurfaceTextureListener();
                TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d ? (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener : null;
                if (textureViewSurfaceTextureListenerC7945d != null) {
                    textureViewSurfaceTextureListenerC7945d.m10406e();
                    textureView.setSurfaceTextureListener(null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.AlbumPageController$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10683d extends C10577L {

        /* JADX INFO: renamed from: i0 */
        public final /* synthetic */ Album f39612i0;

        public C10683d(Album album) {
            this.f39612i0 = album;
        }

        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public final void mo2366u(AbstractC10432l.a vh2) {
            String str;
            C19981l.m26525g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f38088a;
            AbstractC22077M3 abstractC22077M3 = viewDataBinding instanceof AbstractC22077M3 ? (AbstractC22077M3) viewDataBinding : null;
            if (abstractC22077M3 == null || (str = abstractC22077M3.f72211s0) == null) {
                return;
            }
            TextureView motionView = abstractC22077M3.f72205m0;
            C19981l.m26524f(motionView, "motionView");
            AlbumPageController.this.createAndAssignMotionManager(motionView, str, this.f39612i0.getTitle());
        }

        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public final void mo10216v(AbstractC10432l.a vh2) {
            C19981l.m26525g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f38088a;
            AbstractC22077M3 abstractC22077M3 = viewDataBinding instanceof AbstractC22077M3 ? (AbstractC22077M3) viewDataBinding : null;
            if (abstractC22077M3 != null) {
                TextureView textureView = abstractC22077M3.f72205m0;
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView.getSurfaceTextureListener();
                TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d ? (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener : null;
                if (textureViewSurfaceTextureListenerC7945d != null) {
                    textureViewSurfaceTextureListenerC7945d.m10406e();
                    textureView.setSurfaceTextureListener(null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.AlbumPageController$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10684e implements InterfaceC10425h0<C10577L, AbstractC10432l.a> {
        @Override // com.airbnb.epoxy.InterfaceC10425h0
        /* JADX INFO: renamed from: a */
        public final void mo4045a(AbstractC10432l abstractC10432l, AbstractC10432l.a aVar, float f10, float f11, int i10, int i11) {
            ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
            AbstractC22077M3 abstractC22077M3 = viewDataBinding instanceof AbstractC22077M3 ? (AbstractC22077M3) viewDataBinding : null;
            if (abstractC22077M3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = abstractC22077M3.f72205m0.getSurfaceTextureListener();
                if (abstractC22077M3.f72211s0 == null || !(surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d)) {
                    return;
                }
                if (f11 >= 100.0f || f11 == 0.0f) {
                    String unused = AlbumPageController.TAG;
                    ((TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener).mo7364c();
                }
                if (f10 > 0.0f) {
                    TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
                    if (!textureViewSurfaceTextureListenerC7945d.mo7364c()) {
                        String unused2 = AlbumPageController.TAG;
                        textureViewSurfaceTextureListenerC7945d.mo7363b();
                        return;
                    }
                }
                if (f10 <= 0.0f) {
                    TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d2 = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
                    if (textureViewSurfaceTextureListenerC7945d2.mo7364c()) {
                        String unused3 = AlbumPageController.TAG;
                        textureViewSurfaceTextureListenerC7945d2.mo7362a();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.AlbumPageController$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10685f implements InterfaceC10425h0<C10574K, AbstractC10432l.a> {
        @Override // com.airbnb.epoxy.InterfaceC10425h0
        /* JADX INFO: renamed from: a */
        public final void mo4045a(AbstractC10432l abstractC10432l, AbstractC10432l.a aVar, float f10, float f11, int i10, int i11) {
            ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
            AbstractC22026J3 abstractC22026J3 = viewDataBinding instanceof AbstractC22026J3 ? (AbstractC22026J3) viewDataBinding : null;
            if (abstractC22026J3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = abstractC22026J3.f71947p0.getSurfaceTextureListener();
                if (abstractC22026J3.f71950s0 == null || !(surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d)) {
                    return;
                }
                if (f11 >= 100.0f || f11 == 0.0f) {
                    String unused = AlbumPageController.TAG;
                    ((TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener).mo7364c();
                }
                if (f10 > 0.0f) {
                    TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
                    if (!textureViewSurfaceTextureListenerC7945d.mo7364c()) {
                        String unused2 = AlbumPageController.TAG;
                        textureViewSurfaceTextureListenerC7945d.mo7363b();
                        return;
                    }
                }
                if (f10 <= 0.0f) {
                    TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d2 = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
                    if (textureViewSurfaceTextureListenerC7945d2.mo7364c()) {
                        String unused3 = AlbumPageController.TAG;
                        textureViewSurfaceTextureListenerC7945d2.mo7362a();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.AlbumPageController$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10686g extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC18198i f39613a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10686g(ActivityC18198i activityC18198i) {
            super(0);
            this.f39613a = activityC18198i;
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            return this.f39613a.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.AlbumPageController$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10687h extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC18198i f39614a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10687h(ActivityC18198i activityC18198i) {
            super(0);
            this.f39614a = activityC18198i;
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return this.f39614a.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.AlbumPageController$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10688i extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC18198i f39615a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10688i(ActivityC18198i activityC18198i) {
            super(0);
            this.f39615a = activityC18198i;
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return this.f39615a.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.AlbumPageController$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class RunnableC10689j implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC22077M3 f39616a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AlbumPageController f39617b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Integer f39618c;

        public RunnableC10689j(FlexboxLayout flexboxLayout, AbstractC22077M3 abstractC22077M3, AlbumPageController albumPageController, Integer num) {
            this.f39616a = abstractC22077M3;
            this.f39617b = albumPageController;
            this.f39618c = num;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC22077M3 abstractC22077M3 = this.f39616a;
            int size = abstractC22077M3.f72192Z.getFlexLines().size();
            CustomTextView customTextView = abstractC22077M3.f72191Y;
            CustomTextView customTextView2 = abstractC22077M3.f72193a0;
            if (size != 1 || !C10746b.c.m15437h(this.f39617b.context, this.f39618c)) {
                customTextView2.setVisibility(8);
                customTextView.setVisibility(8);
                return;
            }
            String str = abstractC22077M3.f72215w0;
            if (str == null || C1708A.m2860Q(str)) {
                customTextView2.setVisibility(8);
                customTextView.setVisibility(8);
            } else {
                customTextView2.setVisibility(0);
                customTextView.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.AlbumPageController$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class RunnableC10690k implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC22026J3 f39619a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AlbumPageController f39620b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Integer f39621c;

        public RunnableC10690k(FlexboxLayout flexboxLayout, AbstractC22026J3 abstractC22026J3, AlbumPageController albumPageController, Integer num) {
            this.f39619a = abstractC22026J3;
            this.f39620b = albumPageController;
            this.f39621c = num;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC22026J3 abstractC22026J3 = this.f39619a;
            int size = abstractC22026J3.f71933b0.getFlexLines().size();
            CustomTextView customTextView = abstractC22026J3.f71932a0;
            CustomTextView customTextView2 = abstractC22026J3.f71934c0;
            if (size != 1 || !C10746b.c.m15437h(this.f39620b.context, this.f39621c)) {
                customTextView2.setVisibility(4);
                if (customTextView != null) {
                    customTextView.setVisibility(4);
                    return;
                }
                return;
            }
            String str = abstractC22026J3.f71954w0;
            if (str == null || C1708A.m2860Q(str)) {
                customTextView2.setVisibility(8);
                if (customTextView != null) {
                    customTextView.setVisibility(8);
                    return;
                }
                return;
            }
            customTextView2.setVisibility(0);
            if (customTextView != null) {
                customTextView.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.AlbumPageController$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10691l implements InterfaceC10411b0<C12445i1, AbstractC10432l.a> {
        public C10691l() {
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            InterfaceC11153g interfaceC11153gMo27819j;
            PageRenderEvent pageRenderEventMetricsPageRenderEvent;
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22111O3 abstractC22111O3 = viewDataBinding instanceof AbstractC22111O3 ? (AbstractC22111O3) viewDataBinding : null;
            if (abstractC22111O3 != null) {
                AlbumPageController albumPageController = AlbumPageController.this;
                C10745a c10745a = new C10745a(albumPageController);
                InterfaceC21058A interfaceC21058A = albumPageController.callbacks;
                abstractC22111O3.mo11685g0(interfaceC21058A != null ? interfaceC21058A.getViewLifecycleOwner() : null);
                abstractC22111O3.mo28692o0(c10745a);
                abstractC22111O3.mo28693p0(albumPageController.albumPageViewController);
                abstractC22111O3.f72416Z.setOnClickListener(new ViewOnClickListenerC14887E(albumPageController, 1));
                InterfaceC21058A interfaceC21058A2 = albumPageController.callbacks;
                if (interfaceC21058A2 == null || (interfaceC11153gMo27819j = interfaceC21058A2.mo27819j()) == null || (pageRenderEventMetricsPageRenderEvent = interfaceC11153gMo27819j.getMetricsPageRenderEvent()) == null) {
                    return;
                }
                pageRenderEventMetricsPageRenderEvent.setPageEndTime(System.currentTimeMillis());
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.AlbumPageController$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC10692m implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ TextureView f39623a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ TextureViewSurfaceTextureListenerC7945d f39624b;

        public ViewOnLayoutChangeListenerC10692m(TextureView textureView, TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d) {
            this.f39623a = textureView;
            this.f39624b = textureViewSurfaceTextureListenerC7945d;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            TextureView textureView = this.f39623a;
            TextureView.SurfaceTextureListener surfaceTextureListener = textureView.getSurfaceTextureListener();
            TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = this.f39624b;
            if (surfaceTextureListener == textureViewSurfaceTextureListenerC7945d) {
                textureViewSurfaceTextureListenerC7945d.m10407f(view.getWidth(), view.getHeight());
                SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
                if (surfaceTexture != null) {
                    textureViewSurfaceTextureListenerC7945d.m10405d(surfaceTexture);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.AlbumPageController$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10693n implements InterfaceC10413c0 {
        public C10693n() {
        }

        @Override // com.airbnb.epoxy.InterfaceC10413c0
        /* JADX INFO: renamed from: a */
        public final void mo14940a(C10438o result) {
            C19981l.m26525g(result, "result");
            AlbumPageController.this.mDuplicateIds.clear();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.AlbumPageController$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC10694o implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC10694o() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            AlbumPageController.this.restartMotion();
        }
    }

    public /* synthetic */ AlbumPageController(ActivityC18198i activityC18198i, InterfaceC21058A interfaceC21058A, C10746b c10746b, FloatingElementsViewModel floatingElementsViewModel, Bundle bundle, InterfaceC9131C interfaceC9131C, int i10, C19976g c19976g) {
        this(activityC18198i, interfaceC21058A, c10746b, floatingElementsViewModel, (i10 & 16) != 0 ? null : bundle, interfaceC9131C);
    }

    private final void addExtraSection(final String key, Relationship view, C20591j style) {
        SpannableString spannableString;
        final Relationship relationship;
        InterfaceC10419e0 interfaceC10419e0;
        Object obj;
        String subtitle;
        Integer trackCount;
        int i10 = 6;
        MediaEntity[] entities = view.getEntities();
        MediaEntity mediaEntity = entities != null ? (MediaEntity) C10075n.m14359S(entities) : null;
        boolean z10 = this.albumPresenter.f39740b;
        view.getTitle();
        if (mediaEntity != null) {
            mediaEntity.getContentType();
        }
        String next = view.getNext();
        boolean z11 = next == null || C1708A.m2860Q(next);
        C10560F0 c10560f0 = new C10560F0();
        c10560f0.m14988p("extra:header:" + key);
        if (z11) {
            spannableString = new SpannableString(view.getTitle());
        } else {
            C8543t c8543t = C19876d.f64268a;
            spannableString = C19876d.a.m26342j(this.context, view.getTitle());
        }
        c10560f0.m15212O(spannableString);
        c10560f0.m15211N(false);
        Float fValueOf = Float.valueOf(style.f66811a);
        c10560f0.m14991t();
        c10560f0.f38582Q = fValueOf;
        int i11 = style.f66813c;
        Integer numValueOf = Integer.valueOf(i11);
        c10560f0.m14991t();
        c10560f0.f38585V = numValueOf;
        c10560f0.m14991t();
        Integer num = style.f66814d;
        c10560f0.f38584U = num;
        Boolean boolValueOf = Boolean.valueOf(isDarkArtwork());
        c10560f0.m14991t();
        c10560f0.f38583T = boolValueOf;
        if (z11) {
            relationship = view;
            interfaceC10419e0 = null;
        } else {
            relationship = view;
            interfaceC10419e0 = new InterfaceC10419e0() { // from class: o7.z
                @Override // com.airbnb.epoxy.InterfaceC10419e0
                /* JADX INFO: renamed from: i */
                public final void mo222i(AbstractC10469w abstractC10469w, Object obj2, View view2, int i12) {
                    AlbumPageController.addExtraSection$lambda$109$lambda$108(this.f68729a, relationship, key, (C10560F0) abstractC10469w, (AbstractC10432l.a) obj2, view2, i12);
                }
            };
        }
        c10560f0.m14991t();
        if (interfaceC10419e0 == null) {
            c10560f0.f38586W = null;
        } else {
            c10560f0.f38586W = new ViewOnClickListenerC10448q0(interfaceC10419e0);
        }
        add(c10560f0);
        C10150a c10150a = new C10150a();
        c10150a.m14988p("extra:carousel:" + key);
        if (mediaEntity != null) {
            if (mediaEntity.getContentType() == 6 || mediaEntity.getContentType() == 37) {
                c10150a.m14685G(this.PROFILE_SWOOSH_ITEMS_COLUMN_COUNT);
            } else {
                c10150a.m14685G(this.STANDARD_SWOOSH_ITEMS_COLUMN_COUNT);
            }
        }
        c10150a.m14690L(this.peek);
        c10150a.m14689K(new Carousel.C10380b(this.endSpacing, this.context.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top), this.endSpacing, this.context.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), this.itemSpacing));
        c10150a.m14991t();
        c10150a.f37177L = i11;
        if (relationship.getEntities() != null) {
            MediaEntity[] entities2 = relationship.getEntities();
            if (entities2 == null) {
                entities2 = new MediaEntity[0];
            }
            ArrayList arrayList = new ArrayList();
            for (final MediaEntity mediaEntity2 : entities2) {
                if (mediaEntity2.getAttributes() == null) {
                    obj = null;
                } else if (mediaEntity2 instanceof SocialProfile) {
                    C10550C1 c10550c1 = new C10550C1();
                    c10550c1.m14988p(mediaEntity2.getId());
                    String artworkBGColor = mediaEntity2.getArtworkBGColor();
                    c10550c1.m14991t();
                    c10550c1.f38533x = artworkBGColor;
                    SocialProfile socialProfile = (SocialProfile) mediaEntity2;
                    Integer numValueOf2 = Integer.valueOf(socialProfile.getContentType());
                    c10550c1.m14991t();
                    c10550c1.f38527Q = numValueOf2;
                    String imageUrl = mediaEntity2.getImageUrl();
                    c10550c1.m14991t();
                    c10550c1.f38532l = imageUrl;
                    float imageAspectRatio = mediaEntity2.getImageAspectRatio();
                    c10550c1.m14991t();
                    c10550c1.f38528T = imageAspectRatio;
                    EnumC12444i0 enumC12444i0M16367a = EnumC12444i0.m16367a(mediaEntity2);
                    c10550c1.m14991t();
                    c10550c1.f38524H = enumC12444i0M16367a;
                    String title = socialProfile.getTitle();
                    c10550c1.m14991t();
                    c10550c1.f38525L = title;
                    String subtitle2 = socialProfile.getSubtitle();
                    c10550c1.m14991t();
                    c10550c1.f38526M = subtitle2;
                    Boolean boolValueOf2 = Boolean.valueOf(isDarkArtwork());
                    c10550c1.m14991t();
                    c10550c1.f38529U = boolValueOf2;
                    c10550c1.m14991t();
                    c10550c1.f38530V = num;
                    C1053l c1053l = new C1053l(this, 2, mediaEntity2);
                    c10550c1.m14991t();
                    c10550c1.f38531k = c1053l;
                    obj = c10550c1;
                } else {
                    if (C19981l.m26521c(key, "other-versions")) {
                        Attributes attributes = mediaEntity2.getAttributes();
                        int iIntValue = (attributes == null || (trackCount = attributes.getTrackCount()) == null) ? 0 : trackCount.intValue();
                        subtitle = this.context.getResources().getQuantityString(R.plurals.song_number, iIntValue, Integer.valueOf(iIntValue));
                    } else {
                        subtitle = mediaEntity2.getSubtitle();
                    }
                    C15603v1 c15603v1 = new C15603v1();
                    c15603v1.m14988p(mediaEntity2.getId());
                    String artworkBGColor2 = mediaEntity2.getArtworkBGColor();
                    c15603v1.m14991t();
                    c15603v1.f52893H = artworkBGColor2;
                    Integer numValueOf3 = Integer.valueOf(mediaEntity2.getContentType());
                    c15603v1.m14991t();
                    c15603v1.f52899V = numValueOf3;
                    String imageUrl2 = mediaEntity2.getImageUrl();
                    c15603v1.m14991t();
                    c15603v1.f52911y = imageUrl2;
                    float imageAspectRatio2 = mediaEntity2.getImageAspectRatio();
                    c15603v1.m14991t();
                    c15603v1.f52900W = imageAspectRatio2;
                    EnumC12444i0 enumC12444i0M16367a2 = EnumC12444i0.m16367a(mediaEntity2);
                    c15603v1.m14991t();
                    c15603v1.f52895M = enumC12444i0M16367a2;
                    String title2 = mediaEntity2.getTitle();
                    c15603v1.m14991t();
                    c15603v1.f52896Q = title2;
                    boolean zM15436g = C10746b.c.m15436g(mediaEntity2);
                    c15603v1.m14991t();
                    c15603v1.f52903Z = zM15436g;
                    boolean zIsExplicit = mediaEntity2.isExplicit();
                    c15603v1.m14991t();
                    c15603v1.f52902Y = zIsExplicit;
                    c15603v1.m14991t();
                    c15603v1.f52897T = subtitle;
                    Boolean boolValueOf3 = Boolean.valueOf(isDarkArtwork());
                    c15603v1.m14991t();
                    c15603v1.f52906c0 = boolValueOf3;
                    c15603v1.m14991t();
                    c15603v1.f52907d0 = num;
                    InterfaceC10411b0<C15603v1, AbstractC10432l.a> interfaceC10411b0 = new InterfaceC10411b0() { // from class: o7.g
                        @Override // com.airbnb.epoxy.InterfaceC10411b0
                        public final void onModelBound(AbstractC10469w abstractC10469w, Object obj2, int i12) {
                            AlbumPageController.addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118(this.f68642a, mediaEntity2, (C15603v1) abstractC10469w, (AbstractC10432l.a) obj2, i12);
                        }
                    };
                    c15603v1.m14991t();
                    c15603v1.f52908k = interfaceC10411b0;
                    C1901b c1901b = new C1901b(subtitle, i10, this);
                    c15603v1.m14991t();
                    c15603v1.f52909l = c1901b;
                    obj = c15603v1;
                }
                if (obj != null) {
                    arrayList.add(obj);
                }
            }
            c10150a.m14684F(arrayList);
        }
        add(c10150a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addExtraSection$lambda$109$lambda$108(AlbumPageController albumPageController, Relationship relationship, String str, C10560F0 c10560f0, AbstractC10432l.a aVar, View view, int i10) {
        C21062E c21062e = albumPageController.albumPageViewController;
        C19981l.m26522d(view);
        c21062e.m16103B0(relationship, view, str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113(AlbumPageController albumPageController, MediaEntity mediaEntity, C10550C1 c10550c1, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22362cf abstractC22362cf = viewDataBinding instanceof AbstractC22362cf ? (AbstractC22362cf) viewDataBinding : null;
        if (abstractC22362cf != null) {
            int i11 = 1;
            ViewOnClickListenerC7688D viewOnClickListenerC7688D = new ViewOnClickListenerC7688D(albumPageController, mediaEntity, i10, i11);
            ConstraintLayout constraintLayout = abstractC22362cf.f73775b0;
            constraintLayout.setOnClickListener(viewOnClickListenerC7688D);
            constraintLayout.setOnLongClickListener(new ViewOnLongClickListenerC14254o(albumPageController, mediaEntity, i10, i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113$lambda$112$lambda$110 */
    public static final void m15287x69956975(AlbumPageController albumPageController, MediaEntity mediaEntity, int i10, View view) {
        C21062E c21062e = albumPageController.albumPageViewController;
        C19981l.m26522d(view);
        c21062e.mo2719j(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113$lambda$112$lambda$111 */
    public static final boolean m15288x69956976(AlbumPageController albumPageController, MediaEntity mediaEntity, int i10, View view) {
        C21062E c21062e = albumPageController.albumPageViewController;
        C19981l.m26522d(view);
        return c21062e.mo2721q(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118(final AlbumPageController albumPageController, final MediaEntity mediaEntity, C15603v1 c15603v1, AbstractC10432l.a aVar, final int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22088Me abstractC22088Me = viewDataBinding instanceof AbstractC22088Me ? (AbstractC22088Me) viewDataBinding : null;
        if (abstractC22088Me != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: o7.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AlbumPageController.m15289x305a299(this.f68645a, mediaEntity, i10, view);
                }
            };
            ConstraintLayout constraintLayout = abstractC22088Me.f72294c0;
            constraintLayout.setOnClickListener(onClickListener);
            constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: o7.i
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return AlbumPageController.m15290x305a29a(this.f68650a, mediaEntity, i10, view);
                }
            });
            abstractC22088Me.f72295d0.setMaxLines(2);
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            layoutParams.height = albumPageController.context.getResources().getInteger(R.integer.custom_match_parent);
            constraintLayout.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118$lambda$117$lambda$114 */
    public static final void m15289x305a299(AlbumPageController albumPageController, MediaEntity mediaEntity, int i10, View view) {
        C21062E c21062e = albumPageController.albumPageViewController;
        C19981l.m26522d(view);
        c21062e.mo2719j(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118$lambda$117$lambda$115 */
    public static final boolean m15290x305a29a(AlbumPageController albumPageController, MediaEntity mediaEntity, int i10, View view) {
        C21062E c21062e = albumPageController.albumPageViewController;
        C19981l.m26522d(view);
        return c21062e.mo2721q(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addExtraSection$lambda$124$lambda$123$lambda$122$lambda$121(String str, AlbumPageController albumPageController, C15603v1 c15603v1, AbstractC10432l.a aVar) {
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22088Me abstractC22088Me = viewDataBinding instanceof AbstractC22088Me ? (AbstractC22088Me) viewDataBinding : null;
        if (abstractC22088Me != null) {
            abstractC22088Me.f72295d0.setMaxLines(TextUtils.isEmpty(str) ? 2 : 1);
            ConstraintLayout constraintLayout = abstractC22088Me.f72294c0;
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            layoutParams.height = albumPageController.context.getResources().getInteger(R.integer.custom_wrap_content);
            constraintLayout.setLayoutParams(layoutParams);
        }
    }

    private final AbstractC10432l buildHeaderModelInternal(final Album album) {
        String str;
        InterfaceC11153g interfaceC11153gMo27819j;
        EditorialNotes editorialNotes;
        String standard;
        Artwork artworkM15411i;
        InterfaceC11153g interfaceC11153gMo27819j2;
        EditorialNotes editorialNotes2;
        String standard2;
        String[] imageTraits;
        Boolean boolMo27814d;
        boolean zBooleanValue = false;
        if (this.albumPresenter.f39740b) {
            album.getTitle();
            album.getId();
            Objects.toString(album.getAllArtworkTokens());
            C13446p c13446p = new C13446p();
            c13446p.m14988p("Header");
            Attributes attributes = album.getAttributes();
            String name = attributes != null ? attributes.getName() : null;
            c13446p.m14991t();
            c13446p.f46941H = name;
            Attributes attributes2 = album.getAttributes();
            String artistName = attributes2 != null ? attributes2.getArtistName() : null;
            c13446p.m14991t();
            c13446p.f46942L = artistName;
            String strM15421e = this.albumPresenter.m15421e(album, ArtworkVariantType.DEFAULT, null, true);
            if (strM15421e != null) {
                this.liveImageUrls.postValue(new String[]{strM15421e});
            }
            MutableLiveData<String[]> mutableLiveData = this.liveImageUrls;
            c13446p.m14991t();
            c13446p.f46948x = mutableLiveData;
            c13446p.m14991t();
            c13446p.f46949y = 0;
            int trackCount = getTrackCount(album, album.getTrackEntities());
            String quantityString = this.context.getResources().getQuantityString(R.plurals.song_number, trackCount, Integer.valueOf(trackCount));
            c13446p.m14991t();
            c13446p.f46944Q = quantityString;
            InterfaceC21058A interfaceC21058A = this.callbacks;
            if (interfaceC21058A != null && (boolMo27814d = interfaceC21058A.mo27814d(album)) != null) {
                zBooleanValue = boolMo27814d.booleanValue();
            }
            c13446p.m14991t();
            c13446p.f46943M = zBooleanValue;
            C21109n c21109n = new C21109n(strM15421e, this, album);
            c13446p.m14991t();
            c13446p.f46946k = c21109n;
            C1524f c1524f = new C1524f(6);
            c13446p.m14991t();
            c13446p.f46947l = c1524f;
            add(c13446p);
            return null;
        }
        Attributes attributes3 = album.getAttributes();
        final Integer audioTraits = attributes3 != null ? attributes3.getAudioTraits() : null;
        boolean zM15427o = this.albumPresenter.m15427o(album);
        album.getTitle();
        album.getId();
        if (!zM15427o) {
            AbstractC10432l abstractC10432l = this.cachedHeader;
            if (abstractC10432l instanceof C10577L) {
                add(abstractC10432l);
                return abstractC10432l;
            }
            this.albumPresenter.getClass();
            EditorialVideo editorialVideoM15410g = C10746b.m15410g(album, true);
            String str2 = this.staticUpsellBannerTitle;
            if (str2 != null) {
                C13439o1 c13439o1 = new C13439o1();
                c13439o1.m14988p("upsell-banner");
                c13439o1.m14991t();
                c13439o1.f46931x = str2;
                Boolean boolValueOf = Boolean.valueOf(isDarkArtwork());
                c13439o1.m14991t();
                c13439o1.f46932y = boolValueOf;
                C0478d c0478d = new C0478d(this);
                c13439o1.m14991t();
                c13439o1.f46929k = c0478d;
                add(c13439o1);
            }
            C10682c c10682c = new C10682c(album);
            c10682c.m14988p("Header");
            String title = album.getTitle();
            c10682c.m14991t();
            c10682c.f38646Q = title;
            boolean zM15436g = C10746b.c.m15436g(album);
            c10682c.m14991t();
            c10682c.f38654a0 = zM15436g;
            Attributes attributes4 = album.getAttributes();
            String artistName2 = attributes4 != null ? attributes4.getArtistName() : null;
            c10682c.m14991t();
            c10682c.f38647T = artistName2;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            AppleMusicApplication.C10541a.m15193a().getResources().getBoolean(R.bool.isrtl);
            String strM15418b = this.albumPresenter.m15418b(album);
            str = strM15418b != null ? strM15418b : "";
            c10682c.m14991t();
            c10682c.f38648U = str;
            Boolean boolValueOf2 = Boolean.valueOf(this.albumPresenter.f39740b);
            c10682c.m14991t();
            c10682c.f38650W = boolValueOf2;
            Attributes attributes5 = album.getAttributes();
            if (attributes5 != null && (editorialNotes = attributes5.getEditorialNotes()) != null && (standard = editorialNotes.getStandard()) != null) {
                c10682c.m14991t();
                c10682c.f38649V = standard;
            }
            ArtworkVariantType artworkVariantTypeM15423h = this.albumPresenter.m15423h(album);
            String motionAssetUrl = getMotionAssetUrl(artworkVariantTypeM15423h, this.albumPresenter.m15422f(album), editorialVideoM15410g);
            album.toString();
            Objects.toString(artworkVariantTypeM15423h);
            String strM15421e2 = this.albumPresenter.m15421e(album, ArtworkVariantType.DEFAULT, editorialVideoM15410g, true);
            if (strM15421e2 != null) {
                this.liveImageUrls.postValue(new String[]{strM15421e2});
            }
            MutableLiveData<String[]> mutableLiveData2 = this.liveImageUrls;
            c10682c.m14991t();
            c10682c.f38661y = mutableLiveData2;
            Integer numValueOf = Integer.valueOf(getArtworkBGColor());
            c10682c.m14991t();
            c10682c.f38643H = numValueOf;
            boolean zIsDarkArtwork = isDarkArtwork();
            c10682c.m14991t();
            c10682c.f38655b0 = zIsDarkArtwork;
            Integer numValueOf2 = Integer.valueOf(getColorScheme().f66802j);
            c10682c.m14991t();
            c10682c.f38657d0 = numValueOf2;
            c10682c.m14991t();
            c10682c.f38644L = motionAssetUrl;
            c10682c.m14991t();
            c10682c.f38652Y = audioTraits;
            Integer numValueOf3 = Integer.valueOf(R.drawable.placeholder_music_default_artwork);
            c10682c.m14991t();
            c10682c.f38645M = numValueOf3;
            InterfaceC21058A interfaceC21058A2 = this.callbacks;
            C11148b actionButtonState = (interfaceC21058A2 == null || (interfaceC11153gMo27819j = interfaceC21058A2.mo27819j()) == null) ? null : interfaceC11153gMo27819j.getActionButtonState(album);
            c10682c.m14991t();
            c10682c.f38656c0 = actionButtonState;
            InterfaceC10411b0<C10574K, AbstractC10432l.a> interfaceC10411b0 = new InterfaceC10411b0() { // from class: o7.y
                @Override // com.airbnb.epoxy.InterfaceC10411b0
                public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
                    AlbumPageController.buildHeaderModelInternal$lambda$44$lambda$41(this.f68726a, album, audioTraits, (C10574K) abstractC10469w, (AbstractC10432l.a) obj, i10);
                }
            };
            c10682c.m14991t();
            c10682c.f38658k = interfaceC10411b0;
            C0480f c0480f = new C0480f(this);
            c10682c.m14991t();
            c10682c.f38659l = c0480f;
            C10685f c10685f = new C10685f();
            c10682c.m14991t();
            c10682c.f38660x = c10685f;
            add(c10682c);
            return c10682c;
        }
        this.albumPresenter.getClass();
        EditorialVideo editorialVideoM15410g2 = C10746b.m15410g(album, false);
        ArtworkVariantType artworkVariantTypeM15420d = this.albumPresenter.m15420d(album);
        String strM15422f = this.albumPresenter.m15422f(album);
        String strM15421e3 = this.albumPresenter.m15421e(album, ArtworkVariantType.PORTRAIT, editorialVideoM15410g2, false);
        album.toString();
        if (!C19465u0.m25821c() || editorialVideoM15410g2 == null || (artworkM15411i = editorialVideoM15410g2.getPreviewFrame()) == null) {
            this.albumPresenter.getClass();
            artworkM15411i = C10746b.m15411i(album);
        }
        int iMo27126b = getArtworkColorScheme().mo27126b();
        byte[] bArr = C19958b.f64575a;
        String hexString = Integer.toHexString(iMo27126b);
        C19981l.m26524f(hexString, "toHexString(this)");
        Boolean boolValueOf3 = (artworkM15411i == null || (imageTraits = artworkM15411i.getImageTraits()) == null) ? null : Boolean.valueOf(C10075n.m14354N(imageTraits, Artwork.ImageTrait.HAS_TITLE));
        String motionAssetUrl2 = getMotionAssetUrl(artworkVariantTypeM15420d, strM15422f, editorialVideoM15410g2);
        int iM15424l = this.albumPresenter.m15424l(album, editorialVideoM15410g2, artworkM15411i, strM15421e3, motionAssetUrl2, getArtworkColorScheme().m27128d());
        C10683d c10683d = new C10683d(album);
        c10683d.m14988p("Header");
        ActivityC18198i activityC18198i = this.context;
        MutableLiveData<Integer> liveStatusBarHeight = buildHeaderModelInternal$lambda$21$lambda$9(new C9163d0(C19965G.f64588a.mo26494b(MainActivityViewModel.class), new C10687h(activityC18198i), new C10686g(activityC18198i), new C10688i(activityC18198i))).getLiveStatusBarHeight();
        c10683d.m14991t();
        c10683d.f38673L = liveStatusBarHeight;
        String title2 = album.getTitle();
        c10683d.m14991t();
        c10683d.f38676T = title2;
        boolean zM15436g2 = C10746b.c.m15436g(album);
        c10683d.m14991t();
        c10683d.f38687e0 = zM15436g2;
        Attributes attributes6 = album.getAttributes();
        String artistName3 = attributes6 != null ? attributes6.getArtistName() : null;
        c10683d.m14991t();
        c10683d.f38677U = artistName3;
        String strM15418b2 = this.albumPresenter.m15418b(album);
        str = strM15418b2 != null ? strM15418b2 : "";
        c10683d.m14991t();
        c10683d.f38678V = str;
        Boolean boolValueOf4 = Boolean.valueOf(this.albumPresenter.f39740b);
        c10683d.m14991t();
        c10683d.f38681Y = boolValueOf4;
        Attributes attributes7 = album.getAttributes();
        if (attributes7 != null && (editorialNotes2 = attributes7.getEditorialNotes()) != null && (standard2 = editorialNotes2.getStandard()) != null) {
            c10683d.m14991t();
            c10683d.f38679W = standard2;
        }
        Integer numValueOf4 = Integer.valueOf(getArtworkColorScheme().mo27126b());
        c10683d.m14991t();
        c10683d.f38685c0 = numValueOf4;
        boolean zM27128d = getArtworkColorScheme().m27128d();
        c10683d.m14991t();
        c10683d.f38683a0 = zM27128d;
        Integer numValueOf5 = Integer.valueOf(C15493F.m19335o(hexString));
        c10683d.m14991t();
        c10683d.f38686d0 = numValueOf5;
        MutableLiveData<String[]> mutableLiveData3 = this.liveImageUrls;
        c10683d.m14991t();
        c10683d.f38672H = mutableLiveData3;
        if (strM15421e3 != null) {
            this.liveImageUrls.postValue(new String[]{strM15421e3});
        }
        Integer numValueOf6 = Integer.valueOf(iM15424l);
        c10683d.m14991t();
        c10683d.f38688f0 = numValueOf6;
        boolean zM26521c = C19981l.m26521c(boolValueOf3, Boolean.TRUE);
        c10683d.m14991t();
        c10683d.f38684b0 = zM26521c;
        Integer numValueOf7 = Integer.valueOf(album.getContentType());
        c10683d.m14991t();
        c10683d.f38675Q = numValueOf7;
        c10683d.m14991t();
        c10683d.f38674M = motionAssetUrl2;
        c10683d.m14991t();
        c10683d.f38680X = audioTraits;
        InterfaceC21058A interfaceC21058A3 = this.callbacks;
        C11148b actionButtonState2 = (interfaceC21058A3 == null || (interfaceC11153gMo27819j2 = interfaceC21058A3.mo27819j()) == null) ? null : interfaceC11153gMo27819j2.getActionButtonState(album);
        c10683d.m14991t();
        c10683d.f38689g0 = actionButtonState2;
        C14086e c14086e = new C14086e(this, album, audioTraits);
        c10683d.m14991t();
        c10683d.f38690k = c14086e;
        C0476b c0476b = new C0476b(this, 8);
        c10683d.m14991t();
        c10683d.f38691l = c0476b;
        C10684e c10684e = new C10684e();
        c10683d.m14991t();
        c10683d.f38693y = c10684e;
        C0477c c0477c = new C0477c(this, 9);
        c10683d.m14991t();
        c10683d.f38692x = c0477c;
        add(c10683d);
        return c10683d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$21$lambda$17(final AlbumPageController albumPageController, final Album album, Integer num, C10577L c10577l, AbstractC10432l.a aVar, int i10) {
        Boolean boolMo27814d;
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22077M3 abstractC22077M3 = viewDataBinding instanceof AbstractC22077M3 ? (AbstractC22077M3) viewDataBinding : null;
        if (abstractC22077M3 != null) {
            C10746b c10746b = albumPageController.albumPresenter;
            ArtworkVariantType artworkVariantType = ArtworkVariantType.PORTRAIT;
            MutableLiveData<String[]> mutableLiveData = albumPageController.liveImageUrls;
            c10746b.getClass();
            C10746b.m15415r(album, artworkVariantType, mutableLiveData);
            TextureView motionView = abstractC22077M3.f72205m0;
            C19981l.m26524f(motionView, "motionView");
            albumPageController.startCatalogHeaderMotionIfNeeded(motionView, abstractC22077M3.f72211s0, album.getTitle());
            boolean z10 = albumPageController.albumPresenter.f39740b;
            CustomCheckBox customCheckBox = abstractC22077M3.f72208p0;
            if (z10) {
                InterfaceC21058A interfaceC21058A = albumPageController.callbacks;
                customCheckBox.setChecked((interfaceC21058A == null || (boolMo27814d = interfaceC21058A.mo27814d(album)) == null) ? false : boolMo27814d.booleanValue());
            }
            if (albumPageController.pageData != null) {
                customCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o7.k
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                        AlbumPageController.buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$12(this.f68657a, album, compoundButton, z11);
                    }
                });
            }
            abstractC22077M3.f72194b0.setOnClickListener(new ViewOnClickListenerC21105l(albumPageController, 0, album));
            AbstractC22544n1 playbackButtonsUber = abstractC22077M3.f72206n0;
            C19981l.m26524f(playbackButtonsUber, "playbackButtonsUber");
            albumPageController.setupPlaybackButtonListeners(playbackButtonsUber);
            abstractC22077M3.f72196d0.setOnClickListener(new ViewOnClickListenerC21107m(albumPageController, 0, album));
            InterfaceC21058A interfaceC21058A2 = albumPageController.callbacks;
            abstractC22077M3.mo11685g0(interfaceC21058A2 != null ? interfaceC21058A2.getViewLifecycleOwner() : null);
            albumPageController.setAudioBadgingListeners(abstractC22077M3.f72190X.f71485X);
            FlexboxLayout captionAndAudioBadgesFlexbox = abstractC22077M3.f72192Z;
            C19981l.m26524f(captionAndAudioBadgesFlexbox, "captionAndAudioBadgesFlexbox");
            ViewTreeObserverOnPreDrawListenerC24898t.m31047a(captionAndAudioBadgesFlexbox, new RunnableC10689j(captionAndAudioBadgesFlexbox, abstractC22077M3, albumPageController, num));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$12(AlbumPageController albumPageController, Album album, CompoundButton compoundButton, boolean z10) {
        C19981l.m26525g(compoundButton, "<unused var>");
        if (z10) {
            InterfaceC21058A interfaceC21058A = albumPageController.callbacks;
            if (interfaceC21058A != null) {
                MediaApiResponse mediaApiResponse = albumPageController.pageData;
                C19981l.m26522d(mediaApiResponse);
                interfaceC21058A.mo27816g(mediaApiResponse, album);
                return;
            }
            return;
        }
        InterfaceC21058A interfaceC21058A2 = albumPageController.callbacks;
        if (interfaceC21058A2 != null) {
            MediaApiResponse mediaApiResponse2 = albumPageController.pageData;
            C19981l.m26522d(mediaApiResponse2);
            interfaceC21058A2.mo27822n(mediaApiResponse2, album);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$13(AlbumPageController albumPageController, Album album, View view) {
        C21062E c21062e = albumPageController.albumPageViewController;
        C19981l.m26522d(view);
        c21062e.mo2716A(album, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$14(AlbumPageController albumPageController, Album album, View view) {
        EditorialNotes editorialNotes;
        C21062E c21062e = albumPageController.albumPageViewController;
        Attributes attributes = album.getAttributes();
        String standard = null;
        String name = attributes != null ? attributes.getName() : null;
        Attributes attributes2 = album.getAttributes();
        if (attributes2 != null && (editorialNotes = attributes2.getEditorialNotes()) != null) {
            standard = editorialNotes.getStandard();
        }
        c21062e.m27834N0(name, standard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$21$lambda$19(AlbumPageController albumPageController, C10577L c10577l, AbstractC10432l.a aVar) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22077M3 abstractC22077M3 = viewDataBinding instanceof AbstractC22077M3 ? (AbstractC22077M3) viewDataBinding : null;
        if (abstractC22077M3 != null) {
            abstractC22077M3.f72193a0.setVisibility(0);
            abstractC22077M3.f72191Y.setVisibility(8);
            albumPageController.clearAudioBadgingListeners(abstractC22077M3.f72190X.f71485X);
            abstractC22077M3.f72208p0.setOnCheckedChangeListener(null);
            abstractC22077M3.f72194b0.setOnClickListener(null);
            abstractC22077M3.f72196d0.setOnClickListener(null);
            LinearLayout linearLayout = abstractC22077M3.f72206n0.f74729Y;
            if (linearLayout == null) {
                linearLayout = null;
            }
            albumPageController.clearPlaybackButtonListeners(linearLayout);
            abstractC22077M3.mo11685g0(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$21$lambda$20(AlbumPageController albumPageController, C10577L c10577l, AbstractC10432l.a aVar, int i10) {
        if (i10 == 0) {
            albumPageController.floatingElementsViewModel.setTopGradientVisible(false);
        } else {
            if (i10 != 1) {
                return;
            }
            albumPageController.floatingElementsViewModel.setTopGradientVisible(true);
        }
    }

    private static final MainActivityViewModel buildHeaderModelInternal$lambda$21$lambda$9(InterfaceC8534k<MainActivityViewModel> interfaceC8534k) {
        return interfaceC8534k.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$33$lambda$32$lambda$31(AlbumPageController albumPageController, C13439o1 c13439o1, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22540me abstractC22540me = viewDataBinding instanceof AbstractC22540me ? (AbstractC22540me) viewDataBinding : null;
        if (abstractC22540me != null) {
            abstractC22540me.f74691a0.setOnClickListener(new ViewOnClickListenerC14073V(albumPageController, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildHeaderModelInternal$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29 */
    public static final void m15292x111c94e9(AlbumPageController albumPageController, View view) {
        albumPageController.albumPageViewController.mo15842h(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$44$lambda$41(final AlbumPageController albumPageController, final Album album, Integer num, C10574K c10574k, AbstractC10432l.a aVar, int i10) {
        Boolean boolMo27814d;
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22026J3 abstractC22026J3 = viewDataBinding instanceof AbstractC22026J3 ? (AbstractC22026J3) viewDataBinding : null;
        if (abstractC22026J3 != null) {
            boolean z10 = albumPageController.albumPresenter.f39740b;
            CustomCheckBox customCheckBox = abstractC22026J3.f71945n0;
            if (z10) {
                InterfaceC21058A interfaceC21058A = albumPageController.callbacks;
                customCheckBox.setChecked((interfaceC21058A == null || (boolMo27814d = interfaceC21058A.mo27814d(album)) == null) ? false : boolMo27814d.booleanValue());
            }
            if (albumPageController.pageData != null) {
                customCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o7.w
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                        AlbumPageController.buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$36(this.f68722a, album, compoundButton, z11);
                    }
                });
            }
            abstractC22026J3.f71935d0.setOnClickListener(new View.OnClickListener() { // from class: o7.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AlbumPageController.buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$37(this.f68724a, album, view);
                }
            });
            AbstractC22544n1 playbackButtons = abstractC22026J3.f71943l0;
            C19981l.m26524f(playbackButtons, "playbackButtons");
            albumPageController.setupPlaybackButtonListeners(playbackButtons);
            InterfaceC21058A interfaceC21058A2 = albumPageController.callbacks;
            abstractC22026J3.mo11685g0(interfaceC21058A2 != null ? interfaceC21058A2.getViewLifecycleOwner() : null);
            albumPageController.populateNonUberArtwork(album, ArtworkVariantType.DEFAULT, albumPageController.liveImageUrls);
            abstractC22026J3.f71937f0.setOnClickListener(new ViewOnClickListenerC18438a(albumPageController, album, 1));
            albumPageController.setAudioBadgingListeners(abstractC22026J3.f71931Z.f71485X);
            TextureView videoTexture = abstractC22026J3.f71947p0;
            C19981l.m26524f(videoTexture, "videoTexture");
            albumPageController.startCatalogHeaderMotionIfNeeded(videoTexture, abstractC22026J3.f71950s0, album.getTitle());
            FlexboxLayout captionAndAudioBadgesFlexbox = abstractC22026J3.f71933b0;
            C19981l.m26524f(captionAndAudioBadgesFlexbox, "captionAndAudioBadgesFlexbox");
            ViewTreeObserverOnPreDrawListenerC24898t.m31047a(captionAndAudioBadgesFlexbox, new RunnableC10690k(captionAndAudioBadgesFlexbox, abstractC22026J3, albumPageController, num));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$36(AlbumPageController albumPageController, Album album, CompoundButton compoundButton, boolean z10) {
        C19981l.m26525g(compoundButton, "<unused var>");
        if (z10) {
            InterfaceC21058A interfaceC21058A = albumPageController.callbacks;
            if (interfaceC21058A != null) {
                MediaApiResponse mediaApiResponse = albumPageController.pageData;
                C19981l.m26522d(mediaApiResponse);
                interfaceC21058A.mo27816g(mediaApiResponse, album);
                return;
            }
            return;
        }
        InterfaceC21058A interfaceC21058A2 = albumPageController.callbacks;
        if (interfaceC21058A2 != null) {
            MediaApiResponse mediaApiResponse2 = albumPageController.pageData;
            C19981l.m26522d(mediaApiResponse2);
            interfaceC21058A2.mo27822n(mediaApiResponse2, album);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$37(AlbumPageController albumPageController, Album album, View view) {
        C21062E c21062e = albumPageController.albumPageViewController;
        C19981l.m26522d(view);
        c21062e.mo2716A(album, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$38(AlbumPageController albumPageController, Album album, View view) {
        EditorialNotes editorialNotes;
        C21062E c21062e = albumPageController.albumPageViewController;
        Attributes attributes = album.getAttributes();
        String standard = null;
        String name = attributes != null ? attributes.getName() : null;
        Attributes attributes2 = album.getAttributes();
        if (attributes2 != null && (editorialNotes = attributes2.getEditorialNotes()) != null) {
            standard = editorialNotes.getStandard();
        }
        c21062e.m27834N0(name, standard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$44$lambda$43(AlbumPageController albumPageController, C10574K c10574k, AbstractC10432l.a aVar) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22026J3 abstractC22026J3 = viewDataBinding instanceof AbstractC22026J3 ? (AbstractC22026J3) viewDataBinding : null;
        if (abstractC22026J3 != null) {
            abstractC22026J3.f71934c0.setVisibility(0);
            CustomTextView customTextView = abstractC22026J3.f71932a0;
            if (customTextView != null) {
                customTextView.setVisibility(8);
            }
            albumPageController.clearAudioBadgingListeners(abstractC22026J3.f71931Z.f71485X);
            abstractC22026J3.f71945n0.setOnCheckedChangeListener(null);
            abstractC22026J3.f71935d0.setOnClickListener(null);
            abstractC22026J3.f71937f0.setOnClickListener(null);
            LinearLayout linearLayout = abstractC22026J3.f71943l0.f74729Y;
            if (linearLayout == null) {
                linearLayout = null;
            }
            albumPageController.clearPlaybackButtonListeners(linearLayout);
            abstractC22026J3.mo11685g0(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$8$lambda$5(final AlbumPageController albumPageController, String str, final Album album, C13446p c13446p, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22543n0 abstractC22543n0 = viewDataBinding instanceof AbstractC22543n0 ? (AbstractC22543n0) viewDataBinding : null;
        if (abstractC22543n0 != null) {
            abstractC22543n0.f74718c0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o7.j
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    AlbumPageController.buildHeaderModelInternal$lambda$8$lambda$5$lambda$4$lambda$3(this.f68654a, album, compoundButton, z10);
                }
            });
            InterfaceC21058A interfaceC21058A = albumPageController.callbacks;
            abstractC22543n0.mo11685g0(interfaceC21058A != null ? interfaceC21058A.getViewLifecycleOwner() : null);
            if (str == null) {
                albumPageController.populateNonUberArtwork(album, ArtworkVariantType.DEFAULT, albumPageController.liveImageUrls);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$8$lambda$5$lambda$4$lambda$3(AlbumPageController albumPageController, Album album, CompoundButton compoundButton, boolean z10) {
        C19981l.m26525g(compoundButton, "<unused var>");
        if (z10) {
            InterfaceC21058A interfaceC21058A = albumPageController.callbacks;
            if (interfaceC21058A != null) {
                MediaApiResponse mediaApiResponse = albumPageController.pageData;
                C19981l.m26522d(mediaApiResponse);
                interfaceC21058A.mo27816g(mediaApiResponse, album);
                return;
            }
            return;
        }
        InterfaceC21058A interfaceC21058A2 = albumPageController.callbacks;
        if (interfaceC21058A2 != null) {
            MediaApiResponse mediaApiResponse2 = albumPageController.pageData;
            C19981l.m26522d(mediaApiResponse2);
            interfaceC21058A2.mo27822n(mediaApiResponse2, album);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeaderModelInternal$lambda$8$lambda$7(C13446p c13446p, AbstractC10432l.a aVar) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22543n0 abstractC22543n0 = viewDataBinding instanceof AbstractC22543n0 ? (AbstractC22543n0) viewDataBinding : null;
        if (abstractC22543n0 != null) {
            abstractC22543n0.f74718c0.setOnCheckedChangeListener(null);
            abstractC22543n0.mo11685g0(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:309:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:312:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:316:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:318:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:320:0x0600  */
    /* JADX WARN: Code duplicated, block: B:340:0x0637  */
    /* JADX WARN: Code duplicated, block: B:342:0x063a  */
    /* JADX WARN: Code duplicated, block: B:359:0x066d  */
    /* JADX WARN: Code duplicated, block: B:363:0x067d  */
    /* JADX WARN: Code duplicated, block: B:365:0x0687  */
    /* JADX WARN: Code duplicated, block: B:367:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:368:0x06a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:371:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:372:0x06af  */
    /* JADX WARN: Code duplicated, block: B:374:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:375:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:378:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:379:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:382:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:386:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:391:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:394:0x0725  */
    /* JADX WARN: Code duplicated, block: B:398:0x0733 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:408:0x06f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:410:0x072d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:412:0x072a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r2v7, types: [bi.x] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.ArrayList] */
    private final void buildModelsInternal(final Album album) {
        MediaEntity[] mediaEntityArr;
        String str;
        int i10;
        int i11;
        Map<String, Relationship> views;
        boolean z10;
        Meta meta;
        ?? arrayList;
        int i12;
        int i13;
        ActivityC18198i activityC18198i;
        boolean z11;
        int artworkBGColor;
        Integer numValueOf;
        boolean z12;
        Boolean bool;
        float dimension;
        Boolean bool2;
        int iM19332l;
        Views views2;
        String[] order;
        Pair pair;
        Relationship relationship;
        boolean z13;
        MediaEntity mediaEntity;
        int i14;
        int i15;
        MediaEntity[] entities;
        String name;
        MediaEntity[] entities2;
        MediaEntity[] entities3;
        Date releaseDate;
        Integer trackCount;
        Float downloadProgress;
        Map<String, Set<Integer>> map;
        InterfaceC21058A interfaceC21058A;
        Boolean boolIsItemInSession;
        InterfaceC11153g interfaceC11153gMo27819j;
        Long durationInMillis;
        Float previewProgress;
        Boolean boolIsPreviewPlaying;
        Boolean boolIsPlaying;
        String composerName;
        Attributes attributes;
        String composerName2;
        Attributes attributes2;
        Attributes attributes3;
        Attributes attributes4;
        Attributes attributes5;
        Relationship relationship2;
        final AlbumPageController albumPageController = this;
        int i16 = 1;
        Bundle bundle = albumPageController.arguments;
        if (bundle != null) {
            bundle.putString(MediaEntity.KEY_COLLECTION_ID, album.getId());
            Unit unit = Unit.f64582a;
        }
        Attributes attributes6 = album.getAttributes();
        boolean zM26521c = attributes6 != null ? C19981l.m26521c(attributes6.getIsMasteredForItunes(), Boolean.TRUE) : false;
        MediaEntity[] trackEntities = album.getTrackEntities();
        Map<String, Relationship> relationships = album.getRelationships();
        final Map<String, Set<Integer>> idsToIndex = (relationships == null || (relationship2 = relationships.get("tracks")) == null) ? null : relationship2.getIdsToIndex();
        if (trackEntities != null) {
            int length = trackEntities.length;
            final int i17 = 0;
            int i18 = 0;
            while (i18 < length) {
                final MediaEntity mediaEntity2 = trackEntities[i18];
                int i19 = i17 + 1;
                if (mediaEntity2.getAttributes() == null) {
                    mediaEntity2.getId();
                    map = idsToIndex;
                } else {
                    if (mediaEntity2.getContentType() == 35) {
                        C10571J c10571j = new C10571J();
                        c10571j.m14988p("albumWorkItem:" + mediaEntity2.getId() + "-" + albumPageController.getInstanceCount(mediaEntity2) + ":listItem");
                        String title = mediaEntity2.getTitle();
                        if (title != null) {
                            c10571j.m14991t();
                            c10571j.f38637x = title;
                        }
                        MediaEntity mediaEntity3 = (MediaEntity) C10075n.m14363W(i19, trackEntities);
                        String artistName = (mediaEntity3 == null || (attributes5 = mediaEntity3.getAttributes()) == null) ? null : attributes5.getArtistName();
                        MediaEntity mediaEntity4 = (MediaEntity) C10075n.m14363W(i19, trackEntities);
                        String composerName3 = (mediaEntity4 == null || (attributes4 = mediaEntity4.getAttributes()) == null) ? null : attributes4.getComposerName();
                        Attributes attributes7 = mediaEntity2.getAttributes();
                        if ((attributes7 != null ? attributes7.getArtistName() : null) == null && (attributes3 = mediaEntity2.getAttributes()) != null) {
                            attributes3.setArtistName(artistName);
                            Unit unit2 = Unit.f64582a;
                        }
                        Attributes attributes8 = album.getAttributes();
                        if (C19981l.m26521c(attributes8 != null ? attributes8.getArtistName() : null, artistName)) {
                            Attributes attributes9 = mediaEntity2.getAttributes();
                            if (attributes9 == null || (composerName = attributes9.getComposerName()) == null) {
                                composerName = composerName3;
                            }
                            if (composerName != null && (attributes = mediaEntity2.getAttributes()) != null) {
                                ActivityC18198i activityC18198i2 = albumPageController.context;
                                Attributes attributes10 = mediaEntity2.getAttributes();
                                if (attributes10 != null && (composerName2 = attributes10.getComposerName()) != null) {
                                    composerName3 = composerName2;
                                }
                                attributes.setSubtitle(activityC18198i2.getString(R.string.by, composerName3));
                                Unit unit3 = Unit.f64582a;
                            }
                        } else {
                            Attributes attributes11 = mediaEntity2.getAttributes();
                            if ((attributes11 != null ? attributes11.getComposerName() : null) != null) {
                                Attributes attributes12 = mediaEntity2.getAttributes();
                                if (attributes12 != null) {
                                    ActivityC18198i activityC18198i3 = albumPageController.context;
                                    Attributes attributes13 = mediaEntity2.getAttributes();
                                    attributes12.setSubtitle(activityC18198i3.getString(R.string.classical_subtitle__by_composer_artist, attributes13 != null ? attributes13.getComposerName() : null, artistName));
                                    Unit unit4 = Unit.f64582a;
                                }
                            } else if (artistName != null && (attributes2 = mediaEntity2.getAttributes()) != null) {
                                attributes2.setSubtitle(albumPageController.context.getString(R.string.by, artistName));
                                Unit unit5 = Unit.f64582a;
                            }
                        }
                        Attributes attributes14 = mediaEntity2.getAttributes();
                        if ((attributes14 != null ? attributes14.getSubtitle() : null) != null) {
                            Attributes attributes15 = mediaEntity2.getAttributes();
                            String subtitle = attributes15 != null ? attributes15.getSubtitle() : null;
                            c10571j.m14991t();
                            c10571j.f38638y = subtitle;
                        }
                        Boolean boolValueOf = Boolean.valueOf(albumPageController.isDarkArtwork());
                        c10571j.m14991t();
                        c10571j.f38634H = boolValueOf;
                        AlbumPageController albumPageController2 = albumPageController;
                        int i20 = i17;
                        Map<String, Set<Integer>> map2 = idsToIndex;
                        C21117r c21117r = new C21117r(i20, albumPageController2, album, map2, trackEntities);
                        albumPageController = albumPageController2;
                        c10571j.m14991t();
                        c10571j.f38635k = c21117r;
                        C0080f c0080f = new C0080f(3);
                        c10571j.m14991t();
                        c10571j.f38636l = c0080f;
                        albumPageController.add(c10571j);
                        map = map2;
                    } else {
                        trackEntities = trackEntities;
                        mediaEntity2.getTitle();
                        mediaEntity2.getId();
                        mediaEntity2.isFavorite();
                        C21859c c21859c = new C21859c(mediaEntity2);
                        c21859c.m14988p(albumPageController.constructTrackItemId(mediaEntity2));
                        String id2 = mediaEntity2.getId();
                        if (id2 != null) {
                            albumPageController.idsToIndex.put(id2, Integer.valueOf(i17));
                            Unit unit6 = Unit.f64582a;
                        }
                        String itemTitle = albumPageController.getItemTitle(mediaEntity2);
                        if (itemTitle != null) {
                            c21859c.m14991t();
                            c21859c.f71143l = itemTitle;
                        }
                        Attributes attributes16 = mediaEntity2.getAttributes();
                        if ((attributes16 != null ? attributes16.getTrackNumber() : null) != null) {
                            Attributes attributes17 = mediaEntity2.getAttributes();
                            String strValueOf = String.valueOf(attributes17 != null ? attributes17.getTrackNumber() : null);
                            c21859c.m14991t();
                            c21859c.f71121L = strValueOf;
                        }
                        Attributes attributes18 = mediaEntity2.getAttributes();
                        if (attributes18 != null && (boolIsPlaying = attributes18.getIsPlaying()) != null) {
                            boolean zBooleanValue = boolIsPlaying.booleanValue();
                            c21859c.m14991t();
                            c21859c.f71120H = zBooleanValue;
                        }
                        Attributes attributes19 = mediaEntity2.getAttributes();
                        String contentRating = attributes19 != null ? attributes19.getContentRating() : null;
                        boolean z14 = contentRating == null || contentRating.length() == 0;
                        c21859c.m14991t();
                        c21859c.f71124T = !z14;
                        boolean zIsAvailable = mediaEntity2.isAvailable();
                        c21859c.m14991t();
                        c21859c.f71127W = zIsAvailable;
                        boolean z15 = albumPageController.albumPresenter.f39740b;
                        c21859c.m14991t();
                        c21859c.f71125U = z15;
                        Attributes attributes20 = mediaEntity2.getAttributes();
                        if (attributes20 != null && (boolIsPreviewPlaying = attributes20.getIsPreviewPlaying()) != null) {
                            boolean zBooleanValue2 = boolIsPreviewPlaying.booleanValue();
                            c21859c.m14991t();
                            c21859c.f71132b0 = zBooleanValue2;
                        }
                        Attributes attributes21 = mediaEntity2.getAttributes();
                        if (attributes21 != null && (previewProgress = attributes21.getPreviewProgress()) != null) {
                            float fFloatValue = previewProgress.floatValue();
                            c21859c.m14991t();
                            c21859c.f71133c0 = fFloatValue;
                        }
                        Attributes attributes22 = mediaEntity2.getAttributes();
                        if (attributes22 != null && (durationInMillis = attributes22.getDurationInMillis()) != null) {
                            String strM15433d = C10746b.c.m15433d(durationInMillis.longValue());
                            c21859c.m14991t();
                            c21859c.f71122M = strM15433d;
                        }
                        InterfaceC21058A interfaceC21058A2 = albumPageController.callbacks;
                        String highlightedTrackId = (interfaceC21058A2 == null || (interfaceC11153gMo27819j = interfaceC21058A2.mo27819j()) == null) ? null : interfaceC11153gMo27819j.getHighlightedTrackId();
                        c21859c.m14991t();
                        c21859c.f71123Q = highlightedTrackId;
                        if (albumPageController.albumPresenter.f39740b && (interfaceC21058A = albumPageController.callbacks) != null && (boolIsItemInSession = interfaceC21058A.isItemInSession(mediaEntity2)) != null) {
                            boolean zBooleanValue3 = boolIsItemInSession.booleanValue();
                            c21859c.m14991t();
                            c21859c.f71126V = zBooleanValue3;
                        }
                        String trackSubTitle = albumPageController.getTrackSubTitle(mediaEntity2);
                        if (trackSubTitle != null) {
                            c21859c.m14991t();
                            c21859c.f71144x = trackSubTitle;
                        }
                        Attributes attributes23 = mediaEntity2.getAttributes();
                        String artistName2 = attributes23 != null ? attributes23.getArtistName() : null;
                        Attributes attributes24 = album.getAttributes();
                        if (!C1732w.m2980y(artistName2, attributes24 != null ? attributes24.getArtistName() : null, false)) {
                            Song song = mediaEntity2 instanceof Song ? (Song) mediaEntity2 : null;
                            if (!((song != null ? song.getParentEntity() : null) instanceof Work)) {
                                c21859c.m14991t();
                                c21859c.f71128X = true;
                            }
                        }
                        if (C19981l.m26521c(mediaEntity2.getType(), Type.MUSIC_VIDEOS.getType())) {
                            c21859c.m14991t();
                            c21859c.f71129Y = true;
                        }
                        if (mediaEntity2.isAvailable()) {
                            if (mediaEntity2.getLibraryAttributes() != null && ((mediaEntity2 instanceof Song) || (mediaEntity2 instanceof MusicVideo))) {
                                C12357a.f44236a.getClass();
                                int iM16313i = C12357a.m16313i(mediaEntity2);
                                c21859c.m14991t();
                                c21859c.f71130Z = iM16313i;
                            }
                            Unit unit7 = Unit.f64582a;
                        } else {
                            c21859c.m14991t();
                            c21859c.f71130Z = 100;
                        }
                        LibraryAttributes libraryAttributes = mediaEntity2.getLibraryAttributes();
                        if (libraryAttributes == null || !libraryAttributes.getIsDownloaded()) {
                            Attributes attributes25 = mediaEntity2.getAttributes();
                            if (attributes25 != null && (downloadProgress = attributes25.getDownloadProgress()) != null) {
                                float fFloatValue2 = downloadProgress.floatValue();
                                c21859c.m14991t();
                                c21859c.f71131a0 = fFloatValue2;
                            }
                        } else {
                            Attributes attributes26 = mediaEntity2.getAttributes();
                            if (attributes26 != null) {
                                attributes26.setDownloadProgress(Float.valueOf(0.0f));
                                Unit unit8 = Unit.f64582a;
                            }
                        }
                        InterfaceC21058A interfaceC21058A3 = albumPageController.callbacks;
                        Object objMo27819j = interfaceC21058A3 != null ? interfaceC21058A3.mo27819j() : null;
                        BaseViewModel baseViewModel = objMo27819j instanceof BaseViewModel ? (BaseViewModel) objMo27819j : null;
                        boolean z16 = (baseViewModel == null || baseViewModel.getHasNetworkConnection()) ? false : true;
                        c21859c.m14991t();
                        c21859c.f71134d0 = z16;
                        boolean zIsPopular = mediaEntity2.isPopular();
                        c21859c.m14991t();
                        c21859c.f71145y = zIsPopular;
                        boolean zM15436g = C10746b.c.m15436g(mediaEntity2);
                        c21859c.m14991t();
                        c21859c.f71135e0 = zM15436g;
                        C20587f colorScheme = albumPageController.getColorScheme();
                        c21859c.m14991t();
                        c21859c.f71136f0 = colorScheme;
                        InterfaceC10419e0 interfaceC10419e0 = new InterfaceC10419e0() { // from class: o7.s
                            @Override // com.airbnb.epoxy.InterfaceC10419e0
                            /* JADX INFO: renamed from: i */
                            public final void mo222i(AbstractC10469w abstractC10469w, Object obj, View view, int i21) {
                                AlbumPageController albumPageController3 = this.f68701a;
                                MediaEntity mediaEntity5 = mediaEntity2;
                                Album album2 = album;
                                AlbumPageController.buildModelsInternal$lambda$87$lambda$86$lambda$79(albumPageController3, mediaEntity5, idsToIndex, i17, album2, (C21859c) abstractC10469w, (C21857a) obj, view, i21);
                            }
                        };
                        final int i21 = i17;
                        map = idsToIndex;
                        c21859c.m14991t();
                        c21859c.f71137g0 = new ViewOnClickListenerC10448q0(interfaceC10419e0);
                        InterfaceC10421f0 interfaceC10421f0 = new InterfaceC10421f0() { // from class: o7.t
                            @Override // com.airbnb.epoxy.InterfaceC10421f0
                            /* JADX INFO: renamed from: a */
                            public final boolean mo4253a(AbstractC10469w abstractC10469w, Object obj, View view, int i22) {
                                return AlbumPageController.buildModelsInternal$lambda$87$lambda$86$lambda$80(this.f68708a, album, mediaEntity2, i21, (C21859c) abstractC10469w, (C21857a) obj, view, i22);
                            }
                        };
                        c21859c.m14991t();
                        c21859c.f71138h0 = new ViewOnClickListenerC10448q0(interfaceC10421f0);
                        C11656a0 c11656a0 = new C11656a0(i16, album, albumPageController, mediaEntity2);
                        c21859c.m14991t();
                        c21859c.f71146l0 = c11656a0;
                        C1505A c1505a = new C1505A(8);
                        c21859c.m14991t();
                        c21859c.f71147m0 = c1505a;
                        albumPageController.add(c21859c);
                    }
                    i18++;
                    idsToIndex = map;
                    trackEntities = trackEntities;
                    i17 = i19;
                }
                i18++;
                idsToIndex = map;
                trackEntities = trackEntities;
                i17 = i19;
            }
            mediaEntityArr = trackEntities;
            Unit unit9 = Unit.f64582a;
        } else {
            mediaEntityArr = trackEntities;
        }
        Attributes attributes27 = album.getAttributes();
        int iIntValue = (attributes27 == null || (trackCount = attributes27.getTrackCount()) == null) ? 0 : trackCount.intValue();
        LibraryAttributes libraryAttributes2 = album.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes2 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes2 : null;
        Integer numValueOf2 = albumLibraryAttributes != null ? Integer.valueOf(albumLibraryAttributes.getLibraryItemCount()) : null;
        LibraryAttributes libraryAttributes3 = album.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes2 = libraryAttributes3 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes3 : null;
        int downloadedItemCount = albumLibraryAttributes2 != null ? albumLibraryAttributes2.getDownloadedItemCount() : 0;
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : iIntValue;
        C14176q c14176q = new C14176q();
        c14176q.m14988p("footer");
        c14176q.m14991t();
        c14176q.f49267k = zM26521c;
        Boolean boolValueOf2 = Boolean.valueOf(albumPageController.isDarkArtwork());
        c14176q.m14991t();
        c14176q.f49268l = boolValueOf2;
        Integer numValueOf3 = Integer.valueOf(albumPageController.getArtworkBGColor());
        c14176q.m14991t();
        c14176q.f49269x = numValueOf3;
        String strM15419c = albumPageController.albumPresenter.m15419c(albumPageController.getTrackCount(album, mediaEntityArr), getDurationInMillis(album));
        c14176q.m14991t();
        c14176q.f49270y = strM15419c;
        Attributes attributes28 = album.getAttributes();
        if (attributes28 == null || (releaseDate = attributes28.getReleaseDate()) == null) {
            str = null;
        } else {
            C10746b c10746b = albumPageController.albumPresenter;
            c10746b.getClass();
            str = c10746b.f39743e.format((Object) releaseDate);
            C19981l.m26524f(str, "format(...)");
        }
        c14176q.m14991t();
        c14176q.f49263H = str;
        Attributes attributes29 = album.getAttributes();
        String copyright = attributes29 != null ? attributes29.getCopyright() : null;
        c14176q.m14991t();
        c14176q.f49264L = copyright;
        if (albumPageController.albumPresenter.f39740b || !((i15 = albumPageController.launchMode) == 0 || i15 == 1)) {
            i10 = 1;
        } else {
            Map<String, Relationship> relationships2 = album.getRelationships();
            Relationship relationship3 = relationships2 != null ? relationships2.get(Relationship.RECORD_LABEL_RELATIONSHIP_KEY) : null;
            if (((relationship3 == null || (entities3 = relationship3.getEntities()) == null) ? 0 : entities3.length) > 0) {
                ArrayList arrayList2 = new ArrayList();
                Integer numValueOf4 = (relationship3 == null || (entities2 = relationship3.getEntities()) == null) ? null : Integer.valueOf(entities2.length);
                c14176q.m14991t();
                c14176q.f49265M = numValueOf4;
                if (relationship3 == null || (entities = relationship3.getEntities()) == null) {
                    i10 = 1;
                } else {
                    int length2 = entities.length;
                    int i22 = 0;
                    while (i22 < length2) {
                        final MediaEntity mediaEntity5 = entities[i22];
                        int i23 = i16;
                        AbstractC22645t0 abstractC22645t0 = (AbstractC22645t0) C8878g.m11715d(LayoutInflater.from(albumPageController.context), R.layout.album_recordlabel_view, null, false, C8878g.f31039b);
                        Attributes attributes30 = mediaEntity5.getAttributes();
                        if (attributes30 == null || (name = attributes30.getName()) == null) {
                            name = "";
                        }
                        abstractC22645t0.mo29045q0(new SpannableStringBuilder(name));
                        abstractC22645t0.mo29044p0(Boolean.valueOf(albumPageController.isDarkArtwork()));
                        abstractC22645t0.mo29043o0(Integer.valueOf(albumPageController.getArtworkBGColor()));
                        View view = abstractC22645t0.f31017d;
                        C19981l.m26524f(view, "getRoot(...)");
                        view.setOnClickListener(new View.OnClickListener() { // from class: o7.u
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                AlbumPageController.buildModelsInternal$lambda$91$lambda$90$lambda$89(this.f68715a, mediaEntity5, view2);
                            }
                        });
                        arrayList2.add(view);
                        i22++;
                        i16 = i23;
                    }
                    i10 = i16;
                    Unit unit10 = Unit.f64582a;
                }
                c14176q.m14991t();
                c14176q.f49266Q = arrayList2;
            } else {
                i10 = 1;
                c14176q.m14991t();
                c14176q.f49265M = 0;
            }
        }
        albumPageController.add(c14176q);
        Objects.toString(albumPageController.callbacks);
        if (iIntValue > downloadedItemCount) {
            InterfaceC21058A interfaceC21058A4 = albumPageController.callbacks;
            if (interfaceC21058A4 != null) {
                i11 = i10;
                i14 = interfaceC21058A4.isShowOfflineContentOnly() == i11 ? i11 : 0;
                if (i14 == 0) {
                    C12445i1 c12445i1 = new C12445i1();
                    c12445i1.m14988p("showCompleteAlbum");
                    new BaseCollectionItemView();
                    Boolean boolValueOf3 = Boolean.valueOf(albumPageController.isDarkArtwork());
                    c12445i1.m14991t();
                    c12445i1.f44501x = boolValueOf3;
                    C10691l c10691l = albumPageController.new C10691l();
                    c12445i1.m14991t();
                    c12445i1.f44499k = c10691l;
                    C0087m c0087m = new C0087m();
                    c12445i1.m14991t();
                    c12445i1.f44500l = c0087m;
                    albumPageController.add(c12445i1);
                }
                Unit unit11 = Unit.f64582a;
                views = album.getViews();
                if (views != null || views.isEmpty()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                }
                meta = album.getMeta();
                if (meta != null || (views2 = meta.getViews()) == null || (order = views2.getOrder()) == null) {
                    arrayList = C10085x.f36819a;
                } else {
                    arrayList = new ArrayList();
                    for (String str2 : order) {
                        Map<String, Relationship> views3 = album.getViews();
                        if (views3 == null || (relationship = views3.get(str2)) == null) {
                            pair = null;
                        } else {
                            MediaEntity[] entities4 = relationship.getEntities();
                            if (entities4 == null) {
                                z13 = true;
                            } else if (entities4.length == 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                pair = null;
                            } else {
                                if (albumPageController.albumPresenter.f39740b) {
                                    MediaEntity[] entities5 = relationship.getEntities();
                                    if ((entities5 == null || (mediaEntity = (MediaEntity) C10075n.m14359S(entities5)) == null || mediaEntity.getContentType() != 6) ? false : true) {
                                        pair = null;
                                    }
                                }
                                pair = new Pair(str2, relationship);
                            }
                        }
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                    }
                }
                i12 = 0;
                for (Object obj : (Iterable) arrayList) {
                    i13 = i12 + 1;
                    if (i12 < 0) {
                        C10076o.m14396z();
                        throw null;
                    }
                    Pair pair2 = (Pair) obj;
                    String str3 = (String) pair2.component1();
                    Relationship relationship4 = (Relationship) pair2.component2();
                    activityC18198i = albumPageController.context;
                    z11 = albumPageController.albumPresenter.f39740b;
                    artworkBGColor = albumPageController.getArtworkBGColor();
                    numValueOf = Integer.valueOf(artworkBGColor);
                    if (z11 && i12 == 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z11) {
                        bool = null;
                    } else {
                        bool = Boolean.FALSE;
                    }
                    if (z12) {
                        dimension = activityC18198i.getResources().getDimension(R.dimen.default_padding);
                    } else {
                        dimension = activityC18198i.getResources().getDimension(R.dimen.smaller_margin_0);
                    }
                    bool2 = Boolean.FALSE;
                    if (C19981l.m26521c(bool, bool2)) {
                        iM19332l = C15493F.m19332l(0.04f, artworkBGColor, -16777216);
                    } else {
                        iM19332l = 0;
                    }
                    if (!C19981l.m26521c(bool, Boolean.TRUE) && !C19981l.m26521c(bool, bool2)) {
                        if (bool != null) {
                            throw new C8537n();
                        }
                        numValueOf = null;
                    }
                    C20591j c20591j = new C20591j(dimension, z12, iM19332l, numValueOf);
                    if (z12) {
                        C10570I1 c10570i1 = new C10570I1();
                        c10570i1.m14988p("relatedContentSpacer");
                        float dimension2 = albumPageController.context.getResources().getDimension(R.dimen.margin_26);
                        c10570i1.m14991t();
                        c10570i1.f38633k = dimension2;
                        albumPageController.add(c10570i1);
                    }
                    albumPageController.addExtraSection(str3, relationship4, c20591j);
                    if (i12 == C10076o.m14389s(arrayList)) {
                        albumPageController.floatingElementsViewModel.setContainerBottomGradientOverlayColor(iM19332l);
                    }
                    i12 = i13;
                }
            }
            i11 = i10;
            if (i14 == 0) {
                C12445i1 c12445i2 = new C12445i1();
                c12445i2.m14988p("showCompleteAlbum");
                new BaseCollectionItemView();
                Boolean boolValueOf4 = Boolean.valueOf(albumPageController.isDarkArtwork());
                c12445i2.m14991t();
                c12445i2.f44501x = boolValueOf4;
                C10691l c10691l2 = albumPageController.new C10691l();
                c12445i2.m14991t();
                c12445i2.f44499k = c10691l2;
                C0087m c0087m2 = new C0087m();
                c12445i2.m14991t();
                c12445i2.f44500l = c0087m2;
                albumPageController.add(c12445i2);
            }
            Unit unit12 = Unit.f64582a;
            views = album.getViews();
            if (views != null) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (z10) {
                meta = album.getMeta();
                if (meta != null) {
                    arrayList = C10085x.f36819a;
                } else {
                    arrayList = C10085x.f36819a;
                }
                i12 = 0;
                while (r0.hasNext()) {
                    i13 = i12 + 1;
                    if (i12 < 0) {
                        C10076o.m14396z();
                        throw null;
                    }
                    Pair pair3 = (Pair) obj;
                    String str4 = (String) pair3.component1();
                    Relationship relationship5 = (Relationship) pair3.component2();
                    activityC18198i = albumPageController.context;
                    z11 = albumPageController.albumPresenter.f39740b;
                    artworkBGColor = albumPageController.getArtworkBGColor();
                    numValueOf = Integer.valueOf(artworkBGColor);
                    if (z11) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (z11) {
                        bool = null;
                    } else {
                        bool = Boolean.FALSE;
                    }
                    if (z12) {
                        dimension = activityC18198i.getResources().getDimension(R.dimen.default_padding);
                    } else {
                        dimension = activityC18198i.getResources().getDimension(R.dimen.smaller_margin_0);
                    }
                    bool2 = Boolean.FALSE;
                    if (C19981l.m26521c(bool, bool2)) {
                        iM19332l = C15493F.m19332l(0.04f, artworkBGColor, -16777216);
                    } else {
                        iM19332l = 0;
                    }
                    if (!C19981l.m26521c(bool, Boolean.TRUE)) {
                        if (bool != null) {
                            throw new C8537n();
                        }
                        numValueOf = null;
                    }
                    C20591j c20591j2 = new C20591j(dimension, z12, iM19332l, numValueOf);
                    if (z12) {
                        C10570I1 c10570i2 = new C10570I1();
                        c10570i2.m14988p("relatedContentSpacer");
                        float dimension3 = albumPageController.context.getResources().getDimension(R.dimen.margin_26);
                        c10570i2.m14991t();
                        c10570i2.f38633k = dimension3;
                        albumPageController.add(c10570i2);
                    }
                    albumPageController.addExtraSection(str4, relationship5, c20591j2);
                    if (i12 == C10076o.m14389s(arrayList)) {
                        albumPageController.floatingElementsViewModel.setContainerBottomGradientOverlayColor(iM19332l);
                    }
                    i12 = i13;
                }
            }
        }
        i11 = i10;
        if (iIntValue > iIntValue2 && albumPageController.launchMode == i11 && !albumPageController.albumPresenter.f39740b) {
            C12445i1 c12445i3 = new C12445i1();
            c12445i3.m14988p("showCompleteAlbum");
            new BaseCollectionItemView();
            Boolean boolValueOf5 = Boolean.valueOf(albumPageController.isDarkArtwork());
            c12445i3.m14991t();
            c12445i3.f44501x = boolValueOf5;
            C10691l c10691l3 = albumPageController.new C10691l();
            c12445i3.m14991t();
            c12445i3.f44499k = c10691l3;
            C0087m c0087m3 = new C0087m();
            c12445i3.m14991t();
            c12445i3.f44500l = c0087m3;
            albumPageController.add(c12445i3);
        }
        Unit unit13 = Unit.f64582a;
        views = album.getViews();
        if (views != null) {
            z10 = true;
        } else {
            z10 = true;
        }
        if (z10) {
            meta = album.getMeta();
            if (meta != null) {
                arrayList = C10085x.f36819a;
            } else {
                arrayList = C10085x.f36819a;
            }
            i12 = 0;
            while (r0.hasNext()) {
                i13 = i12 + 1;
                if (i12 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                Pair pair4 = (Pair) obj;
                String str5 = (String) pair4.component1();
                Relationship relationship6 = (Relationship) pair4.component2();
                activityC18198i = albumPageController.context;
                z11 = albumPageController.albumPresenter.f39740b;
                artworkBGColor = albumPageController.getArtworkBGColor();
                numValueOf = Integer.valueOf(artworkBGColor);
                if (z11) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (z11) {
                    bool = null;
                } else {
                    bool = Boolean.FALSE;
                }
                if (z12) {
                    dimension = activityC18198i.getResources().getDimension(R.dimen.default_padding);
                } else {
                    dimension = activityC18198i.getResources().getDimension(R.dimen.smaller_margin_0);
                }
                bool2 = Boolean.FALSE;
                if (C19981l.m26521c(bool, bool2)) {
                    iM19332l = C15493F.m19332l(0.04f, artworkBGColor, -16777216);
                } else {
                    iM19332l = 0;
                }
                if (!C19981l.m26521c(bool, Boolean.TRUE)) {
                    if (bool != null) {
                        throw new C8537n();
                    }
                    numValueOf = null;
                }
                C20591j c20591j3 = new C20591j(dimension, z12, iM19332l, numValueOf);
                if (z12) {
                    C10570I1 c10570i3 = new C10570I1();
                    c10570i3.m14988p("relatedContentSpacer");
                    float dimension4 = albumPageController.context.getResources().getDimension(R.dimen.margin_26);
                    c10570i3.m14991t();
                    c10570i3.f38633k = dimension4;
                    albumPageController.add(c10570i3);
                }
                albumPageController.addExtraSection(str5, relationship6, c20591j3);
                if (i12 == C10076o.m14389s(arrayList)) {
                    albumPageController.floatingElementsViewModel.setContainerBottomGradientOverlayColor(iM19332l);
                }
                i12 = i13;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsInternal$lambda$87$lambda$69$lambda$66(final AlbumPageController albumPageController, final MediaEntity[] mediaEntityArr, final int i10, final Map map, final Album album, C10571J c10571j, AbstractC10432l.a aVar, int i11) {
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22075M1 abstractC22075M1 = viewDataBinding instanceof AbstractC22075M1 ? (AbstractC22075M1) viewDataBinding : null;
        if (abstractC22075M1 != null) {
            InterfaceC21058A interfaceC21058A = albumPageController.callbacks;
            abstractC22075M1.mo11685g0(interfaceC21058A != null ? interfaceC21058A.getViewLifecycleOwner() : null);
            abstractC22075M1.f31017d.setOnClickListener(new View.OnClickListener() { // from class: o7.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AlbumPageController.m15293xa0b6e51(mediaEntityArr, i10, albumPageController, map, album, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildModelsInternal$lambda$87$lambda$69$lambda$66$lambda$65$lambda$64 */
    public static final void m15293xa0b6e51(MediaEntity[] mediaEntityArr, int i10, AlbumPageController albumPageController, Map map, Album album, View view) {
        MediaEntity mediaEntity = (MediaEntity) C10075n.m14363W(i10 + 1, mediaEntityArr);
        if (mediaEntity == null || mediaEntity.getAttributes() == null) {
            return;
        }
        int mediaEntityIndex = albumPageController.getMediaEntityIndex(mediaEntity, map, i10);
        Attributes attributes = mediaEntity.getAttributes();
        if (attributes != null) {
            attributes.getName();
        }
        C21062E c21062e = albumPageController.albumPageViewController;
        C19981l.m26522d(view);
        c21062e.m27832L0(album, mediaEntity, view, mediaEntityIndex, albumPageController.arguments);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsInternal$lambda$87$lambda$69$lambda$68(C10571J c10571j, AbstractC10432l.a aVar) {
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22075M1 abstractC22075M1 = viewDataBinding instanceof AbstractC22075M1 ? (AbstractC22075M1) viewDataBinding : null;
        if (abstractC22075M1 != null) {
            abstractC22075M1.mo11685g0(null);
            abstractC22075M1.f31017d.setOnClickListener(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsInternal$lambda$87$lambda$86$lambda$79(AlbumPageController albumPageController, MediaEntity mediaEntity, Map map, int i10, Album album, C21859c c21859c, C21857a c21857a, View view, int i11) {
        MediaEntity mediaEntity2;
        Attributes attributes;
        Attributes attributes2;
        if (!albumPageController.albumPresenter.f39740b) {
            int mediaEntityIndex = albumPageController.getMediaEntityIndex(mediaEntity, map, i10);
            mediaEntity.getId();
            Attributes attributes3 = mediaEntity.getAttributes();
            if (attributes3 != null) {
                attributes3.getName();
            }
            C21062E c21062e = albumPageController.albumPageViewController;
            C19981l.m26522d(view);
            c21062e.m27832L0(album, mediaEntity, view, mediaEntityIndex, albumPageController.arguments);
            return;
        }
        if (!C19981l.m26521c(albumPageController.currentlyPreviewingSuggestedItem, mediaEntity)) {
            MediaEntity mediaEntity3 = albumPageController.currentlyPreviewingSuggestedItem;
            if (((mediaEntity3 == null || (attributes2 = mediaEntity3.getAttributes()) == null) ? false : C19981l.m26521c(attributes2.getIsPreviewPlaying(), Boolean.TRUE)) && (mediaEntity2 = albumPageController.currentlyPreviewingSuggestedItem) != null && (attributes = mediaEntity2.getAttributes()) != null) {
                attributes.setPreviewPlaying(Boolean.FALSE);
            }
        }
        InterfaceC21058A interfaceC21058A = albumPageController.callbacks;
        if (interfaceC21058A != null) {
            interfaceC21058A.mo27820k(mediaEntity);
        }
        albumPageController.currentlyPreviewingSuggestedItem = mediaEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildModelsInternal$lambda$87$lambda$86$lambda$80(AlbumPageController albumPageController, Album album, MediaEntity mediaEntity, int i10, C21859c c21859c, C21857a c21857a, View view, int i11) {
        C21062E c21062e = albumPageController.albumPageViewController;
        C19981l.m26522d(view);
        return c21062e.m27833M0(album, mediaEntity, view, i10, albumPageController.arguments);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsInternal$lambda$87$lambda$86$lambda$84(final Album album, final AlbumPageController albumPageController, final MediaEntity mediaEntity, C21859c c21859c, C21857a c21857a, final int i10) {
        Integer trackCount;
        c21857a.m28520h().setOnClickListener(new ViewOnClickListenerC21111o());
        c21857a.m28515c().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o7.p
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                AlbumPageController.buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$82(this.f68681a, mediaEntity, album, compoundButton, z10);
            }
        });
        c21857a.m28516d().setOnClickListener(new View.OnClickListener() { // from class: o7.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlbumPageController.buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$83(this.f68687a, mediaEntity, i10, view);
            }
        });
        View view = c21857a.f71118m;
        if (view == null) {
            C19981l.m26531m("divider");
            throw null;
        }
        ViewParent parent = view.getParent();
        C19981l.m26523e(parent, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) parent;
        C8839c c8839c = new C8839c();
        c8839c.m11570e(constraintLayout);
        Attributes attributes = album.getAttributes();
        if (attributes == null || (trackCount = attributes.getTrackCount()) == null) {
            trackCount = 0;
        }
        if (i10 == trackCount.intValue()) {
            c8839c.m11571f(R.id.song_index);
        } else {
            c8839c.m11571f(R.id.title);
        }
        c8839c.m11568b(constraintLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$82(AlbumPageController albumPageController, MediaEntity mediaEntity, Album album, CompoundButton compoundButton, boolean z10) {
        C19981l.m26525g(compoundButton, "<unused var>");
        if (z10) {
            InterfaceC21058A interfaceC21058A = albumPageController.callbacks;
            if (interfaceC21058A != null) {
                interfaceC21058A.mo27823o(mediaEntity, album, -1);
                return;
            }
            return;
        }
        InterfaceC21058A interfaceC21058A2 = albumPageController.callbacks;
        if (interfaceC21058A2 != null) {
            interfaceC21058A2.mo27811a(mediaEntity, album, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$83(AlbumPageController albumPageController, MediaEntity mediaEntity, int i10, View view) {
        C21062E c21062e = albumPageController.albumPageViewController;
        C19981l.m26522d(view);
        c21062e.mo2721q(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsInternal$lambda$87$lambda$86$lambda$85(C21859c c21859c, C21857a c21857a) {
        c21857a.m28520h().setOnClickListener(null);
        c21857a.m28515c().setOnCheckedChangeListener(null);
        c21857a.m28516d().setOnClickListener(null);
        c21857a.m28521i().setOnLongClickListener(null);
        c21857a.m28521i().setOnClickListener(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsInternal$lambda$91$lambda$90$lambda$89(AlbumPageController albumPageController, MediaEntity item, View view) {
        C21062E c21062e = albumPageController.albumPageViewController;
        C19981l.m26522d(view);
        c21062e.getClass();
        C19981l.m26525g(item, "item");
        if (item.getContentType() == 45) {
            Bundle bundle = new Bundle();
            bundle.putString("adamId", item.getId());
            bundle.putInt("intent_key_content_type", 45);
            EnumC13331b.m16921t(c21062e.m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, item.getId(), null, null, null);
            C3671p.m5699p(C4360Q.m6690a(view), R.id.curator_label_fragment, bundle, null, null, 12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsInternal$lambda$95$lambda$94$lambda$93(C12445i1 c12445i1, AbstractC10432l.a aVar) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22111O3 abstractC22111O3 = viewDataBinding instanceof AbstractC22111O3 ? (AbstractC22111O3) viewDataBinding : null;
        if (abstractC22111O3 != null) {
            abstractC22111O3.mo11685g0(null);
            abstractC22111O3.f72416Z.setOnClickListener(null);
        }
    }

    private final void clearAudioBadgingListeners(ViewGroup container) {
        if (container != null) {
            int childCount = container.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                container.getChildAt(i10).setOnClickListener(null);
            }
        }
    }

    private final void clearPlaybackButtonListeners(ViewGroup buttonGroup) {
        Objects.toString(buttonGroup);
        if (buttonGroup != null) {
            int childCount = buttonGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                buttonGroup.getChildAt(i10).setOnClickListener(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createAndAssignMotionManager(TextureView textureView, String str, String str2) {
        TextureView.SurfaceTextureListener surfaceTextureListener = textureView.getSurfaceTextureListener();
        TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d ? (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener : null;
        if (textureViewSurfaceTextureListenerC7945d != null) {
            textureViewSurfaceTextureListenerC7945d.m10406e();
        }
        TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d2 = new TextureViewSurfaceTextureListenerC7945d(str, this.mMotionMgrRegistry, null, str2, 52);
        if (textureView.getWidth() > 0 && textureView.getHeight() > 0) {
            textureViewSurfaceTextureListenerC7945d2.m10407f(textureView.getWidth(), textureView.getHeight());
            SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
            if (surfaceTexture != null) {
                textureViewSurfaceTextureListenerC7945d2.m10405d(surfaceTexture);
            }
        } else if (!textureView.isLaidOut() || textureView.isLayoutRequested()) {
            textureView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC10692m(textureView, textureViewSurfaceTextureListenerC7945d2));
        } else if (textureView.getSurfaceTextureListener() == textureViewSurfaceTextureListenerC7945d2) {
            textureViewSurfaceTextureListenerC7945d2.m10407f(textureView.getWidth(), textureView.getHeight());
            SurfaceTexture surfaceTexture2 = textureView.getSurfaceTexture();
            if (surfaceTexture2 != null) {
                textureViewSurfaceTextureListenerC7945d2.m10405d(surfaceTexture2);
            }
        }
        textureView.setSurfaceTextureListener(textureViewSurfaceTextureListenerC7945d2);
    }

    private final int getArtworkBGColor() {
        return getColorScheme().mo27126b();
    }

    private final C20587f getArtworkColorScheme() {
        InterfaceC11153g interfaceC11153gMo27819j;
        C20587f artworkColorScheme;
        InterfaceC21058A interfaceC21058A = this.callbacks;
        if (interfaceC21058A != null && (interfaceC11153gMo27819j = interfaceC21058A.mo27819j()) != null && (artworkColorScheme = interfaceC11153gMo27819j.get_artworkColorScheme()) != null) {
            return artworkColorScheme;
        }
        int i10 = C20587f.f66800k;
        return C20587f.a.m27135d();
    }

    private final C20587f getColorScheme() {
        InterfaceC11153g interfaceC11153gMo27819j;
        C20587f colorScheme;
        InterfaceC21058A interfaceC21058A = this.callbacks;
        if (interfaceC21058A != null && (interfaceC11153gMo27819j = interfaceC21058A.mo27819j()) != null && (colorScheme = interfaceC11153gMo27819j.getColorScheme()) != null) {
            return colorScheme;
        }
        int i10 = C20587f.f66800k;
        return C20587f.a.m27135d();
    }

    private final long getDurationInMillis(Album album) {
        Long durationInMillis;
        if (this.launchMode == 1 && (album instanceof LibraryAlbum) && !this.albumPresenter.f39740b) {
            LibraryAttributes libraryAttributes = album.getLibraryAttributes();
            AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
            if (albumLibraryAttributes != null) {
                return albumLibraryAttributes.getLibraryDurationInMillis();
            }
            return 0L;
        }
        Attributes attributes = album.getAttributes();
        if (attributes == null || (durationInMillis = attributes.getDurationInMillis()) == null) {
            return 0L;
        }
        return durationInMillis.longValue();
    }

    private final int getInstanceCount(MediaEntity entity) {
        Integer num = this.mDuplicateIds.get(entity.getId());
        if (num == null) {
            num = 0;
        }
        int iIntValue = num.intValue() + 1;
        this.mDuplicateIds.put(entity.getId(), Integer.valueOf(iIntValue));
        entity.getTitle();
        return iIntValue;
    }

    private final String getItemTitle(MediaEntity track) {
        MediaEntity parentEntity;
        Relationship relationship;
        MediaEntity[] entities;
        Song song = track instanceof Song ? (Song) track : null;
        if (song != null && (parentEntity = song.getParentEntity()) != null) {
            Attributes attributes = parentEntity.getAttributes();
            String name = attributes != null ? attributes.getName() : null;
            Map<String, Relationship> relationships = parentEntity.getRelationships();
            Integer numValueOf = (relationships == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) ? null : Integer.valueOf(entities.length);
            if (numValueOf != null && name != null && numValueOf.intValue() > 1) {
                String title = track.getTitle();
                if (title != null) {
                    return C1708A.m2874e0(title, name.concat(": "));
                }
                return null;
            }
        }
        return track.getTitle();
    }

    private final int getMediaEntityIndex(MediaEntity mediaEntity, Map<String, ? extends Set<Integer>> idsToIndex, int defaultIndex) {
        Meta meta;
        String[] formerIds;
        Set<Integer> set;
        Set<Integer> set2;
        int iIntValue = (idsToIndex == null || (set2 = idsToIndex.get(mediaEntity.getId())) == null) ? -1 : ((Number) C10083v.m14445a0(set2)).intValue();
        Meta meta2 = mediaEntity.getMeta();
        String[] formerIds2 = meta2 != null ? meta2.getFormerIds() : null;
        boolean z10 = formerIds2 == null || formerIds2.length == 0;
        if (iIntValue == -1 && !z10 && (meta = mediaEntity.getMeta()) != null && (formerIds = meta.getFormerIds()) != null) {
            for (String str : formerIds) {
                if (idsToIndex != null ? idsToIndex.containsKey(str) : false) {
                    if (str != null) {
                        iIntValue = (idsToIndex == null || (set = idsToIndex.get(str)) == null) ? -1 : ((Number) C10083v.m14445a0(set)).intValue();
                        Unit unit = Unit.f64582a;
                    }
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        return iIntValue == -1 ? defaultIndex : iIntValue;
    }

    private final String getMotionAssetUrl(ArtworkVariantType artworkTokenFlavor, String libraryArtworkToken, EditorialVideo editorialVideo) {
        Long persistentId;
        if (!C19465u0.m25821c()) {
            return null;
        }
        Album album = this.album;
        if ((album instanceof LibraryAlbum) && (artworkTokenFlavor == ArtworkVariantType.PORTRAIT_MOTION || artworkTokenFlavor == ArtworkVariantType.MOTION)) {
            String strM15823q = EnumC11551N.m15823q((album == null || (persistentId = album.getPersistentId()) == null) ? 0L : persistentId.longValue(), libraryArtworkToken, artworkTokenFlavor);
            if (strM15823q != null) {
                return EnumC19125j.INSTANCE.m25363q(strM15823q);
            }
            return null;
        }
        if (album instanceof LibraryAlbum) {
            Objects.toString(artworkTokenFlavor);
            return null;
        }
        if (editorialVideo != null) {
            return editorialVideo.getVideo();
        }
        return null;
    }

    private final int getTrackCount(Album album, MediaEntity[] albumTracks) {
        Integer trackCount;
        Attributes attributes = album.getAttributes();
        int iIntValue = (attributes == null || (trackCount = attributes.getTrackCount()) == null) ? 0 : trackCount.intValue();
        LibraryAttributes libraryAttributes = album.getLibraryAttributes();
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        Integer numValueOf = albumLibraryAttributes != null ? Integer.valueOf(albumLibraryAttributes.getLibraryItemCount()) : null;
        if (this.launchMode != 1 || !(album instanceof LibraryAlbum) || this.albumPresenter.f39740b) {
            return iIntValue;
        }
        if (numValueOf != null && numValueOf.intValue() == 0) {
            if (albumTracks != null) {
                return albumTracks.length;
            }
            return 0;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0051  */
    /* JADX WARN: Code duplicated, block: B:34:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x005c  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    private final String getTrackSubTitle(MediaEntity track) {
        Attributes attributes;
        String artistName;
        Album album;
        String artistName2;
        Attributes attributes2;
        Attributes attributes3;
        String artistName3;
        Attributes attributes4;
        Attributes attributes5;
        MediaEntity parentEntity;
        Attributes attributes6;
        Song song = track instanceof Song ? (Song) track : null;
        if (song == null || (parentEntity = song.getParentEntity()) == null) {
            attributes = track.getAttributes();
            if (attributes != null) {
                artistName = attributes.getArtistName();
            } else {
                artistName = null;
            }
            album = this.album;
            if (album != null || (attributes5 = album.getAttributes()) == null) {
                artistName2 = null;
            } else {
                artistName2 = attributes5.getArtistName();
            }
            if (C1732w.m2980y(artistName, artistName2, false)) {
                attributes2 = track.getAttributes();
                if (attributes2 != null) {
                    return attributes2.getArtistName();
                }
            } else {
                attributes3 = track.getAttributes();
                if (attributes3 != null) {
                    artistName3 = attributes3.getArtistName();
                } else {
                    artistName3 = null;
                }
                if (artistName3 != null) {
                    attributes4 = track.getAttributes();
                    if (attributes4 != null) {
                        return attributes4.getArtistName();
                    }
                } else {
                    attributes2 = track.getAttributes();
                    if (attributes2 != null) {
                        return attributes2.getArtistName();
                    }
                }
            }
        } else {
            Attributes attributes7 = parentEntity.getAttributes();
            if (attributes7 != null) {
                attributes7.getArtistName();
            }
            Attributes attributes8 = track.getAttributes();
            if (attributes8 != null) {
                attributes8.getArtistName();
            }
            Album album2 = this.album;
            if (album2 != null && (attributes6 = album2.getAttributes()) != null) {
                attributes6.getArtistName();
            }
            Attributes attributes9 = parentEntity.getAttributes();
            String artistName4 = attributes9 != null ? attributes9.getArtistName() : null;
            Attributes attributes10 = track.getAttributes();
            if (!C1732w.m2980y(artistName4, attributes10 != null ? attributes10.getArtistName() : null, false)) {
                attributes = track.getAttributes();
                if (attributes != null) {
                    artistName = attributes.getArtistName();
                } else {
                    artistName = null;
                }
                album = this.album;
                if (album != null) {
                    artistName2 = null;
                } else {
                    artistName2 = null;
                }
                if (C1732w.m2980y(artistName, artistName2, false)) {
                    attributes2 = track.getAttributes();
                    if (attributes2 != null) {
                        return attributes2.getArtistName();
                    }
                } else {
                    attributes3 = track.getAttributes();
                    if (attributes3 != null) {
                        artistName3 = attributes3.getArtistName();
                    } else {
                        artistName3 = null;
                    }
                    if (artistName3 != null) {
                        attributes4 = track.getAttributes();
                        if (attributes4 != null) {
                            return attributes4.getArtistName();
                        }
                    } else {
                        attributes2 = track.getAttributes();
                        if (attributes2 != null) {
                            return attributes2.getArtistName();
                        }
                    }
                }
            }
        }
        return null;
    }

    private final void handleAlbumActionButtonClick(MediaEntity album) {
        InterfaceC11153g interfaceC11153gMo27819j;
        album.getTitle();
        album.getId();
        LibraryAttributes libraryAttributes = album.getLibraryAttributes();
        if (libraryAttributes != null && libraryAttributes.getActionButtonState() == 2) {
            InterfaceC21058A interfaceC21058A = this.callbacks;
            if (interfaceC21058A != null) {
                interfaceC21058A.mo15454m();
                return;
            }
            return;
        }
        InterfaceC21058A interfaceC21058A2 = this.callbacks;
        onActionButtonClicked(album, (interfaceC21058A2 == null || (interfaceC11153gMo27819j = interfaceC21058A2.mo27819j()) == null) ? null : Integer.valueOf(interfaceC11153gMo27819j.getLaunchMode()));
        InterfaceC21058A interfaceC21058A3 = this.callbacks;
        if (interfaceC21058A3 != null) {
            interfaceC21058A3.mo15453e(album);
        }
    }

    private final boolean isDarkArtwork() {
        return getColorScheme().m27128d();
    }

    private final boolean isDirectlyRelatedContentSection(String key) {
        InterfaceC11153g interfaceC11153gMo27819j;
        Boolean boolIsDirectlyRelatedContent;
        InterfaceC21058A interfaceC21058A = this.callbacks;
        if (interfaceC21058A == null || (interfaceC11153gMo27819j = interfaceC21058A.mo27819j()) == null || (boolIsDirectlyRelatedContent = interfaceC11153gMo27819j.isDirectlyRelatedContent(key)) == null) {
            return false;
        }
        return boolIsDirectlyRelatedContent.booleanValue();
    }

    private final boolean isMediaLibraryReady() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        return mediaLibraryM15114d0 != null && ((C10503a) mediaLibraryM15114d0).isReady();
    }

    public static /* synthetic */ void onActionButtonClicked$default(AlbumPageController albumPageController, MediaEntity mediaEntity, Integer num, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            num = null;
        }
        albumPageController.onActionButtonClicked(mediaEntity, num);
    }

    private final void onSwipeItem(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        if (item != null) {
            item.getPersistentId();
        }
        putBackSwipedItem(position);
        if (!isMediaLibraryReady() || item == null) {
            postError();
        } else {
            this.albumPageViewController.m27831K0(item, this.arguments);
        }
    }

    private final void populateNonUberArtwork(Album album, ArtworkVariantType artworkTokenFlavor, MutableLiveData<String[]> liveImageUrls) {
        if (album.getPersistentId() == null) {
            album.getTitle();
            return;
        }
        CollectionItemView collectionItemView = album.toCollectionItemView(null);
        if (collectionItemView == null) {
            album.getTitle();
            return;
        }
        DelegatingCollectionItemView delegatingCollectionItemView = new DelegatingCollectionItemView(collectionItemView, liveImageUrls, false, 4, null);
        album.getTitle();
        Objects.toString(artworkTokenFlavor);
        EnumC11551N.INSTANCE.m15831x(delegatingCollectionItemView, artworkTokenFlavor);
    }

    private final void postError() {
        InterfaceC11153g interfaceC11153gMo27819j;
        InterfaceC11153g interfaceC11153gMo27819j2;
        if (C0001b.m7g()) {
            C4777a.f15977a.getClass();
            if (C4777a.m7054h()) {
                InterfaceC21058A interfaceC21058A = this.callbacks;
                if (interfaceC21058A == null || (interfaceC11153gMo27819j2 = interfaceC21058A.mo27819j()) == null) {
                    return;
                }
                interfaceC11153gMo27819j2.postError(new C11155i(EnumC11154h.TRACKACTION_ML_NOT_READY));
                return;
            }
        }
        InterfaceC21058A interfaceC21058A2 = this.callbacks;
        if (interfaceC21058A2 == null || (interfaceC11153gMo27819j = interfaceC21058A2.mo27819j()) == null) {
            return;
        }
        interfaceC11153gMo27819j.postError(new C11155i(EnumC11154h.TRACKACTION_SHOW_UPSELL));
    }

    private final void putBackSwipedItem(int position) {
        int i10 = getAdapter().f38124l;
        if (position < 0 || position >= getAdapter().f38124l || isBuildingModels() || hasPendingModelBuild()) {
            return;
        }
        notifyModelChanged(position);
    }

    private final void setAudioBadgingListeners(ViewGroup container) {
        final int i10;
        if (container != null) {
            Iterator<Integer> it = C23539j.m29866n(0, container.getChildCount()).iterator();
            while (((C23534e) it).f78737c) {
                View childAt = container.getChildAt(((AbstractC10052D) it).mo2110a());
                switch (childAt.getId()) {
                    case R.id.digital_master_badge /* 2131362560 */:
                        i10 = 1;
                        break;
                    case R.id.dolby_atmos_badge /* 2131362578 */:
                        i10 = 4;
                        break;
                    case R.id.hi_res_lossless_badge /* 2131363424 */:
                        i10 = 3;
                        break;
                    case R.id.lossless_badge /* 2131363628 */:
                        i10 = 2;
                        break;
                    default:
                        i10 = -1;
                        break;
                }
                if (childAt.isEnabled() && i10 != -1) {
                    childAt.setOnClickListener(new View.OnClickListener() { // from class: o7.f
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            AlbumPageController.m15311x6d398671(this.f68639a, i10, view);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setAudioBadgingListeners$lambda$105$lambda$104$lambda$103$lambda$102 */
    public static final void m15311x6d398671(AlbumPageController albumPageController, int i10, View view) {
        C21062E c21062e = albumPageController.albumPageViewController;
        AbstractC22262X2 abstractC22262X2 = (AbstractC22262X2) C8878g.m11715d(LayoutInflater.from(c21062e.m16067K()), R.layout.dialog_quality_disclosure, null, false, C8878g.f31039b);
        DialogInterface.OnClickListener dialogInterfaceOnClickListenerC11947s = new DialogInterfaceOnClickListenerC11947s(c21062e);
        int i11 = R.string.learn_more;
        if (i10 == 1) {
            abstractC22262X2.mo28840o0(R.drawable.ic_disclosure_appledigitalmasters);
            abstractC22262X2.mo28843r0(R.string.digital_master_title);
            abstractC22262X2.mo28842q0(c21062e.m16067K().getString(R.string.product_header_digital_master_source_message));
            dialogInterfaceOnClickListenerC11947s = new DialogInterfaceOnClickListenerC11951u(c21062e);
        } else if (i10 == 2) {
            abstractC22262X2.mo28840o0(R.drawable.ic_disclosure_lossless);
            abstractC22262X2.mo28843r0(R.string.player_lossless_indicator);
            abstractC22262X2.mo28842q0(c21062e.m16067K().getString(R.string.product_header_lossless_source_message));
        } else if (i10 == 3) {
            abstractC22262X2.mo28840o0(R.drawable.ic_disclosure_lossless);
            abstractC22262X2.mo28843r0(R.string.player_hi_res_lossless_indicator);
            abstractC22262X2.mo28842q0(c21062e.m16067K().getString(R.string.product_header_hi_res_lossless_source_message));
        } else if (i10 == 4) {
            abstractC22262X2.mo28840o0(R.drawable.ic_disclosure_dolby);
            abstractC22262X2.mo28843r0(R.string.product_header_dolby_atmos_title);
            abstractC22262X2.mo28842q0(c21062e.m16067K().getString(R.string.product_header_dolby_atmos_source_message));
            dialogInterfaceOnClickListenerC11947s = new DialogInterfaceOnClickListenerC11949t(c21062e);
            i11 = R.string.settings;
        }
        DialogInterfaceC8598d.a positiveButton = new DialogInterfaceC8598d.a(c21062e.m16067K()).setView(abstractC22262X2.f31017d).setPositiveButton(R.string.OK, null);
        positiveButton.m11193b(c21062e.m16067K().getString(i11).toUpperCase(), dialogInterfaceOnClickListenerC11947s);
        positiveButton.create().show();
    }

    private final void setupPlaybackButtonListeners(AbstractC22544n1 buttonGroup) {
        Objects.toString(buttonGroup);
        View[] viewArr = {buttonGroup.f74730Z.f31017d, buttonGroup.f74731a0.f31017d};
        for (int i10 = 0; i10 < 2; i10++) {
            viewArr[i10].setOnClickListener(new ViewOnClickListenerC9909c(this, 2));
        }
        buttonGroup.f74728X.f31017d.setOnClickListener(new ViewOnClickListenerC9910d(this, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupPlaybackButtonListeners$lambda$52$lambda$51(AlbumPageController albumPageController, View view) {
        Album album = albumPageController.album;
        Objects.toString(album);
        if (album != null) {
            C21062E c21062e = albumPageController.albumPageViewController;
            C19981l.m26522d(view);
            c21062e.m27830J0(album, view, albumPageController.arguments);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupPlaybackButtonListeners$lambda$53(AlbumPageController albumPageController, View view) {
        Album album = albumPageController.album;
        Objects.toString(album);
        if (album == null) {
            return;
        }
        albumPageController.handleAlbumActionButtonClick(album);
    }

    private final void startCatalogHeaderMotionIfNeeded(TextureView motionView, String videoAssetUrl, String albumName) {
        TextureView.SurfaceTextureListener surfaceTextureListener = motionView.getSurfaceTextureListener();
        TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d ? (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener : null;
        boolean zM26521c = textureViewSurfaceTextureListenerC7945d != null ? true ^ C19981l.m26521c(textureViewSurfaceTextureListenerC7945d.f27156a, videoAssetUrl) : true;
        if (videoAssetUrl == null || !zM26521c) {
            return;
        }
        createAndAssignMotionManager(motionView, videoAssetUrl, albumName);
        if (!motionView.isLaidOut() || motionView.isLayoutRequested()) {
            motionView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC10694o());
        } else {
            restartMotion();
        }
    }

    public final void automaticPlay(Album autoPlayAlbum) {
        C19981l.m26525g(autoPlayAlbum, "autoPlayAlbum");
        C21062E c21062e = this.albumPageViewController;
        Bundle bundle = this.arguments;
        c21062e.getClass();
        CollectionItemView collectionItemView = autoPlayAlbum.toCollectionItemView(bundle);
        C1355a c1355aM27826G0 = C21062E.m27826G0(bundle);
        BaseActivity baseActivityM16067K = c21062e.m16067K();
        C19981l.m26524f(baseActivityM16067K, "getContext(...)");
        C13606L0.m17219N(collectionItemView, c1355aM27826G0, baseActivityM16067K, false, null);
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(Album album, Set<? extends String> set) {
        buildModels2(album, (Set<String>) set);
    }

    public final void clear() {
        this.callbacks = null;
    }

    public final void clearCachedHeader() {
        this.cachedHeader = null;
    }

    public final String constructTrackItemId(MediaEntity track) {
        C19981l.m26525g(track, "track");
        int instanceCount = getInstanceCount(track);
        return "albumItem:" + track.getId() + "-" + instanceCount + ":listItem";
    }

    public final Album getAlbum() {
        return this.album;
    }

    public final C10746b getAlbumPresenter() {
        return this.albumPresenter;
    }

    public final MediaApiResponse getPageData() {
        return this.pageData;
    }

    public final void onActionButtonClicked(MediaEntity albumCollection, Integer launchMode) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 != null) {
            ((C10503a) mediaLibraryM15114d0).isReady();
        }
        Objects.toString(albumCollection);
        if (albumCollection == null) {
            return;
        }
        MediaLibrary mediaLibraryM15114d1 = C10503a.m15114d0();
        if (mediaLibraryM15114d1 == null || !((C10503a) mediaLibraryM15114d1).isReady()) {
            postError();
            return;
        }
        C21062E c21062e = this.albumPageViewController;
        Bundle bundle = new Bundle();
        bundle.putInt("launch_mode", launchMode != null ? launchMode.intValue() : 0);
        Unit unit = Unit.f64582a;
        c21062e.m27829I0(albumCollection, bundle);
    }

    @Override // p160Ha.InterfaceC1910a
    public void onAddToLibraryItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        if (item != null) {
            item.getPersistentId();
        }
        onSwipeItem(item, position);
    }

    @Override // p160Ha.InterfaceC1910a
    public void onAddToQueueItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        if (item != null) {
            item.getPersistentId();
        }
        putBackSwipedItem(position);
        if (item != null) {
            this.albumPageViewController.m16074X(item);
        } else {
            postError();
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        this.mVisibilityTracker.mo14696a(recyclerView);
        removeModelBuildListener(this.mModelBuildLstnr);
        addModelBuildListener(this.mModelBuildLstnr);
        RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.f33596b0 = true;
        }
    }

    @Override // p160Ha.InterfaceC1910a
    public void onDeleteFromLibraryItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        if (item != null) {
            item.getPersistentId();
        }
        putBackSwipedItem(position);
        if (!isMediaLibraryReady() || item == null) {
            postError();
            return;
        }
        ActivityC18198i activityC18198i = this.context;
        if (C11721s.m15945g(activityC18198i instanceof BaseActivity ? (BaseActivity) activityC18198i : null, item, this.launchMode == 1, true)) {
            return;
        }
        this.albumPageViewController.m16075Y(item, null, false);
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        this.mVisibilityTracker.mo14697c(recyclerView);
        removeModelBuildListener(this.mModelBuildLstnr);
    }

    @Override // p160Ha.InterfaceC1910a
    public void onDownloadItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        if (item != null) {
            item.getPersistentId();
        }
        onSwipeItem(item, position);
    }

    @Override // p160Ha.InterfaceC1910a
    public void onPlayNextItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        if (item != null) {
            item.getPersistentId();
        }
        putBackSwipedItem(position);
        if (item != null) {
            this.albumPageViewController.m16082e0(item, this.album);
        } else {
            postError();
        }
    }

    public final void pauseMotion() {
        this.mMotionMgrRegistry.mo10403c();
    }

    public final void restartMotion() {
        this.mVisibilityTracker.m14899b();
        this.mVisibilityTracker.m14900d(true);
    }

    public final void setAlbum(Album album) {
        this.album = album;
    }

    public final void setLaunchMode(int launchMode) {
        this.launchMode = launchMode;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            bundle.putInt("launchMode", launchMode);
        }
    }

    public final void setPageData(MediaApiResponse mediaApiResponse) {
        this.pageData = mediaApiResponse;
    }

    public final void setUpsellBannerTitle(String bannerTitle) {
        this.staticUpsellBannerTitle = bannerTitle;
    }

    public final void shareItem(Context context, CollectionItemView item, String shareTitle) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(item, "item");
        C19981l.m26525g(shareTitle, "shareTitle");
        this.albumPageViewController.m16085j0(context, item, shareTitle, null);
    }

    public final void showActionSheet(ActivityC9033t activity, CollectionItemView item, C1355a filter, boolean libraryMode) {
        C19981l.m26525g(activity, "activity");
        C19981l.m26525g(filter, "filter");
        ActionSheetDialogFragment.C11604a c11604a = new ActionSheetDialogFragment.C11604a(item);
        c11604a.f41940b = false;
        c11604a.f41941c = filter;
        c11604a.f41945g = libraryMode;
        c11604a.f41943e = item;
        c11604a.f41947i = true;
        ActionSheetDialogFragment actionSheetDialogFragmentM15886d1 = ActionSheetDialogFragment.m15886d1(c11604a);
        actionSheetDialogFragmentM15886d1.f41929c = this.albumPageViewController;
        actionSheetDialogFragmentM15886d1.show(activity.m12337M(), "actionsheet");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumPageController(ActivityC18198i context, InterfaceC21058A interfaceC21058A, C10746b albumPresenter, FloatingElementsViewModel floatingElementsViewModel, Bundle bundle, InterfaceC9131C viewLifecycleOwner) {
        super(AbstractC10449r.defaultModelBuildingHandler, C10447q.m14964a());
        C19981l.m26525g(context, "context");
        C19981l.m26525g(albumPresenter, "albumPresenter");
        C19981l.m26525g(floatingElementsViewModel, "floatingElementsViewModel");
        C19981l.m26525g(viewLifecycleOwner, "viewLifecycleOwner");
        this.context = context;
        this.callbacks = interfaceC21058A;
        this.albumPresenter = albumPresenter;
        this.floatingElementsViewModel = floatingElementsViewModel;
        this.arguments = bundle;
        this.STANDARD_SWOOSH_ITEMS_COLUMN_COUNT = context.getResources().getInteger(R.integer.grid_b_column_count);
        this.PROFILE_SWOOSH_ITEMS_COLUMN_COUNT = context.getResources().getInteger(R.integer.grid_c_column_count);
        C21062E c21062e = new C21062E(context);
        InterfaceC21058A interfaceC21058A2 = this.callbacks;
        C21059B c21059b = interfaceC21058A2 instanceof C21059B ? (C21059B) interfaceC21058A2 : null;
        InterfaceC2854a interfaceC2854a = c21059b != null ? c21059b.f68546d : null;
        if (interfaceC2854a != null) {
            c21062e.f42888b = interfaceC2854a;
        }
        this.albumPageViewController = c21062e;
        this.idsToIndex = new LinkedHashMap();
        this.mVisibilityTracker = new C10395M();
        this.mMotionMgrRegistry = new C7943b();
        this.mDuplicateIds = new LinkedHashMap();
        this.liveImageUrls = new MutableLiveData<>();
        this.mModelBuildLstnr = new C10693n();
        this.endSpacing = context.getResources().getDimensionPixelSize(R.dimen.endMargin);
        this.itemSpacing = context.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_item_spacing_gutter);
        this.peek = context.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_peek);
        setDebugLoggingEnabled(true);
        viewLifecycleOwner.getLifecycle().mo12769a(new C10680a(viewLifecycleOwner, this));
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(Album data, Set<String> data2) {
        if (data != null) {
            this.album = data;
            this.cachedHeader = buildHeaderModelInternal(data);
            buildModelsInternal(data);
        }
    }

    private static /* synthetic */ void getLaunchMode$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$81(View view) {
    }
}
