package com.apple.android.music.collection.mediaapi.controller;

import ai.C8535l;
import ai.C8537n;
import ai.C8541r;
import ai.C8543t;
import ai.C8544u;
import ai.InterfaceC8534k;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuffColorFilter;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9130B;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9142L;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.C9444m;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10049A;
import bi.C10051C;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10392J;
import com.airbnb.epoxy.C10395M;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10419e0;
import com.airbnb.epoxy.InterfaceC10425h0;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.airbnb.epoxy.paging.PagedListEpoxyController;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C10550C1;
import com.apple.android.music.C10552D0;
import com.apple.android.music.C10560F0;
import com.apple.android.music.C10570I1;
import com.apple.android.music.C10574K;
import com.apple.android.music.C10577L;
import com.apple.android.music.C10578L0;
import com.apple.android.music.C10586P;
import com.apple.android.music.C10588Q;
import com.apple.android.music.C10589Q0;
import com.apple.android.music.C10605Z;
import com.apple.android.music.C13446p;
import com.apple.android.music.C13448p1;
import com.apple.android.music.C14178q1;
import com.apple.android.music.C15603v1;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.ViewOnClickListenerC10672c;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC11017r;
import com.apple.android.music.collection.mediaapi.viewmodel.C11148b;
import com.apple.android.music.collection.mediaapi.viewmodel.C11155i;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11154h;
import com.apple.android.music.collection.mediaapi.viewmodel.ViewOnClickListenerC11157k;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.commerce.fragments.ViewOnClickListenerC11397s;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.common.ReactionsFragment;
import com.apple.android.music.common.actionsheet.C11721s;
import com.apple.android.music.common.actionsheet.ViewOnClickListenerC11657b;
import com.apple.android.music.common.actionsheet.ViewOnClickListenerC11659c;
import com.apple.android.music.common.actionsheet.ViewOnClickListenerC11661d;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.activity.ViewOnClickListenerC11797e;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.EditorsTextParagraph;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.common.views.ViewOnClickListenerC12136h0;
import com.apple.android.music.download.EnumC12368g;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.Link;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Association;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Description;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Views;
import com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ColorInfo;
import com.apple.android.music.model.CoverArtworkRecipe;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.profiles.C14102m;
import com.apple.android.music.search.fragments.viewpager.C14741x;
import com.apple.android.music.search.fragments.viewpager.ViewOnClickListenerC14680E;
import com.apple.android.music.search.fragments.viewpager.ViewOnClickListenerC14740w;
import com.apple.android.music.settings.services.MediaTransferService;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15501J;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15566i1;
import com.apple.android.music.utils.EnumC15594w0;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.flexbox.FlexboxLayout;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.File;
import java.io.IOException;
import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p006A6.C0079e;
import p006A6.C0080f;
import p006A6.C0081g;
import p028B6.EnumC0244a;
import p047C3.C0532k;
import p064Ck.C0708p;
import p087E.C0911a;
import p098Ea.C1053l;
import p138G8.C1602w;
import p145Gf.C1676d;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p151H0.C1852h;
import p157H6.C1903d;
import p160Ha.InterfaceC1910a;
import p170I.C2044B0;
import p174I3.C2248v;
import p177I6.C2282P;
import p195J3.C2446B;
import p195J3.C2527u;
import p195J3.C2533x;
import p196J4.C2635T1;
import p196J4.C2724j1;
import p258M5.C3636o;
import p262M9.C3671p;
import p292Nj.C4075S;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p298O4.C4360Q;
import p347Qb.C4777a;
import p355Qj.C4853a0;
import p505Y7.C7943b;
import p505Y7.TextureViewSurfaceTextureListenerC7945d;
import p579c8.C10150a;
import p579c8.InterfaceC10159j;
import p603dc.C18089d;
import p609e.ActivityC18198i;
import p640fb.ViewOnClickListenerC18439b;
import p641fc.C18447d;
import p689i7.C19116a;
import p689i7.EnumC19125j;
import p712ja.C19422c;
import p712ja.C19465u0;
import p733ka.C19876d;
import p739kk.C19958b;
import p763m7.C20585d;
import p763m7.C20587f;
import p763m7.C20591j;
import p776n7.C20765a;
import p792o7.C21062E;
import p792o7.C21116q0;
import p792o7.InterfaceC21058A;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.AbstractC21428a;
import p808p1.InterfaceC21454i1;
import p814p7.C21528a;
import p828q7.AbstractC21860d;
import p828q7.C21861e;
import p828q7.C21865i;
import p829q8.AbstractC21940E2;
import p829q8.AbstractC22026J3;
import p829q8.AbstractC22077M3;
import p829q8.AbstractC22088Me;
import p829q8.AbstractC22153Qb;
import p829q8.AbstractC22263X3;
import p829q8.AbstractC22362cf;
import p829q8.AbstractC22543n0;
import p829q8.AbstractC22544n1;
import p829q8.AbstractC22591pe;
import p829q8.AbstractC22646t1;
import p829q8.AbstractC22698w2;
import p829q8.C22245W2;
import p837qi.C22829a;
import p865s3.AbstractC23015a;
import p925w5.AbstractC24314c;
import p925w5.C24315d;
import p927w7.C24351c0;
import p943x2.ViewTreeObserverOnPreDrawListenerC24898t;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000î\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\b\u0007\u0018\u0000 \u0098\u00022\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0004\u0099\u0002\u009a\u0002B;\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0015J%\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u00020\u00132\u0010\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b&\u0010%J+\u0010+\u001a\u00020\u00132\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010)\u001a\u00020\u00182\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b+\u0010,J!\u0010.\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b0\u0010/J!\u00101\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b1\u0010/J!\u00102\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b2\u0010/J!\u00103\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b3\u0010/J\u0015\u00105\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u0018¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0013¢\u0006\u0004\b7\u0010\u0015J\r\u00109\u001a\u000208¢\u0006\u0004\b9\u0010:J-\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010;\u001a\u0002082\b\b\u0002\u0010=\u001a\u00020<2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>¢\u0006\u0004\bA\u0010BJ%\u0010G\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020C2\u0006\u0010\u001a\u001a\u00020D2\u0006\u0010F\u001a\u00020E¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u000208H\u0016¢\u0006\u0004\bI\u0010:J1\u0010P\u001a\u00020N2\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020\u00182\u0006\u0010M\u001a\u00020\u00182\n\b\u0002\u0010O\u001a\u0004\u0018\u00010N¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u000208H\u0002¢\u0006\u0004\bR\u0010:J!\u0010S\u001a\u0002082\u0010\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001eH\u0002¢\u0006\u0004\bS\u0010TJ!\u0010U\u001a\u0002082\u0010\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001eH\u0002¢\u0006\u0004\bU\u0010TJ!\u0010V\u001a\u0002082\u0010\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001eH\u0002¢\u0006\u0004\bV\u0010TJ\u0019\u0010Y\u001a\u0004\u0018\u00010X2\u0006\u0010W\u001a\u00020'H\u0002¢\u0006\u0004\bY\u0010ZJ!\u0010\\\u001a\u00020\u00132\u0006\u0010W\u001a\u00020'2\b\u0010[\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\b\\\u0010]J+\u0010b\u001a\u00020\u00132\u0006\u0010_\u001a\u00020^2\b\u0010`\u001a\u0004\u0018\u00010E2\b\u0010a\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\bb\u0010cJ'\u0010d\u001a\u00020\u0013*\u00020^2\b\u0010`\u001a\u0004\u0018\u00010E2\b\u0010a\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\bd\u0010cJ5\u0010k\u001a\u0004\u0018\u00010E2\u0006\u0010f\u001a\u00020e2\b\u0010g\u001a\u0004\u0018\u00010E2\b\u0010i\u001a\u0004\u0018\u00010h2\u0006\u0010j\u001a\u000208H\u0002¢\u0006\u0004\bk\u0010lJ)\u0010n\u001a\u00020\u00132\u0006\u0010W\u001a\u00020'2\b\u0010m\u001a\u0004\u0018\u00010E2\u0006\u0010f\u001a\u00020eH\u0002¢\u0006\u0004\bn\u0010oJ'\u0010q\u001a\u0002082\u0006\u0010W\u001a\u00020'2\u0006\u0010m\u001a\u00020E2\u0006\u0010p\u001a\u00020eH\u0002¢\u0006\u0004\bq\u0010rJ\u000f\u0010s\u001a\u000208H\u0002¢\u0006\u0004\bs\u0010:J\u0017\u0010u\u001a\u0002082\u0006\u0010t\u001a\u00020\u0002H\u0002¢\u0006\u0004\bu\u0010vJ9\u0010z\u001a\"\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\u0006\u0012\u0004\u0018\u00010E0y\u0018\u00010\u001e2\b\u0010x\u001a\u0004\u0018\u00010wH\u0002¢\u0006\u0004\bz\u0010{J\u0011\u0010|\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\b|\u0010}J&\u0010\u0080\u0001\u001a\u00020\u00132\n\u0010~\u001a\u0006\u0012\u0002\b\u00030\u001b2\u0006\u0010\u007f\u001a\u00020>H\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0013\u0010\u0082\u0001\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0005\b\u0082\u0001\u0010}J'\u0010\u0084\u0001\u001a\u0006\u0012\u0002\b\u00030\u001b2\u0006\u0010\u001a\u001a\u00020\u00022\u0007\u0010\u0083\u0001\u001a\u00020\u0018H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0019\u0010\u0086\u0001\u001a\u0002082\u0006\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0005\b\u0086\u0001\u0010vJ\u0011\u0010\u0087\u0001\u001a\u000208H\u0002¢\u0006\u0005\b\u0087\u0001\u0010:J\u0011\u0010\u0088\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u0088\u0001\u0010\u0015J\u0011\u0010\u0089\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u0089\u0001\u0010\u0015J\u0011\u0010\u008a\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u008a\u0001\u0010\u0015J\u0012\u0010\u008b\u0001\u001a\u00020<H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001b\u0010\u008e\u0001\u001a\u00020\u00132\u0007\u0010K\u001a\u00030\u008d\u0001H\u0002¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J5\u0010\u0091\u0001\u001a\u00020\u00132\u0010\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001e2\u0006\u0010W\u001a\u00020'2\u0007\u0010\u0090\u0001\u001a\u000208H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J5\u0010\u0096\u0001\u001a\u00020\u00132\u0007\u0010\u0093\u0001\u001a\u00020E2\u0006\u0010K\u001a\u00020w2\u0006\u0010W\u001a\u00020'2\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0002¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u001a\u0010\u0098\u0001\u001a\u0002082\u0006\u0010K\u001a\u00020wH\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J#\u0010\u009a\u0001\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0002¢\u0006\u0005\b\u009a\u0001\u0010/J\u001c\u0010\u009b\u0001\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J#\u0010\u009e\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u009d\u00012\u0006\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u001a\u0010 \u0001\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0006\b \u0001\u0010\u009c\u0001J\u0019\u0010¡\u0001\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u0018H\u0002¢\u0006\u0005\b¡\u0001\u00106J\u0011\u0010¢\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b¢\u0001\u0010\u0015J-\u0010¤\u0001\u001a\u00020@2\u0006\u0010;\u001a\u0002082\u0007\u0010\u007f\u001a\u00030£\u00012\b\b\u0002\u0010=\u001a\u00020<H\u0002¢\u0006\u0006\b¤\u0001\u0010¥\u0001J/\u0010§\u0001\u001a\u0004\u0018\u00010@2\u0006\u0010;\u001a\u0002082\u0007\u0010\u007f\u001a\u00030¦\u00012\b\b\u0002\u0010=\u001a\u00020<H\u0002¢\u0006\u0006\b§\u0001\u0010¨\u0001J$\u0010«\u0001\u001a\u00020\u00132\u0007\u0010K\u001a\u00030©\u00012\u0007\u0010ª\u0001\u001a\u000208H\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J$\u0010\u00ad\u0001\u001a\u00020\u00132\u0007\u0010K\u001a\u00030©\u00012\u0007\u0010ª\u0001\u001a\u000208H\u0002¢\u0006\u0006\b\u00ad\u0001\u0010¬\u0001J(\u0010°\u0001\u001a\u00020\u00132\u0006\u0010W\u001a\u00020'2\f\b\u0002\u0010¯\u0001\u001a\u0005\u0018\u00010®\u0001H\u0002¢\u0006\u0006\b°\u0001\u0010±\u0001J\u001c\u0010´\u0001\u001a\u00030³\u00012\u0007\u0010²\u0001\u001a\u000208H\u0002¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u0011\u0010¶\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b¶\u0001\u0010\u0015J/\u0010º\u0001\u001a\u00020\u00132\b\u0010·\u0001\u001a\u00030\u008d\u00012\b\u0010¸\u0001\u001a\u00030\u008d\u00012\u0007\u0010¹\u0001\u001a\u000208H\u0002¢\u0006\u0006\bº\u0001\u0010»\u0001J/\u0010½\u0001\u001a\u00030¼\u00012\b\u0010·\u0001\u001a\u00030\u008d\u00012\b\u0010¸\u0001\u001a\u00030\u008d\u00012\u0006\u0010;\u001a\u000208H\u0002¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u001d\u0010¿\u0001\u001a\u0004\u0018\u0001082\u0007\u0010\u0093\u0001\u001a\u00020EH\u0002¢\u0006\u0006\b¿\u0001\u0010À\u0001R\u0015\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0006\u0010Á\u0001R\u0015\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010Â\u0001R\u0015\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\n\u0010Ã\u0001R\u001a\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\u000f\n\u0005\b\f\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010Ç\u0001R\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010È\u0001R\u0017\u0010É\u0001\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\u0017\u0010Ë\u0001\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010Ê\u0001R\u0017\u0010Ì\u0001\u001a\u00020E8\u0002X\u0082D¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u0018\u0010Ï\u0001\u001a\u00030Î\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R)\u0010W\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bW\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R,\u0010×\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b×\u0001\u0010Ø\u0001\u001a\u0006\bÙ\u0001\u0010Ú\u0001\"\u0006\bÛ\u0001\u0010Ü\u0001R0\u0010Ý\u0001\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÝ\u0001\u0010Þ\u0001\u001a\u0006\bß\u0001\u0010à\u0001\"\u0005\bá\u0001\u0010!R\u001b\u0010â\u0001\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R(\u0010¹\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¹\u0001\u0010ä\u0001\u001a\u0005\b¹\u0001\u0010:\"\u0006\bå\u0001\u0010æ\u0001R(\u0010ç\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bç\u0001\u0010ä\u0001\u001a\u0005\bè\u0001\u0010:\"\u0006\bé\u0001\u0010æ\u0001R(\u0010ê\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bê\u0001\u0010Ê\u0001\u001a\u0006\bë\u0001\u0010ì\u0001\"\u0005\bí\u0001\u00106R(\u0010î\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bî\u0001\u0010ä\u0001\u001a\u0005\bî\u0001\u0010:\"\u0006\bï\u0001\u0010æ\u0001R(\u0010ð\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bð\u0001\u0010ä\u0001\u001a\u0005\bð\u0001\u0010:\"\u0006\bñ\u0001\u0010æ\u0001R(\u0010ò\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bò\u0001\u0010ä\u0001\u001a\u0005\bò\u0001\u0010:\"\u0006\bó\u0001\u0010æ\u0001R\u0019\u0010ô\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0001\u0010ä\u0001R(\u0010ö\u0001\u001a\u0011\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u000208\u0018\u00010õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R%\u0010ú\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020E0ù\u00010ø\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u0018\u0010ý\u0001\u001a\u00030ü\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001R\u0018\u0010\u0080\u0002\u001a\u00030ÿ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0081\u0002R\u0019\u0010\u0082\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010ä\u0001R\u001c\u0010\u0084\u0002\u001a\u0005\u0018\u00010\u0083\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010\u0085\u0002R\u001b\u0010\u0086\u0002\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0087\u0002R\u001b\u0010\u0088\u0002\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010\u0089\u0002R\u001c\u0010\u008b\u0002\u001a\u0005\u0018\u00010\u008a\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0002\u0010\u008c\u0002R\u0017\u0010\u008d\u0002\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0002\u0010Ê\u0001R\u0017\u0010\u008e\u0002\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0002\u0010Ê\u0001R\u0017\u0010\u008f\u0002\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0002\u0010Ê\u0001R\u0018\u0010\u0092\u0002\u001a\u00030\u008a\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0090\u0002\u0010\u0091\u0002R\u0016\u0010\u0093\u0002\u001a\u0002088BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0093\u0002\u0010:R\u0017\u0010\u0095\u0002\u001a\u00020\u00188BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0094\u0002\u0010ì\u0001R\u0018\u0010\u0097\u0002\u001a\u00030\u008a\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0096\u0002\u0010\u0091\u0002¨\u0006\u009f\u0002²\u0006\u000e\u0010\u009c\u0002\u001a\u00030\u009b\u00028\nX\u008a\u0084\u0002²\u0006,\u0010\u009e\u0002\u001a!\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\u0006\u0012\u0004\u0018\u00010E0y0\u009d\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u009c\u0002\u001a\u00030\u009b\u00028\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;", "Lcom/airbnb/epoxy/paging/PagedListEpoxyController;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "LHa/a;", "Lc8/j;", "Le/i;", "context", "Lo7/A;", "callbacks", "Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;", "addMusicCallback", "Lcom/apple/android/music/collection/mediaapi/controller/b;", "playlistPresenter", "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "floatingElementsViewModel", "Landroid/os/Bundle;", "arguments", "<init>", "(Le/i;Lo7/A;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Landroid/os/Bundle;)V", "", "pauseMotion", "()V", "restartMotion", "clearCachedHeader", "", "currentPosition", LookupType.ITEM, "Lcom/airbnb/epoxy/w;", "buildItemModel", "(ILcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/airbnb/epoxy/w;", "", "models", "addModels", "(Ljava/util/List;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "Lcom/apple/android/music/mediaapi/models/Playlist;", "playlistCollection", "menuItemId", "launchMode", "onOptionSelectedToolbar", "(Lcom/apple/android/music/mediaapi/models/Playlist;ILjava/lang/Integer;)V", "position", "onAddToLibraryItemActionSwiped", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "onDownloadItemActionSwiped", "onDeleteFromLibraryItemActionSwiped", "onPlayNextItemActionSwiped", "onAddToQueueItemActionSwiped", "dy", "onDragOverScroll", "(I)V", "onDragOverScrollEnded", "", "isHeaderBound", "()Z", "isExpand", "", "animDuration", "Landroidx/databinding/ViewDataBinding;", "headerBinding", "Landroid/animation/Animator;", "animateHeader", "(ZJLandroidx/databinding/ViewDataBinding;)Landroid/animation/Animator;", "Landroid/content/Context;", "Lcom/apple/android/music/model/CollectionItemView;", "", "shareTitle", "shareItem", "(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)V", "isBuildingModelsInProgress", "Landroid/view/ViewGroup;", "view", "width", "height", "Landroid/graphics/Bitmap;", "composeBitmap", "getBitmapFromLayoutWithComposeView", "(Landroid/view/ViewGroup;IILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "isPlaylistEditable", "shouldAddNoResultsModel", "(Ljava/util/List;)Z", "isEmptyFavoritePlaylist", "isEmptyItem", Relationship.PLAYLIST_RELATIONSHIP_KEY, "Lcom/airbnb/epoxy/l;", "addHeaderModel", "(Lcom/apple/android/music/mediaapi/models/Playlist;)Lcom/airbnb/epoxy/l;", "flavorArtworkToken", "loadUserPlaylistArtworkForTablet", "(Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/String;)V", "Landroid/view/TextureView;", "videoTexture", "videoAssetUrl", "playlistName", "startCatalogHeaderMotionIfNeeded", "(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V", "createAndAssignMotionManager", "Lcom/apple/android/music/model/ArtworkVariantType;", "artworkTokenFlavor", "libraryArtworkToken", "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;", "editorialVideo", "isMotionEnabled", "getMotionAssetUrl", "(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Z)Ljava/lang/String;", PersonalSocialProfile.Attribute.ARTWORK_TOKEN, "populateNonUberArtwork", "(Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V", "variant", "isArtworkCached", "(Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Z", "hasCollabData", "mediaEntity", "mediaEntityHasCollabAttributes", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "collabRelationship", "Lai/u;", "getProfileImageAttributes", "(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Ljava/util/List;", "getSubtitle", "()Ljava/lang/String;", "boundModel", "binding", "checkPendingRestoreHeader", "(Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V", "getNotes", "pos", "addTrackModel", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)Lcom/airbnb/epoxy/w;", "isItemAvailable", "shouldShowTrackPosition", "addBottomLoadingModel", "showEmptyFavoritePlaylistMessage", "addNoSearchResultsModel", "getPlaylistDurationInMillis", "()J", "Landroid/view/View;", "centerViewInRemainingScreenSpace", "(Landroid/view/View;)V", "forceSquare", "addFooterModel", "(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/Playlist;Z)V", "key", "Lm7/j;", TtmlNode.TAG_STYLE, "addExtraSection", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/Playlist;Lm7/j;)V", "showSeeAll", "(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z", "onSwipeItem", "getPlaylistItemIndex", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "", "getIndexesMapForItem", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/Set;", "getItemIndexWithFormerIds", "putBackSwipedItem", "postError", "Lq8/J3;", "animateNonUberHeader", "(ZLq8/J3;J)Landroid/animation/Animator;", "Lq8/M3;", "animateUberHeader", "(ZLq8/M3;J)Landroid/animation/Animator;", "Landroid/widget/ImageView;", "isCurrentlyInSearchMode", "animateSearchWidgetIcon", "(Landroid/widget/ImageView;Z)V", "setSearchWidgetIcon", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "savedCoverRecipe", "createArtworkRecipeCover", "(Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/model/CoverArtworkRecipe;)V", "passPlaylistParam", "Landroid/view/View$OnClickListener;", "createPlaybackButtonClickListener", "(Z)Landroid/view/View$OnClickListener;", "handlePlaylistActionButtonClick", "regularButtons", "searchButtons", "isInSearchMode", "setPlaybackButtonsState", "(Landroid/view/View;Landroid/view/View;Z)V", "Landroid/animation/ValueAnimator;", "createPlaybackButtonCrossFadeAnimation", "(Landroid/view/View;Landroid/view/View;Z)Landroid/animation/ValueAnimator;", "isDirectlyRelatedContentSection", "(Ljava/lang/String;)Ljava/lang/Boolean;", "Le/i;", "Lo7/A;", "Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;", "Lcom/apple/android/music/collection/mediaapi/controller/b;", "getPlaylistPresenter", "()Lcom/apple/android/music/collection/mediaapi/controller/b;", "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "Landroid/os/Bundle;", "STANDARD_SWOOSH_ITEMS_COLUMN_COUNT", "I", "PROFILE_SWOOSH_ITEMS_COLUMN_COUNT", "contributors", "Ljava/lang/String;", "Lo7/E;", "playlistPageViewController", "Lo7/E;", "Lcom/apple/android/music/mediaapi/models/Playlist;", "getPlaylist", "()Lcom/apple/android/music/mediaapi/models/Playlist;", "setPlaylist", "(Lcom/apple/android/music/mediaapi/models/Playlist;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "pageData", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getPageData", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "setPageData", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "suggestedItems", "Ljava/util/List;", "getSuggestedItems$app_fuseRelease", "()Ljava/util/List;", "setSuggestedItems$app_fuseRelease", "currentlyPreviewingSuggestedItem", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Z", "setInSearchMode", "(Z)V", "hasNoSearchResults", "getHasNoSearchResults", "setHasNoSearchResults", "softKeyboardVisibleHeight", "getSoftKeyboardVisibleHeight", "()I", "setSoftKeyboardVisibleHeight", "isLoadingMoreSearchResults", "setLoadingMoreSearchResults", "isHeaderExpanded", "setHeaderExpanded", "isHeaderAnimating", "setHeaderAnimating", "isHeaderExpandRequested", "Lkotlin/Pair;", "mPendingRestorePropertiesHeader", "Lkotlin/Pair;", "Landroidx/lifecycle/MutableLiveData;", "", "headerLiveImageUrls", "Landroidx/lifecycle/MutableLiveData;", "Lcom/airbnb/epoxy/M;", "mVisibilityTracker", "Lcom/airbnb/epoxy/M;", "LY7/b;", "mMotionMgrRegistry", "LY7/b;", "isUserPlaylistAndEditable", "LNj/r0;", "recipeCoverBitmapCreationJob", "LNj/r0;", "cachedHeader", "Lcom/airbnb/epoxy/l;", "buildPassCollabEnabled", "Ljava/lang/Boolean;", "Lm7/f;", "buildPassColorScheme", "Lm7/f;", "endSpacing", "itemSpacing", "peek", "getColorScheme", "()Lm7/f;", "colorScheme", "isDarkArtwork", "getArtworkBGColor", "artworkBGColor", "getArtworkColorScheme", "artworkColorScheme", "Companion", "e", "b", "Lcom/apple/android/music/common/MainActivityViewModel;", "mainViewModel", "", "profileAttribs", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlaylistPageController extends PagedListEpoxyController<MediaEntity> implements InterfaceC1910a, InterfaceC10159j {
    public static final int $stable = 8;
    private static final String ADD_MUSIC_TARGET_ID = "addMusic";
    private static final float BLEND_MODE_ADD_THRESHOLD = 0.01f;
    private static final float BLEND_MODE_REMOVE_THRESHOLD = 0.99f;
    private static final String COVER_ARTWORK_TOKEN_START = "rt.";
    private static final String FILE_SCHEME = "file";
    private static final long HEADER_ANIMATION_DURATION = 250;
    private static final PathInterpolator HEADER_ANIMATION_INTERPOLATOR;
    public static final String HEADER_KEY = "Header";
    private static final boolean IS_STANDARD_ANIMATION_MODE;
    private static final long MAG_GLASS_ANIMATION_START_DELAY = 125;
    public static final String MEDIA_ENTITY_EMPTY_ID = "empty_entity_id";
    private static final float OVERSCROLL_OVERSHOOT_TENSION;
    private static final String REFRESH_SUGGESTED_TARGET_ID = "refreshSelectedSongs";
    private static final int STAGGERED_OVERSCROLL_END_ANIM_START_DELAY;
    private static final String SUGGESTED_LOCATION_NAME = "Suggested Songs";
    private static final String SUGGESTED_SECTION_NAME = "Suggested";
    private static final String TAG = "PlaylistPageController";
    private final int PROFILE_SWOOSH_ITEMS_COLUMN_COUNT;
    private final int STANDARD_SWOOSH_ITEMS_COLUMN_COUNT;
    private final InterfaceC10717b addMusicCallback;
    private final Bundle arguments;
    private Boolean buildPassCollabEnabled;
    private C20587f buildPassColorScheme;
    private AbstractC10432l cachedHeader;
    private final InterfaceC21058A callbacks;
    private final ActivityC18198i context;
    private final String contributors;
    private MediaEntity currentlyPreviewingSuggestedItem;
    private final int endSpacing;
    private final FloatingElementsViewModel floatingElementsViewModel;
    private boolean hasNoSearchResults;
    private final MutableLiveData<String[]> headerLiveImageUrls;
    private boolean isHeaderAnimating;
    private boolean isHeaderExpandRequested;
    private boolean isHeaderExpanded;
    private boolean isInSearchMode;
    private boolean isLoadingMoreSearchResults;
    private boolean isUserPlaylistAndEditable;
    private final int itemSpacing;
    private final C7943b mMotionMgrRegistry;
    private Pair<Long, Boolean> mPendingRestorePropertiesHeader;
    private final C10395M mVisibilityTracker;
    private MediaApiResponse pageData;
    private final int peek;
    private Playlist playlist;
    private final C21062E playlistPageViewController;
    private final C10746b playlistPresenter;
    private InterfaceC4124r0 recipeCoverBitmapCreationJob;
    private int softKeyboardVisibleHeight;
    private List<? extends MediaEntity> suggestedItems;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private static final C10719d PAGE_LIST_PLAYLIST_ITEM_DIFF_CALLBACK = new C10719d();
    private static final C10718c HEIGHT_PROPERTY = new C10718c(Integer.TYPE, "height");

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$A */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10710A extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC18198i f39668a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10710A(ActivityC18198i activityC18198i) {
            super(0);
            this.f39668a = activityC18198i;
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return this.f39668a.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$B */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC10711B implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ TextureView f39669a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ TextureViewSurfaceTextureListenerC7945d f39670b;

        public ViewOnLayoutChangeListenerC10711B(TextureView textureView, TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d) {
            this.f39669a = textureView;
            this.f39670b = textureViewSurfaceTextureListenerC7945d;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            TextureView textureView = this.f39669a;
            TextureView.SurfaceTextureListener surfaceTextureListener = textureView.getSurfaceTextureListener();
            TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = this.f39670b;
            if (surfaceTextureListener == textureViewSurfaceTextureListenerC7945d) {
                textureViewSurfaceTextureListenerC7945d.m10407f(view.getWidth(), view.getHeight());
                SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
                if (surfaceTexture != null) {
                    textureViewSurfaceTextureListenerC7945d.m10405d(surfaceTexture);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$C */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$createArtworkRecipeCover$1", m24904f = "PlaylistPageController.kt", m24905l = {3171}, m24906m = "invokeSuspend")
    public static final class C10712C extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f39671a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C18447d f39672b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC21940E2 f39673c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ PlaylistPageController f39674d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10712C(C18447d c18447d, AbstractC21940E2 abstractC21940E2, PlaylistPageController playlistPageController, Continuation<? super C10712C> continuation) {
            super(2, continuation);
            this.f39672b = c18447d;
            this.f39673c = abstractC21940E2;
            this.f39674d = playlistPageController;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10712C(this.f39672b, this.f39673c, this.f39674d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10712C) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f39671a;
            C18447d c18447d = this.f39672b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4853a0 c4853a0 = new C4853a0(c18447d.getOnBitmapGenerated());
                this.f39671a = 1;
                obj = C12947Q0.m16692v(c4853a0, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Bitmap bitmap = (Bitmap) obj;
            String unused = PlaylistPageController.TAG;
            Objects.toString(bitmap);
            AbstractC21940E2 abstractC21940E2 = this.f39673c;
            abstractC21940E2.f31017d.setVisibility(8);
            PlaylistPageController playlistPageController = this.f39674d;
            int dimensionPixelSize = playlistPageController.context.getResources().getDimensionPixelSize(R.dimen.artwork_container_size);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, dimensionPixelSize, dimensionPixelSize, false);
            C19981l.m26524f(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
            ConstraintLayout constraintLayout = abstractC21940E2.f71545Y;
            C19981l.m26523e(constraintLayout, "null cannot be cast to non-null type android.view.ViewGroup");
            Bitmap bitmapFromLayoutWithComposeView = playlistPageController.getBitmapFromLayoutWithComposeView(constraintLayout, dimensionPixelSize, dimensionPixelSize, bitmapCreateScaledBitmap);
            c18447d.f59633k.setValue(null);
            if (bitmapCreateScaledBitmap != bitmap) {
                bitmapCreateScaledBitmap.recycle();
            }
            bitmap.recycle();
            String strM30548b = C24351c0.m30548b(bitmapFromLayoutWithComposeView, playlistPageController.context, "plCover-" + System.currentTimeMillis() + ".png");
            if (strM30548b != null) {
                playlistPageController.headerLiveImageUrls.postValue(new String[]{strM30548b});
                playlistPageController.callbacks.mo27824p(strM30548b);
            }
            bitmapFromLayoutWithComposeView.recycle();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$D */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10713D implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C20765a.a f39675a;

        public C10713D(C20765a.a aVar) {
            this.f39675a = aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                AbstractC21428a abstractC21428a = this.f39675a.f67427h;
                if (abstractC21428a != null) {
                    int i10 = AbstractC21428a.f69558j;
                    abstractC21428a.mo8275a(interfaceC25604n2, 8);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$E */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10714E extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f39676a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f39677b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ View f39678c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ PlaylistPageController f39679d;

        public C10714E(PlaylistPageController playlistPageController, View view, View view2, boolean z10) {
            this.f39676a = z10;
            this.f39677b = view;
            this.f39678c = view2;
            this.f39679d = playlistPageController;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            C19981l.m26525g(animation, "animation");
            this.f39679d.setPlaybackButtonsState(this.f39677b, this.f39678c, !this.f39676a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            C19981l.m26525g(animation, "animation");
            if (this.f39676a) {
                this.f39677b.setVisibility(0);
            } else {
                this.f39678c.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$F */
    /* JADX INFO: compiled from: MusicApp */
    public static final class RunnableC10715F implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f39680a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ PlaylistPageController f39681b;

        public RunnableC10715F(PlaylistPageController playlistPageController, View view) {
            this.f39680a = view;
            this.f39681b = playlistPageController;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f39681b.centerViewInRemainingScreenSpace(this.f39680a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10716a implements InterfaceC9130B {
        public C10716a() {
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_STOP)
        public final void pauseAllMotion() {
            PlaylistPageController.this.pauseMotion();
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_DESTROY)
        public final void removeSelf() {
            String unused = PlaylistPageController.TAG;
            PlaylistPageController.this.callbacks.getViewLifecycleOwner().getLifecycle().mo12772d(this);
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_START)
        public final void restartMotionOnVisibleCards() {
            PlaylistPageController.this.restartMotion();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC10717b {
        /* JADX INFO: renamed from: k0 */
        void mo15399k0();

        void startAddMusicMode();
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10718c extends Property<View, Integer> {
        @Override // android.util.Property
        public final Integer get(View view) {
            View view2 = view;
            C19981l.m26525g(view2, "view");
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, Integer num) {
            View view2 = view;
            int iIntValue = num.intValue();
            C19981l.m26525g(view2, "view");
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = iIntValue;
            view2.setLayoutParams(layoutParams);
            view2.requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10719d extends C9444m.e<MediaEntity> {
        @Override // androidx.recyclerview.widget.C9444m.e
        /* JADX INFO: renamed from: a */
        public final boolean mo13735a(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
            MediaEntity oldItem = mediaEntity;
            MediaEntity newItem = mediaEntity2;
            C19981l.m26525g(oldItem, "oldItem");
            C19981l.m26525g(newItem, "newItem");
            oldItem.equals(newItem);
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:23:0x004e  */
        @Override // androidx.recyclerview.widget.C9444m.e
        /* JADX INFO: renamed from: b */
        public final boolean mo13736b(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
            boolean z10;
            MediaEntity oldItem = mediaEntity;
            MediaEntity newItem = mediaEntity2;
            C19981l.m26525g(oldItem, "oldItem");
            C19981l.m26525g(newItem, "newItem");
            if (C19981l.m26521c(oldItem.getId(), newItem.getId())) {
                LibraryAttributes libraryAttributes = oldItem.getLibraryAttributes();
                ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
                int positionInPlaylist = itemLibraryAttributes != null ? itemLibraryAttributes.getPositionInPlaylist() : -1;
                LibraryAttributes libraryAttributes2 = newItem.getLibraryAttributes();
                ItemLibraryAttributes itemLibraryAttributes2 = libraryAttributes2 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes2 : null;
                int positionInPlaylist2 = itemLibraryAttributes2 != null ? itemLibraryAttributes2.getPositionInPlaylist() : -1;
                if (positionInPlaylist == -1 || positionInPlaylist2 == -1 || positionInPlaylist != positionInPlaylist2) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            LibraryAttributes libraryAttributes3 = oldItem.getLibraryAttributes();
            ItemLibraryAttributes itemLibraryAttributes3 = libraryAttributes3 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes3 : null;
            if (itemLibraryAttributes3 != null) {
                itemLibraryAttributes3.getPositionInPlaylist();
            }
            LibraryAttributes libraryAttributes4 = newItem.getLibraryAttributes();
            ItemLibraryAttributes itemLibraryAttributes4 = libraryAttributes4 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes4 : null;
            if (itemLibraryAttributes4 != null) {
                itemLibraryAttributes4.getPositionInPlaylist();
            }
            return z10;
        }

        @Override // androidx.recyclerview.widget.C9444m.e
        /* JADX INFO: renamed from: c */
        public final Object mo13737c(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
            MediaEntity oldItem = mediaEntity;
            MediaEntity newItem = mediaEntity2;
            C19981l.m26525g(oldItem, "oldItem");
            C19981l.m26525g(newItem, "newItem");
            String unused = PlaylistPageController.TAG;
            newItem.toString();
            return newItem;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$e, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10721f extends C10574K {

        /* JADX INFO: renamed from: f0 */
        public final /* synthetic */ Playlist f39684f0;

        public C10721f(Playlist playlist) {
            this.f39684f0 = playlist;
        }

        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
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
            PlaylistPageController.this.createAndAssignMotionManager(videoTexture, str, this.f39684f0.getTitle());
        }

        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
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

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10722g extends C10577L {

        /* JADX INFO: renamed from: i0 */
        public final /* synthetic */ Playlist f39686i0;

        public C10722g(Playlist playlist) {
            this.f39686i0 = playlist;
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
            PlaylistPageController.this.createAndAssignMotionManager(motionView, str, this.f39686i0.getTitle());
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

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10723h implements InterfaceC10425h0<C10574K, AbstractC10432l.a> {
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
                    String unused = PlaylistPageController.TAG;
                    ((TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener).mo7364c();
                }
                if (f10 > 0.0f) {
                    TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
                    if (!textureViewSurfaceTextureListenerC7945d.mo7364c()) {
                        String unused2 = PlaylistPageController.TAG;
                        textureViewSurfaceTextureListenerC7945d.mo7363b();
                        return;
                    }
                }
                if (f10 <= 0.0f) {
                    TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d2 = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
                    if (textureViewSurfaceTextureListenerC7945d2.mo7364c()) {
                        String unused3 = PlaylistPageController.TAG;
                        textureViewSurfaceTextureListenerC7945d2.mo7362a();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10724i extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC18198i f39687a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10724i(ActivityC18198i activityC18198i) {
            super(0);
            this.f39687a = activityC18198i;
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            return this.f39687a.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10725j extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC18198i f39688a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10725j(ActivityC18198i activityC18198i) {
            super(0);
            this.f39688a = activityC18198i;
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return this.f39688a.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10726k extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC18198i f39689a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10726k(ActivityC18198i activityC18198i) {
            super(0);
            this.f39689a = activityC18198i;
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return this.f39689a.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC10727l implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C10577L f39691b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC22077M3 f39692c;

        public ViewOnLayoutChangeListenerC10727l(C10577L c10577l, AbstractC22077M3 abstractC22077M3) {
            this.f39691b = c10577l;
            this.f39692c = abstractC22077M3;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            String unused = PlaylistPageController.TAG;
            view.getHeight();
            view.setTag(R.id.original_height, Integer.valueOf(view.getHeight()));
            C10577L c10577l = this.f39691b;
            C19981l.m26522d(c10577l);
            PlaylistPageController.this.checkPendingRestoreHeader(c10577l, this.f39692c);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class RunnableC10728m implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC22077M3 f39693a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ PlaylistPageController f39694b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Integer f39695c;

        public RunnableC10728m(FlexboxLayout flexboxLayout, AbstractC22077M3 abstractC22077M3, PlaylistPageController playlistPageController, Integer num) {
            this.f39693a = abstractC22077M3;
            this.f39694b = playlistPageController;
            this.f39695c = num;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC22077M3 abstractC22077M3 = this.f39693a;
            int size = abstractC22077M3.f72192Z.getFlexLines().size();
            CustomTextView customTextView = abstractC22077M3.f72191Y;
            CustomTextView customTextView2 = abstractC22077M3.f72193a0;
            if (size != 1 || !C10746b.c.m15437h(this.f39694b.context, this.f39695c)) {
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

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC10729n implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C10574K f39697b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC22026J3 f39698c;

        public ViewOnLayoutChangeListenerC10729n(C10574K c10574k, AbstractC22026J3 abstractC22026J3) {
            this.f39697b = c10574k;
            this.f39698c = abstractC22026J3;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            String unused = PlaylistPageController.TAG;
            view.getHeight();
            view.setTag(R.id.original_height, Integer.valueOf(view.getHeight()));
            C10574K c10574k = this.f39697b;
            C19981l.m26522d(c10574k);
            PlaylistPageController.this.checkPendingRestoreHeader(c10574k, this.f39698c);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class RunnableC10730o implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC22026J3 f39699a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ PlaylistPageController f39700b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Integer f39701c;

        public RunnableC10730o(FlexboxLayout flexboxLayout, AbstractC22026J3 abstractC22026J3, PlaylistPageController playlistPageController, Integer num) {
            this.f39699a = abstractC22026J3;
            this.f39700b = playlistPageController;
            this.f39701c = num;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC22026J3 abstractC22026J3 = this.f39699a;
            int size = abstractC22026J3.f71933b0.getFlexLines().size();
            CustomTextView customTextView = abstractC22026J3.f71932a0;
            CustomTextView customTextView2 = abstractC22026J3.f71934c0;
            if (size != 1 || !C10746b.c.m15437h(this.f39700b.context, this.f39701c)) {
                customTextView2.setVisibility(8);
                if (customTextView != null) {
                    customTextView.setVisibility(8);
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

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class RunnableC10731p implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f39702a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ PlaylistPageController f39703b;

        public RunnableC10731p(PlaylistPageController playlistPageController, View view) {
            this.f39702a = view;
            this.f39703b = playlistPageController;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f39703b.centerViewInRemainingScreenSpace(this.f39702a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$r */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$animateHeader$magGlassAnimationAction$1$1$1", m24904f = "PlaylistPageController.kt", m24905l = {2657}, m24906m = "invokeSuspend")
    public static final class C10733r extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f39706a;

        public C10733r() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10733r(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C10733r) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f39706a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f39706a = 1;
                if (C4075S.m6178b(PlaylistPageController.MAG_GLASS_ANIMATION_START_DELAY, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$s */
    /* JADX INFO: compiled from: MusicApp */
    public static final class RunnableC10734s implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC22026J3 f39707a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ObjectAnimator f39708b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ValueAnimator f39709c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ObjectAnimator f39710d;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$s$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements View.OnLayoutChangeListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ObjectAnimator f39711a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ValueAnimator f39712b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ ObjectAnimator f39713c;

            public a(ObjectAnimator objectAnimator, ValueAnimator valueAnimator, ObjectAnimator objectAnimator2) {
                this.f39711a = objectAnimator;
                this.f39712b = valueAnimator;
                this.f39713c = objectAnimator2;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                view.removeOnLayoutChangeListener(this);
                this.f39711a.end();
                this.f39712b.end();
                ObjectAnimator objectAnimator = this.f39713c;
                if (objectAnimator != null) {
                    objectAnimator.end();
                }
            }
        }

        public RunnableC10734s(AbstractC22026J3 abstractC22026J3, ObjectAnimator objectAnimator, ValueAnimator valueAnimator, ObjectAnimator objectAnimator2) {
            this.f39707a = abstractC22026J3;
            this.f39708b = objectAnimator;
            this.f39709c = valueAnimator;
            this.f39710d = objectAnimator2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ConstraintLayout collectionPageHeader = this.f39707a.f71940i0;
            if (!collectionPageHeader.isInLayout() && !collectionPageHeader.isLayoutRequested()) {
                collectionPageHeader.requestLayout();
            }
            C19981l.m26524f(collectionPageHeader, "collectionPageHeader");
            collectionPageHeader.addOnLayoutChangeListener(new a(this.f39708b, this.f39709c, this.f39710d));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$u */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10736u extends Animatable2.AnimationCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AnimatedVectorDrawable f39718a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ImageView f39719b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f39720c;

        public C10736u(AnimatedVectorDrawable animatedVectorDrawable, ImageView imageView, int i10) {
            this.f39718a = animatedVectorDrawable;
            this.f39719b = imageView;
            this.f39720c = i10;
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public final void onAnimationEnd(Drawable drawable) {
            this.f39718a.unregisterAnimationCallback(this);
            this.f39719b.setImageResource(this.f39720c);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$v */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10737v extends AbstractC24314c {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C24315d f39721b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ImageView f39722c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f39723d;

        public C10737v(C24315d c24315d, ImageView imageView, int i10) {
            this.f39721b = c24315d;
            this.f39722c = imageView;
            this.f39723d = i10;
        }

        @Override // p925w5.AbstractC24314c
        /* JADX INFO: renamed from: a */
        public final void mo15404a(Drawable drawable) {
            this.f39721b.m30525c(this);
            this.f39722c.setImageResource(this.f39723d);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$w */
    /* JADX INFO: compiled from: MusicApp */
    public static final class RunnableC10738w implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC22077M3 f39724a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ObjectAnimator f39725b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ObjectAnimator f39726c;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$w$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements View.OnLayoutChangeListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ObjectAnimator f39727a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ObjectAnimator f39728b;

            public a(ObjectAnimator objectAnimator, ObjectAnimator objectAnimator2) {
                this.f39727a = objectAnimator;
                this.f39728b = objectAnimator2;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                view.removeOnLayoutChangeListener(this);
                this.f39727a.end();
                this.f39728b.end();
            }
        }

        public RunnableC10738w(AbstractC22077M3 abstractC22077M3, ObjectAnimator objectAnimator, ObjectAnimator objectAnimator2) {
            this.f39724a = abstractC22077M3;
            this.f39725b = objectAnimator;
            this.f39726c = objectAnimator2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ConstraintLayout collectionPageHeader = this.f39724a.f72199g0;
            if (!collectionPageHeader.isInLayout() && !collectionPageHeader.isLayoutRequested()) {
                collectionPageHeader.requestLayout();
            }
            C19981l.m26524f(collectionPageHeader, "collectionPageHeader");
            collectionPageHeader.addOnLayoutChangeListener(new a(this.f39725b, this.f39726c));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$y */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10740y extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC18198i f39732a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10740y(ActivityC18198i activityC18198i) {
            super(0);
            this.f39732a = activityC18198i;
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            return this.f39732a.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$z */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10741z extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC18198i f39733a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10741z(ActivityC18198i activityC18198i) {
            super(0);
            this.f39733a = activityC18198i;
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return this.f39733a.getViewModelStore();
        }
    }

    static {
        String strM25776b = C19422c.m25776b();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        boolean zEquals = strM25776b.equals(AppleMusicApplication.C10541a.m15193a().getString(R.string.setting_anim_standard));
        IS_STANDARD_ANIMATION_MODE = zEquals;
        OVERSCROLL_OVERSHOOT_TENSION = zEquals ? 0.0f : 0.9f;
        STAGGERED_OVERSCROLL_END_ANIM_START_DELAY = zEquals ? 0 : 20;
        HEADER_ANIMATION_INTERPOLATOR = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
    }

    public /* synthetic */ PlaylistPageController(ActivityC18198i activityC18198i, InterfaceC21058A interfaceC21058A, InterfaceC10717b interfaceC10717b, C10746b c10746b, FloatingElementsViewModel floatingElementsViewModel, Bundle bundle, int i10, C19976g c19976g) {
        this(activityC18198i, interfaceC21058A, interfaceC10717b, c10746b, floatingElementsViewModel, (i10 & 32) != 0 ? null : bundle);
    }

    private final void addBottomLoadingModel() {
        C10586P c10586p = new C10586P();
        c10586p.m14988p("loading_more_items_from_pages");
        add(c10586p);
    }

    private final void addExtraSection(final String key, final Relationship view, final Playlist playlist, C20591j style) {
        String title;
        SpannableString spannableString;
        Object obj;
        MediaEntity[] entities = view.getEntities();
        MediaEntity mediaEntity = entities != null ? (MediaEntity) C10075n.m14359S(entities) : null;
        boolean z10 = this.playlistPresenter.f39740b;
        view.getTitle();
        if (mediaEntity != null) {
            mediaEntity.getContentType();
        }
        boolean zShowSeeAll = showSeeAll(view);
        C10560F0 c10560f0 = new C10560F0();
        c10560f0.m14988p("extra:header:" + key);
        if (C19981l.m26521c(key, "collaborators")) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            title = AppleMusicApplication.C10541a.m15193a().getString(R.string.collaborators_see_all_title);
        } else {
            title = view.getTitle();
        }
        if (zShowSeeAll) {
            C8543t c8543t = C19876d.f64268a;
            spannableString = C19876d.a.m26342j(this.context, title);
        } else {
            spannableString = new SpannableString(title);
        }
        c10560f0.m15212O(spannableString);
        c10560f0.m15211N(false);
        Float fValueOf = Float.valueOf(style.f66811a);
        c10560f0.m14991t();
        c10560f0.f38582Q = fValueOf;
        c10560f0.m14991t();
        Integer num = style.f66814d;
        c10560f0.f38584U = num;
        int i10 = style.f66813c;
        Integer numValueOf = Integer.valueOf(i10);
        c10560f0.m14991t();
        c10560f0.f38585V = numValueOf;
        Boolean boolValueOf = Boolean.valueOf(isDarkArtwork());
        c10560f0.m14991t();
        c10560f0.f38583T = boolValueOf;
        InterfaceC10419e0 interfaceC10419e0 = zShowSeeAll ? new InterfaceC10419e0() { // from class: o7.U
            @Override // com.airbnb.epoxy.InterfaceC10419e0
            /* JADX INFO: renamed from: i */
            public final void mo222i(AbstractC10469w abstractC10469w, Object obj2, View view2, int i11) {
                PlaylistPageController playlistPageController = this;
                Relationship relationship = view;
                PlaylistPageController.addExtraSection$lambda$126$lambda$125(key, playlist, playlistPageController, relationship, (C10560F0) abstractC10469w, (AbstractC10432l.a) obj2, view2, i11);
            }
        } : null;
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
            if (mediaEntity.getContentType() == 6 || mediaEntity.getContentType() == 37 || mediaEntity.getContentType() == 52) {
                c10150a.m14685G(this.PROFILE_SWOOSH_ITEMS_COLUMN_COUNT);
            } else {
                c10150a.m14685G(this.STANDARD_SWOOSH_ITEMS_COLUMN_COUNT);
            }
        }
        c10150a.m14690L(this.peek);
        c10150a.m14689K(new Carousel.C10380b(this.endSpacing, this.context.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top), this.endSpacing, this.context.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), this.itemSpacing));
        MediaEntity[] entities2 = view.getEntities();
        c10150a.m14991t();
        c10150a.f37177L = i10;
        if (entities2 != null) {
            ArrayList arrayList = new ArrayList();
            for (MediaEntity mediaEntity2 : entities2) {
                if (mediaEntity2.getAttributes() == null) {
                    obj = null;
                } else if (mediaEntity2 instanceof SocialProfile) {
                    C10550C1 c10550c1 = new C10550C1();
                    String id2 = mediaEntity2.getId();
                    if (id2 == null) {
                        id2 = ((SocialProfile) mediaEntity2).getTitle();
                    }
                    c10550c1.m14988p(id2);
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
                    EnumC12444i0 enumC12444i0 = EnumC12444i0.CIRCLE;
                    c10550c1.m14991t();
                    c10550c1.f38524H = enumC12444i0;
                    float imageAspectRatio = mediaEntity2.getImageAspectRatio();
                    c10550c1.m14991t();
                    c10550c1.f38528T = imageAspectRatio;
                    String title2 = socialProfile.getTitle();
                    c10550c1.m14991t();
                    c10550c1.f38525L = title2;
                    String subtitle = socialProfile.getSubtitle();
                    c10550c1.m14991t();
                    c10550c1.f38526M = subtitle;
                    Boolean boolValueOf2 = Boolean.valueOf(isDarkArtwork());
                    c10550c1.m14991t();
                    c10550c1.f38529U = boolValueOf2;
                    c10550c1.m14991t();
                    c10550c1.f38530V = num;
                    C2527u c2527u = new C2527u(this, mediaEntity2);
                    c10550c1.m14991t();
                    c10550c1.f38531k = c2527u;
                    obj = c10550c1;
                } else {
                    C15603v1 c15603v1 = new C15603v1();
                    String id3 = mediaEntity2.getId();
                    if (id3 == null) {
                        id3 = mediaEntity2.getTitle();
                    }
                    c15603v1.m14988p(id3);
                    String artworkBGColor2 = mediaEntity2.getArtworkBGColor();
                    c15603v1.m14991t();
                    c15603v1.f52893H = artworkBGColor2;
                    Integer numValueOf3 = Integer.valueOf(mediaEntity2.getContentType());
                    c15603v1.m14991t();
                    c15603v1.f52899V = numValueOf3;
                    String imageUrl2 = mediaEntity2.getImageUrl();
                    c15603v1.m14991t();
                    c15603v1.f52911y = imageUrl2;
                    EnumC12444i0 enumC12444i1 = EnumC12444i0.CIRCLE;
                    c15603v1.m14991t();
                    c15603v1.f52895M = enumC12444i1;
                    float imageAspectRatio2 = mediaEntity2.getImageAspectRatio();
                    c15603v1.m14991t();
                    c15603v1.f52900W = imageAspectRatio2;
                    String title3 = mediaEntity2.getTitle();
                    c15603v1.m14991t();
                    c15603v1.f52896Q = title3;
                    boolean zIsExplicit = mediaEntity2.isExplicit();
                    c15603v1.m14991t();
                    c15603v1.f52902Y = zIsExplicit;
                    boolean zM15436g = C10746b.c.m15436g(mediaEntity2);
                    c15603v1.m14991t();
                    c15603v1.f52903Z = zM15436g;
                    String subtitle2 = mediaEntity2.getSubtitle();
                    c15603v1.m14991t();
                    c15603v1.f52897T = subtitle2;
                    Boolean boolValueOf3 = Boolean.valueOf(isDarkArtwork());
                    c15603v1.m14991t();
                    c15603v1.f52906c0 = boolValueOf3;
                    c15603v1.m14991t();
                    c15603v1.f52907d0 = num;
                    C1053l c1053l = new C1053l(this, 3, mediaEntity2);
                    c15603v1.m14991t();
                    c15603v1.f52908k = c1053l;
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
    public static final void addExtraSection$lambda$126$lambda$125(String str, Playlist playlist, PlaylistPageController playlistPageController, Relationship relationship, C10560F0 c10560f0, AbstractC10432l.a aVar, View view, int i10) {
        if (!C19981l.m26521c(str, "collaborators") || !playlist.hasValidCollaboration()) {
            C21062E c21062e = playlistPageController.playlistPageViewController;
            C19981l.m26522d(view);
            c21062e.m16103B0(relationship, view, str, null);
        } else {
            C21062E c21062e2 = playlistPageController.playlistPageViewController;
            Bundle bundleM2b = C0001b.m2b(view);
            Long persistentId = playlist.getPersistentId();
            bundleM2b.putLong("collabroom_playlist_pid", persistentId != null ? persistentId.longValue() : 0L);
            Unit unit = Unit.f64582a;
            c21062e2.m16103B0(relationship, view, str, bundleM2b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130(final PlaylistPageController playlistPageController, final MediaEntity mediaEntity, C10550C1 c10550c1, AbstractC10432l.a aVar, final int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22362cf abstractC22362cf = viewDataBinding instanceof AbstractC22362cf ? (AbstractC22362cf) viewDataBinding : null;
        if (abstractC22362cf != null) {
            ViewOnClickListenerC14680E viewOnClickListenerC14680E = new ViewOnClickListenerC14680E(playlistPageController, mediaEntity, i10, 1);
            ConstraintLayout constraintLayout = abstractC22362cf.f73775b0;
            constraintLayout.setOnClickListener(viewOnClickListenerC14680E);
            constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: o7.T
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return PlaylistPageController.m15362x782b2a8f(playlistPageController, mediaEntity, i10, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130$lambda$129$lambda$127 */
    public static final void m15361x782b2a8e(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, View view) {
        C21062E c21062e = playlistPageController.playlistPageViewController;
        C19981l.m26522d(view);
        c21062e.mo2719j(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130$lambda$129$lambda$128 */
    public static final boolean m15362x782b2a8f(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, View view) {
        C21062E c21062e = playlistPageController.playlistPageViewController;
        C19981l.m26522d(view);
        return c21062e.mo2721q(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134(final PlaylistPageController playlistPageController, final MediaEntity mediaEntity, C15603v1 c15603v1, AbstractC10432l.a aVar, final int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22088Me abstractC22088Me = viewDataBinding instanceof AbstractC22088Me ? (AbstractC22088Me) viewDataBinding : null;
        if (abstractC22088Me != null) {
            ViewOnClickListenerC18439b viewOnClickListenerC18439b = new ViewOnClickListenerC18439b(playlistPageController, mediaEntity, i10, 1);
            ConstraintLayout constraintLayout = abstractC22088Me.f72294c0;
            constraintLayout.setOnClickListener(viewOnClickListenerC18439b);
            constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: o7.n0
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return PlaylistPageController.m15364x614ab5f3(playlistPageController, mediaEntity, i10, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134$lambda$133$lambda$131 */
    public static final void m15363x614ab5f2(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, View view) {
        C21062E c21062e = playlistPageController.playlistPageViewController;
        C19981l.m26522d(view);
        c21062e.mo2719j(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134$lambda$133$lambda$132 */
    public static final boolean m15364x614ab5f3(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, View view) {
        C21062E c21062e = playlistPageController.playlistPageViewController;
        C19981l.m26522d(view);
        return c21062e.mo2721q(mediaEntity, view, i10, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addFooterModel(List<? extends AbstractC10469w<?>> models, Playlist playlist, boolean forceSquare) throws Throwable {
        Views views;
        String[] order;
        Relationship relationship;
        MediaEntity[] entities;
        Meta meta;
        Views views2;
        String[] order2;
        MediaEntity[] entities2;
        List<? extends MediaEntity> list;
        String artistName;
        Float previewProgress;
        Relationship relationship2;
        MediaEntity[] entities3;
        boolean z10 = false;
        boolean z11 = true;
        Map<String, Relationship> relationships = playlist.getRelationships();
        String strM15419c = this.playlistPresenter.m15419c((relationships == null || (relationship2 = relationships.get("tracks")) == null || (entities3 = relationship2.getEntities()) == null) ? models.size() : entities3.length, getPlaylistDurationInMillis());
        if (!models.isEmpty()) {
            C10578L0 c10578l0 = new C10578L0();
            c10578l0.m14989q("footer", C0001b.m5e("name: ", playlist.getTitle()), C0001b.m5e("id: ", playlist.getId()));
            c10578l0.m14991t();
            c10578l0.f38696x = strM15419c;
            Boolean boolValueOf = Boolean.valueOf(isDarkArtwork());
            c10578l0.m14991t();
            c10578l0.f38694k = boolValueOf;
            Integer numValueOf = Integer.valueOf(getArtworkBGColor());
            c10578l0.m14991t();
            c10578l0.f38695l = numValueOf;
            add(c10578l0);
        }
        Throwable th2 = null;
        if (this.isUserPlaylistAndEditable && (list = this.suggestedItems) != null && !list.isEmpty()) {
            C14178q1 c14178q1 = new C14178q1();
            c14178q1.m14989q("suggested Songs", C0001b.m5e("name: ", playlist.getTitle()), C0001b.m5e("id: ", playlist.getId()));
            Boolean boolValueOf2 = Boolean.valueOf(isDarkArtwork());
            c14178q1.m14991t();
            c14178q1.f49277l = boolValueOf2;
            Integer numValueOf2 = Integer.valueOf(getArtworkBGColor());
            c14178q1.m14991t();
            c14178q1.f49278x = numValueOf2;
            C2724j1 c2724j1 = new C2724j1(this);
            c14178q1.m14991t();
            c14178q1.f49276k = c2724j1;
            add(c14178q1);
            playlist.getTitle();
            List<? extends MediaEntity> list2 = this.suggestedItems;
            if (list2 != null) {
                int i10 = 0;
                for (Object obj : list2) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        C10076o.m14396z();
                        throw null;
                    }
                    MediaEntity mediaEntity = (MediaEntity) obj;
                    if (mediaEntity.getAttributes() == null) {
                        mediaEntity.getId();
                    } else {
                        C8543t c8543t = C19876d.f64268a;
                        Attributes attributes = mediaEntity.getAttributes();
                        if (attributes == null || (artistName = attributes.getArtistName()) == null) {
                            artistName = "";
                        }
                        C10589Q0 c10589q0 = new C10589Q0();
                        c10589q0.m14988p(mediaEntity.getId());
                        String title = mediaEntity.getTitle();
                        c10589q0.m14991t();
                        c10589q0.f38788L = title;
                        c10589q0.m14991t();
                        c10589q0.f38789M = artistName;
                        String imageUrl = mediaEntity.getImageUrl();
                        c10589q0.m14991t();
                        c10589q0.f38796l = imageUrl;
                        String artworkBGColor = mediaEntity.getArtworkBGColor();
                        c10589q0.m14991t();
                        c10589q0.f38797x = artworkBGColor;
                        Integer numValueOf3 = Integer.valueOf(getArtworkBGColor());
                        c10589q0.m14991t();
                        c10589q0.f38798y = numValueOf3;
                        int contentType = mediaEntity.getContentType();
                        c10589q0.m14991t();
                        c10589q0.f38790Q = contentType;
                        Boolean bool = Boolean.FALSE;
                        c10589q0.m14991t();
                        c10589q0.f38791T = bool;
                        boolean zIsExplicit = mediaEntity.isExplicit();
                        c10589q0.m14991t();
                        c10589q0.f38794W = zIsExplicit;
                        Attributes attributes2 = mediaEntity.getAttributes();
                        boolean zM26521c = attributes2 != null ? C19981l.m26521c(attributes2.getIsPreviewPlaying(), Boolean.TRUE) : false;
                        c10589q0.m14991t();
                        c10589q0.f38792U = zM26521c;
                        Attributes attributes3 = mediaEntity.getAttributes();
                        float fFloatValue = (attributes3 == null || (previewProgress = attributes3.getPreviewProgress()) == null) ? 0.0f : previewProgress.floatValue();
                        c10589q0.m14991t();
                        c10589q0.f38793V = fFloatValue;
                        PlaylistSuggestionData suggestedSongsImpressionData = this.callbacks.mo27819j().getSuggestionsDataImpressions();
                        if (suggestedSongsImpressionData != null) {
                            suggestedSongsImpressionData.addOfferedSuggestion(mediaEntity, true, false, PlaylistSuggestionData.SuggestedSongsSourceName.SUGGESTED.getTitle());
                        }
                        Boolean boolValueOf3 = Boolean.valueOf(isDarkArtwork());
                        c10589q0.m14991t();
                        c10589q0.f38787H = boolValueOf3;
                        C21116q0 c21116q0 = new C21116q0(this, mediaEntity, i10, playlist);
                        c10589q0.m14991t();
                        c10589q0.f38795k = c21116q0;
                        add(c10589q0);
                    }
                    i10 = i11;
                }
            }
            C13448p1 c13448p1 = new C13448p1();
            c13448p1.m14988p("suggestedSongsBottomBackground");
            Boolean boolValueOf4 = Boolean.valueOf(isDarkArtwork());
            c13448p1.m14991t();
            c13448p1.f46952k = boolValueOf4;
            Integer numValueOf4 = Integer.valueOf(getArtworkBGColor());
            c13448p1.m14991t();
            c13448p1.f46953l = numValueOf4;
            add(c13448p1);
        }
        Map<String, Relationship> views3 = playlist.getViews();
        if (views3 == null || views3.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Map<String, Relationship> views4 = playlist.getViews();
        if (views4 != null && views4.containsKey(this.contributors) && (meta = playlist.getMeta()) != null && (views2 = meta.getViews()) != null && (order2 = views2.getOrder()) != null && !C10075n.m14354N(order2, this.contributors)) {
            Map<String, Relationship> views5 = playlist.getViews();
            Relationship relationship3 = views5 != null ? views5.get(this.contributors) : null;
            if (relationship3 != null && (entities2 = relationship3.getEntities()) != null && entities2.length != 0) {
                arrayList.add(new Pair(this.contributors, relationship3));
            }
        }
        Meta meta2 = playlist.getMeta();
        if (meta2 != null && (views = meta2.getViews()) != null && (order = views.getOrder()) != null) {
            for (String str : order) {
                Map<String, Relationship> views6 = playlist.getViews();
                if (views6 != null && (relationship = views6.get(str)) != null && (entities = relationship.getEntities()) != null && entities.length != 0) {
                    arrayList.add(new Pair(str, relationship));
                }
            }
        }
        int i12 = 0;
        for (Object obj2 : arrayList) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                Throwable th3 = th2;
                C10076o.m14396z();
                throw th3;
            }
            Pair pair = (Pair) obj2;
            String str2 = (String) pair.component1();
            Relationship relationship4 = (Relationship) pair.component2();
            ActivityC18198i activityC18198i = this.context;
            boolean z12 = this.playlistPresenter.f39740b;
            int artworkBGColor2 = getArtworkBGColor();
            Integer numValueOf5 = Integer.valueOf(artworkBGColor2);
            boolean z13 = (!z12 && i12 == 0) ? z11 : z10;
            Object obj3 = z12 ? th2 : Boolean.FALSE;
            float dimension = z13 ? activityC18198i.getResources().getDimension(R.dimen.default_padding) : activityC18198i.getResources().getDimension(R.dimen.smaller_margin_0);
            Boolean bool2 = Boolean.FALSE;
            int iM19332l = C19981l.m26521c(obj3, bool2) ? C15493F.m19332l(0.04f, artworkBGColor2, -16777216) : 0;
            Integer num = numValueOf5;
            if (!C19981l.m26521c(obj3, Boolean.TRUE)) {
                num = numValueOf5;
                if (!C19981l.m26521c(obj3, bool2)) {
                    if (obj3 != null) {
                        throw new C8537n();
                    }
                    num = th2;
                }
            }
            C20591j c20591j = new C20591j(dimension, z13, iM19332l, num);
            if (z13) {
                C10570I1 c10570i1 = new C10570I1();
                c10570i1.m14988p("relatedContentSpacer");
                float dimension2 = this.context.getResources().getDimension(R.dimen.margin_26);
                c10570i1.m14991t();
                c10570i1.f38633k = dimension2;
                add(c10570i1);
            }
            addExtraSection(str2, relationship4, playlist, c20591j);
            if (i12 == C10076o.m14389s(arrayList)) {
                this.floatingElementsViewModel.setContainerBottomGradientOverlayColor(iM19332l);
            }
            th2 = th2;
            i12 = i13;
            z10 = false;
            z11 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addFooterModel$lambda$111$lambda$110(PlaylistPageController playlistPageController, C14178q1 c14178q1, AbstractC10432l.a aVar, int i10) {
        TintableImageView tintableImageView;
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22591pe abstractC22591pe = viewDataBinding instanceof AbstractC22591pe ? (AbstractC22591pe) viewDataBinding : null;
        if (abstractC22591pe == null || (tintableImageView = abstractC22591pe.f74930a0) == null) {
            return;
        }
        tintableImageView.setOnClickListener(new ViewOnClickListenerC11017r(playlistPageController, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addFooterModel$lambda$111$lambda$110$lambda$109$lambda$108(PlaylistPageController playlistPageController, View view) {
        playlistPageController.addMusicCallback.mo15399k0();
        ActivityC18198i activityC18198i = playlistPageController.context;
        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
        ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
        ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.REFRESH;
        ArrayList arrayList = new ArrayList();
        arrayList.add(EnumC13331b.m16914e(REFRESH_SUGGESTED_TARGET_ID, 0, clickTargetType.getTargetName(), null));
        arrayList.add(EnumC13331b.m16914e(REFRESH_SUGGESTED_TARGET_ID, 1, "Shelf", SUGGESTED_LOCATION_NAME));
        EnumC13331b.m16921t(activityC18198i, clickTargetType, clickActionType, REFRESH_SUGGESTED_TARGET_ID, null, arrayList, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addFooterModel$lambda$118$lambda$117$lambda$116(final PlaylistPageController playlistPageController, final MediaEntity mediaEntity, final int i10, final Playlist playlist, C10589Q0 c10589q0, AbstractC10432l.a aVar, final int i11) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        final AbstractC22153Qb abstractC22153Qb = viewDataBinding instanceof AbstractC22153Qb ? (AbstractC22153Qb) viewDataBinding : null;
        if (abstractC22153Qb != null) {
            abstractC22153Qb.f72635Z.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o7.o0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    AbstractC22153Qb abstractC22153Qb2 = abstractC22153Qb;
                    PlaylistPageController.m15365x2c70ed4e(this.f68676a, mediaEntity, i10, playlist, abstractC22153Qb2, compoundButton, z10);
                }
            });
            View.OnLongClickListener onLongClickListener = new View.OnLongClickListener() { // from class: o7.p0
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return PlaylistPageController.m15366x2c70ed4f(playlistPageController, mediaEntity, i11, view);
                }
            };
            View view = abstractC22153Qb.f31017d;
            view.setOnLongClickListener(onLongClickListener);
            view.setOnClickListener(new ViewOnClickListenerC12136h0(playlistPageController, 1, mediaEntity));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addFooterModel$lambda$118$lambda$117$lambda$116$lambda$115$lambda$112 */
    public static final void m15365x2c70ed4e(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, Playlist playlist, AbstractC22153Qb abstractC22153Qb, CompoundButton compoundButton, boolean z10) {
        C19981l.m26525g(compoundButton, "<unused var>");
        if (z10) {
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
                abstractC22153Qb.f72635Z.setChecked(false);
                playlistPageController.postError();
            } else {
                playlistPageController.callbacks.mo27815f(mediaEntity, i10);
                EnumC13331b.m16911R(playlistPageController.context, MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null), SUGGESTED_SECTION_NAME, ClickEvent.ClickActionType.ADD, playlist.getId());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addFooterModel$lambda$118$lambda$117$lambda$116$lambda$115$lambda$113 */
    public static final boolean m15366x2c70ed4f(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, View view) {
        C21062E c21062e = playlistPageController.playlistPageViewController;
        C19981l.m26522d(view);
        return c21062e.mo2721q(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addFooterModel$lambda$118$lambda$117$lambda$116$lambda$115$lambda$114 */
    public static final void m15367x2c70ed50(PlaylistPageController playlistPageController, MediaEntity mediaEntity, View view) {
        MediaEntity mediaEntity2;
        Attributes attributes;
        Attributes attributes2;
        if (!C19981l.m26521c(playlistPageController.currentlyPreviewingSuggestedItem, mediaEntity)) {
            MediaEntity mediaEntity3 = playlistPageController.currentlyPreviewingSuggestedItem;
            if (((mediaEntity3 == null || (attributes2 = mediaEntity3.getAttributes()) == null) ? false : C19981l.m26521c(attributes2.getIsPreviewPlaying(), Boolean.TRUE)) && (mediaEntity2 = playlistPageController.currentlyPreviewingSuggestedItem) != null && (attributes = mediaEntity2.getAttributes()) != null) {
                attributes.setPreviewPlaying(Boolean.FALSE);
            }
        }
        playlistPageController.callbacks.mo27820k(mediaEntity);
        ActivityC18198i activityC18198i = playlistPageController.context;
        CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
        Attributes attributes3 = mediaEntity.getAttributes();
        EnumC13331b.m16911R(activityC18198i, collectionItemView$default, SUGGESTED_SECTION_NAME, attributes3 != null ? C19981l.m26521c(attributes3.getIsPreviewPlaying(), Boolean.TRUE) : false ? ClickEvent.ClickActionType.PREVIEW : ClickEvent.ClickActionType.PAUSE, null);
        playlistPageController.currentlyPreviewingSuggestedItem = mediaEntity;
        playlistPageController.requestModelBuild();
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:150:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:174:0x0464  */
    /* JADX WARN: Code duplicated, block: B:211:0x0520  */
    private final AbstractC10432l addHeaderModel(final Playlist playlist) {
        String strM19428k;
        boolean z10;
        String strM25363q;
        boolean z11;
        boolean z12;
        String strM15413k;
        Relationship relationship;
        MediaEntity[] entities;
        Artwork artworkM15411i;
        boolean z13;
        Relationship relationship2;
        MediaEntity[] entities2;
        String[] imageTraits;
        Relationship relationship3;
        MediaEntity[] entities3;
        String name;
        if (this.playlistPresenter.f39740b) {
            C13446p c13446p = new C13446p();
            c13446p.m14988p("Header");
            Attributes attributes = playlist.getAttributes();
            String string = (attributes == null || (name = attributes.getName()) == null) ? null : Html.fromHtml(name, 63, null, null).toString();
            c13446p.m14991t();
            c13446p.f46941H = string;
            Boolean bool = Boolean.TRUE;
            c13446p.m14991t();
            c13446p.f46945T = bool;
            Attributes attributes2 = playlist.getAttributes();
            String curatorName = attributes2 != null ? attributes2.getCuratorName() : null;
            c13446p.m14991t();
            c13446p.f46942L = curatorName;
            this.playlistPresenter.getClass();
            String strM15413k2 = C10746b.m15413k(playlist, true);
            this.playlistPresenter.getClass();
            String strM15412j = C10746b.m15412j(playlist, true);
            MutableLiveData<String[]> mutableLiveData = this.headerLiveImageUrls;
            c13446p.m14991t();
            c13446p.f46948x = mutableLiveData;
            CollectionItemView collectionItemView = playlist.toCollectionItemView(null, false);
            if (strM15413k2 != null) {
                this.headerLiveImageUrls.postValue(new String[]{strM15413k2});
                Unit unit = Unit.f64582a;
            } else {
                if (playlist.getPersistentId() != null && collectionItemView != null) {
                    EnumC11551N.INSTANCE.m15830w(new DelegatingCollectionItemView(collectionItemView, this.headerLiveImageUrls, true));
                    Unit unit2 = Unit.f64582a;
                }
                Unit unit3 = Unit.f64582a;
            }
            Integer numValueOf = strM15412j != null ? Integer.valueOf(C15493F.m19335o(strM15412j)) : null;
            c13446p.m14991t();
            c13446p.f46949y = numValueOf;
            Map<String, Relationship> relationships = playlist.getRelationships();
            int length = (relationships == null || (relationship3 = relationships.get("tracks")) == null || (entities3 = relationship3.getEntities()) == null) ? 0 : entities3.length;
            String quantityString = this.context.getResources().getQuantityString(R.plurals.song_number, length, Integer.valueOf(length));
            c13446p.m14991t();
            c13446p.f46944Q = quantityString;
            Set<String> selectedItemIds = this.callbacks.mo27819j().getSelectedItemIds();
            boolean z14 = this.callbacks.mo27819j().getIsContainerSelected() || length == this.callbacks.mo27819j().getFilteredOutItemCount() + (selectedItemIds != null ? selectedItemIds.size() : 0);
            c13446p.m14991t();
            c13446p.f46943M = z14;
            InterfaceC10411b0<C13446p, AbstractC10432l.a> interfaceC10411b0 = new InterfaceC10411b0() { // from class: o7.X
                @Override // com.airbnb.epoxy.InterfaceC10411b0
                public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
                    PlaylistPageController.addHeaderModel$lambda$10$lambda$9(this.f68600a, playlist, (C13446p) abstractC10469w, (AbstractC10432l.a) obj, i10);
                }
            };
            c13446p.m14991t();
            c13446p.f46946k = interfaceC10411b0;
            add(c13446p);
            return null;
        }
        Attributes attributes3 = playlist.getAttributes();
        Integer audioTraits = attributes3 != null ? attributes3.getAudioTraits() : null;
        boolean zM15427o = this.playlistPresenter.m15427o(playlist);
        Map<ArtworkVariantType, String> allArtworkTokens = playlist.getAllArtworkTokens();
        playlist.toString();
        Objects.toString(allArtworkTokens);
        String str = "";
        if (zM15427o) {
            this.playlistPresenter.getClass();
            EditorialVideo editorialVideoM15410g = C10746b.m15410g(playlist, false);
            boolean zM25821c = C19465u0.m25821c();
            ArtworkVariantType artworkVariantTypeM15420d = this.playlistPresenter.m15420d(playlist);
            String strM15422f = this.playlistPresenter.m15422f(playlist);
            String strM15421e = this.playlistPresenter.m15421e(playlist, ArtworkVariantType.PORTRAIT, editorialVideoM15410g, false);
            int iMo27126b = getArtworkColorScheme().mo27126b();
            byte[] bArr = C19958b.f64575a;
            String hexString = Integer.toHexString(iMo27126b);
            C19981l.m26524f(hexString, "toHexString(this)");
            if (!zM25821c || editorialVideoM15410g == null || (artworkM15411i = editorialVideoM15410g.getPreviewFrame()) == null) {
                this.playlistPresenter.getClass();
                artworkM15411i = C10746b.m15411i(playlist);
            }
            Boolean boolValueOf = (artworkM15411i == null || (imageTraits = artworkM15411i.getImageTraits()) == null) ? null : Boolean.valueOf(C10075n.m14354N(imageTraits, Artwork.ImageTrait.HAS_TITLE));
            String motionAssetUrl = getMotionAssetUrl(artworkVariantTypeM15420d, strM15422f, editorialVideoM15410g, zM25821c);
            int iM15424l = this.playlistPresenter.m15424l(playlist, editorialVideoM15410g, artworkM15411i, strM15421e, motionAssetUrl, getArtworkColorScheme().m27128d());
            C10722g c10722g = new C10722g(playlist);
            c10722g.m14988p("Header");
            ActivityC18198i activityC18198i = this.context;
            MutableLiveData<Integer> liveStatusBarHeight = addHeaderModel$lambda$28$lambda$11(new C9163d0(C19965G.f64588a.mo26494b(MainActivityViewModel.class), new C10725j(activityC18198i), new C10724i(activityC18198i), new C10726k(activityC18198i))).getLiveStatusBarHeight();
            c10722g.m14991t();
            c10722g.f38673L = liveStatusBarHeight;
            String title = playlist.getTitle();
            c10722g.m14991t();
            c10722g.f38676T = title;
            boolean zM15436g = C10746b.c.m15436g(playlist);
            c10722g.m14991t();
            c10722g.f38687e0 = zM15436g;
            Attributes attributes4 = playlist.getAttributes();
            String curatorName2 = attributes4 != null ? attributes4.getCuratorName() : null;
            c10722g.m14991t();
            c10722g.f38677U = curatorName2;
            C10746b c10746b = this.playlistPresenter;
            Attributes attributes5 = playlist.getAttributes();
            String lastModifiedDate = attributes5 != null ? attributes5.getLastModifiedDate() : null;
            c10746b.getClass();
            if (lastModifiedDate != null && !C1708A.m2860Q(lastModifiedDate)) {
                try {
                    int i10 = C15501J.f52517b;
                    Date dateFrom = Date.from(Instant.parse(lastModifiedDate));
                    C19981l.m26522d(dateFrom);
                    String strM19428k2 = C15564i.m19428k(c10746b.f39739a, dateFrom);
                    if (strM19428k2 != null) {
                        str = strM19428k2;
                    }
                } catch (DateTimeParseException unused) {
                }
            }
            if (!C1708A.m2860Q(str)) {
                c10722g.m14991t();
                c10722g.f38678V = str;
            }
            c10722g.m14991t();
            c10722g.f38680X = audioTraits;
            Boolean boolValueOf2 = Boolean.valueOf(this.playlistPresenter.f39740b);
            c10722g.m14991t();
            c10722g.f38681Y = boolValueOf2;
            Map<String, Relationship> relationships2 = playlist.getRelationships();
            Integer numValueOf2 = (relationships2 == null || (relationship2 = relationships2.get("tracks")) == null || (entities2 = relationship2.getEntities()) == null) ? null : Integer.valueOf(entities2.length);
            Set<String> selectedItemIds2 = this.callbacks.mo27819j().getSelectedItemIds();
            int size = selectedItemIds2 != null ? selectedItemIds2.size() : 0;
            int filteredOutItemCount = this.callbacks.mo27819j().getFilteredOutItemCount();
            if (this.playlistPresenter.f39740b) {
                int i11 = filteredOutItemCount + size;
                if (numValueOf2 != null && i11 == numValueOf2.intValue()) {
                    z13 = true;
                } else {
                    z13 = false;
                }
            } else {
                z13 = false;
            }
            c10722g.m14991t();
            c10722g.f38682Z = z13;
            String notes = getNotes();
            c10722g.m14991t();
            c10722g.f38679W = notes;
            C20587f colorScheme = this.isInSearchMode ? getColorScheme() : getArtworkColorScheme();
            Integer numValueOf3 = Integer.valueOf(colorScheme.mo27126b());
            c10722g.m14991t();
            c10722g.f38685c0 = numValueOf3;
            boolean zM27128d = colorScheme.m27128d();
            c10722g.m14991t();
            c10722g.f38683a0 = zM27128d;
            Integer numValueOf4 = Integer.valueOf(C15493F.m19335o(hexString));
            c10722g.m14991t();
            c10722g.f38686d0 = numValueOf4;
            boolean zM26521c = C19981l.m26521c(boolValueOf, Boolean.TRUE);
            c10722g.m14991t();
            c10722g.f38684b0 = zM26521c;
            MutableLiveData<String[]> mutableLiveData2 = this.headerLiveImageUrls;
            c10722g.m14991t();
            c10722g.f38672H = mutableLiveData2;
            if (strM15421e != null) {
                this.headerLiveImageUrls.postValue(new String[]{strM15421e});
                Unit unit4 = Unit.f64582a;
            }
            Integer numValueOf5 = Integer.valueOf(iM15424l);
            c10722g.m14991t();
            c10722g.f38688f0 = numValueOf5;
            Integer numValueOf6 = Integer.valueOf(playlist.getContentType());
            c10722g.m14991t();
            c10722g.f38675Q = numValueOf6;
            String str2 = (motionAssetUrl == null || motionAssetUrl.length() == 0) ? null : motionAssetUrl;
            c10722g.m14991t();
            c10722g.f38674M = str2;
            if (this.isInSearchMode) {
                c10722g.m14991t();
                c10722g.f38689g0 = null;
            } else {
                C11148b actionButtonState = this.callbacks.mo27819j().getActionButtonState(playlist);
                c10722g.m14991t();
                c10722g.f38689g0 = actionButtonState;
            }
            C3636o c3636o = new C3636o(playlist, this, audioTraits);
            c10722g.m14991t();
            c10722g.f38690k = c3636o;
            C1903d c1903d = new C1903d(4);
            c10722g.m14991t();
            c10722g.f38691l = c1903d;
            C2533x c2533x = new C2533x();
            c10722g.m14991t();
            c10722g.f38693y = c2533x;
            C2248v c2248v = new C2248v(this, 10);
            c10722g.m14991t();
            c10722g.f38692x = c2248v;
            add(c10722g);
            return c10722g;
        }
        if ((this.cachedHeader instanceof C10577L) && !playlist.isUserCreatedPlaylist()) {
            AbstractC10432l abstractC10432l = this.cachedHeader;
            add(abstractC10432l);
            return abstractC10432l;
        }
        C10721f c10721f = new C10721f(playlist);
        c10721f.m14988p("Header");
        String title2 = playlist.getTitle();
        c10721f.m14991t();
        c10721f.f38646Q = title2;
        boolean zM15436g2 = C10746b.c.m15436g(playlist);
        c10721f.m14991t();
        c10721f.f38654a0 = zM15436g2;
        String subtitle = getSubtitle();
        c10721f.m14991t();
        c10721f.f38647T = subtitle;
        if (hasCollabData()) {
            Map<String, Relationship> views = playlist.getViews();
            List<C8544u<String, String, String>> profileImageAttributes = getProfileImageAttributes(views != null ? views.get("collaborators") : null);
            c10721f.m14991t();
            c10721f.f38653Z = profileImageAttributes;
        }
        C10746b c10746b2 = this.playlistPresenter;
        Attributes attributes6 = playlist.getAttributes();
        String lastModifiedDate2 = attributes6 != null ? attributes6.getLastModifiedDate() : null;
        c10746b2.getClass();
        if (lastModifiedDate2 == null || C1708A.m2860Q(lastModifiedDate2)) {
            strM19428k = "";
        } else {
            try {
                int i12 = C15501J.f52517b;
                Date dateFrom2 = Date.from(Instant.parse(lastModifiedDate2));
                C19981l.m26522d(dateFrom2);
                strM19428k = C15564i.m19428k(c10746b2.f39739a, dateFrom2);
                if (strM19428k == null) {
                    strM19428k = "";
                }
            } catch (DateTimeParseException unused2) {
            }
        }
        if (!C1708A.m2860Q(strM19428k)) {
            c10721f.m14991t();
            c10721f.f38648U = strM19428k;
        }
        c10721f.m14991t();
        c10721f.f38652Y = audioTraits;
        Boolean boolValueOf3 = Boolean.valueOf(this.playlistPresenter.f39740b);
        c10721f.m14991t();
        c10721f.f38650W = boolValueOf3;
        Map<String, Relationship> relationships3 = playlist.getRelationships();
        Integer numValueOf7 = (relationships3 == null || (relationship = relationships3.get("tracks")) == null || (entities = relationship.getEntities()) == null) ? null : Integer.valueOf(entities.length);
        Set<String> selectedItemIds3 = this.callbacks.mo27819j().getSelectedItemIds();
        int size2 = selectedItemIds3 != null ? selectedItemIds3.size() : 0;
        if (this.playlistPresenter.f39740b) {
            int filteredOutItemCount2 = this.callbacks.mo27819j().getFilteredOutItemCount() + size2;
            if (numValueOf7 != null && filteredOutItemCount2 == numValueOf7.intValue()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        c10721f.m14991t();
        c10721f.f38651X = z10;
        String notes2 = getNotes();
        c10721f.m14991t();
        c10721f.f38649V = notes2;
        this.playlistPresenter.getClass();
        EditorialVideo editorialVideoM15410g2 = C10746b.m15410g(playlist, true);
        ArtworkVariantType artworkVariantTypeM15423h = this.playlistPresenter.m15423h(playlist);
        final String strM15422f2 = this.playlistPresenter.m15422f(playlist);
        boolean zM25821c2 = C19465u0.m25821c();
        String motionAssetUrl2 = getMotionAssetUrl(artworkVariantTypeM15423h, strM15422f2, editorialVideoM15410g2, zM25821c2);
        Long persistentId = playlist.getPersistentId();
        String strM15823q = EnumC11551N.m15823q(persistentId != null ? persistentId.longValue() : 0L, strM15422f2, artworkVariantTypeM15423h);
        Long persistentId2 = playlist.getPersistentId();
        long jLongValue = persistentId2 != null ? persistentId2.longValue() : 0L;
        boolean zMo27164g = C18089d.m24080a().mo27164g(this.context);
        LibraryAttributes libraryAttributes = playlist.getLibraryAttributes();
        final boolean z15 = libraryAttributes != null && libraryAttributes.getIsDownloaded() && !zMo27164g && C19116a.m25331i(jLongValue);
        if (z15) {
            strM25363q = C19116a.m25328f(jLongValue);
        } else {
            strM25363q = strM15823q != null ? EnumC19125j.INSTANCE.m25363q(strM15823q) : null;
        }
        playlist.toString();
        Objects.toString(artworkVariantTypeM15423h);
        if (strM15422f2 != 0) {
            Uri uri = Uri.parse(strM15422f2);
            uri.getScheme();
            z12 = uri.getScheme() == null;
            if (C19981l.m26521c(uri.getScheme(), FILE_SCHEME)) {
                String path = uri.getPath();
                if (new File(path != null ? path : "").exists()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
        } else {
            z11 = false;
            z12 = false;
        }
        if (z11) {
            strM15413k = strM15422f2;
        } else if (z12 && !z15) {
            strM15413k = null;
        } else if (z15 && strM25363q != null && strM25363q.length() != 0) {
            strM15413k = strM25363q;
        } else if (!zM25821c2 || editorialVideoM15410g2 == null || (strM15413k = editorialVideoM15410g2.getPreviewFrameImageUrl()) == null) {
            this.playlistPresenter.getClass();
            strM15413k = C10746b.m15413k(playlist, true);
        }
        boolean zIsDarkArtwork = isDarkArtwork();
        c10721f.m14991t();
        c10721f.f38655b0 = zIsDarkArtwork;
        Integer numValueOf8 = Integer.valueOf(getColorScheme().f66802j);
        c10721f.m14991t();
        c10721f.f38657d0 = numValueOf8;
        MutableLiveData<String[]> mutableLiveData3 = this.headerLiveImageUrls;
        c10721f.m14991t();
        c10721f.f38661y = mutableLiveData3;
        CollectionItemView collectionItemView2 = playlist.toCollectionItemView(null, false);
        if (strM15413k != null) {
            this.headerLiveImageUrls.postValue(new String[]{strM15413k});
            Unit unit5 = Unit.f64582a;
        } else {
            if (playlist.getPersistentId() != null) {
                LibraryAttributes libraryAttributes2 = playlist.getLibraryAttributes();
                PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes2 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes2 : null;
                CoverArtworkRecipe coverArtworkRecipe = playlistLibraryAttributes != null ? playlistLibraryAttributes.getCoverArtworkRecipe() : null;
                String version = coverArtworkRecipe != null ? coverArtworkRecipe.getVersion() : null;
                ColorInfo colorInfo = coverArtworkRecipe != null ? coverArtworkRecipe.getColorInfo() : null;
                if (version == null || colorInfo != null || version.equals("0.0")) {
                    InterfaceC4124r0 interfaceC4124r0 = this.recipeCoverBitmapCreationJob;
                    if ((interfaceC4124r0 == null || !interfaceC4124r0.isActive()) && strM15422f2 == 0 && version != null && !version.equals("0.0")) {
                        createArtworkRecipeCover(playlist, coverArtworkRecipe);
                    }
                    Unit unit6 = Unit.f64582a;
                } else {
                    createArtworkRecipeCover$default(this, playlist, null, 2, null);
                    Unit unit7 = Unit.f64582a;
                }
            }
            Unit unit8 = Unit.f64582a;
        }
        Integer numValueOf9 = Integer.valueOf(getArtworkBGColor());
        c10721f.m14991t();
        c10721f.f38643H = numValueOf9;
        c10721f.m14991t();
        c10721f.f38644L = motionAssetUrl2;
        if (this.isInSearchMode) {
            c10721f.m14991t();
            c10721f.f38656c0 = null;
        } else {
            C11148b actionButtonState2 = this.callbacks.mo27819j().getActionButtonState(playlist);
            c10721f.m14991t();
            c10721f.f38656c0 = actionButtonState2;
        }
        Integer numValueOf10 = Integer.valueOf(new C22245W2().mo16509b(collectionItemView2));
        c10721f.m14991t();
        c10721f.f38645M = numValueOf10;
        final Integer num = audioTraits;
        InterfaceC10411b0<C10574K, AbstractC10432l.a> interfaceC10411b1 = new InterfaceC10411b0() { // from class: o7.Y
            @Override // com.airbnb.epoxy.InterfaceC10411b0
            public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i13) {
                PlaylistPageController playlistPageController = this.f68602a;
                Playlist playlist2 = playlist;
                boolean z16 = z15;
                Integer num2 = num;
                PlaylistPageController.addHeaderModel$lambda$53$lambda$50(playlistPageController, strM15422f2, playlist2, z16, num2, (C10574K) abstractC10469w, (AbstractC10432l.a) obj, i13);
            }
        };
        c10721f.m14991t();
        c10721f.f38658k = interfaceC10411b1;
        C2044B0 c2044b0 = new C2044B0();
        c10721f.m14991t();
        c10721f.f38659l = c2044b0;
        C10723h c10723h = new C10723h();
        c10721f.m14991t();
        c10721f.f38660x = c10723h;
        add(c10721f);
        return c10721f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$10$lambda$9(PlaylistPageController playlistPageController, Playlist playlist, C13446p c13446p, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22543n0 abstractC22543n0 = viewDataBinding instanceof AbstractC22543n0 ? (AbstractC22543n0) viewDataBinding : null;
        if (abstractC22543n0 != null) {
            abstractC22543n0.mo11685g0(playlistPageController.callbacks.getViewLifecycleOwner());
            abstractC22543n0.f74718c0.setOnCheckedChangeListener(new C14102m(playlistPageController, playlist, 1));
            abstractC22543n0.f74714Y.setClipToOutline(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$10$lambda$9$lambda$8$lambda$7(PlaylistPageController playlistPageController, Playlist playlist, CompoundButton compoundButton, boolean z10) {
        C19981l.m26525g(compoundButton, "<unused var>");
        if (z10) {
            InterfaceC21058A interfaceC21058A = playlistPageController.callbacks;
            MediaApiResponse mediaApiResponse = playlistPageController.pageData;
            C19981l.m26522d(mediaApiResponse);
            interfaceC21058A.mo27816g(mediaApiResponse, playlist);
        } else {
            InterfaceC21058A interfaceC21058A2 = playlistPageController.callbacks;
            MediaApiResponse mediaApiResponse2 = playlistPageController.pageData;
            C19981l.m26522d(mediaApiResponse2);
            interfaceC21058A2.mo27822n(mediaApiResponse2, playlist);
        }
        playlistPageController.callbacks.mo27819j().setContainerSelected(z10);
    }

    private static final MainActivityViewModel addHeaderModel$lambda$28$lambda$11(InterfaceC8534k<MainActivityViewModel> interfaceC8534k) {
        return interfaceC8534k.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$28$lambda$22(final PlaylistPageController playlistPageController, final Playlist playlist, Integer num, C10577L c10577l, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22077M3 abstractC22077M3 = viewDataBinding instanceof AbstractC22077M3 ? (AbstractC22077M3) viewDataBinding : null;
        if (abstractC22077M3 != null) {
            C10746b c10746b = playlistPageController.playlistPresenter;
            ArtworkVariantType artworkVariantType = ArtworkVariantType.PORTRAIT;
            MutableLiveData<String[]> mutableLiveData = playlistPageController.headerLiveImageUrls;
            c10746b.getClass();
            C10746b.m15415r(playlist, artworkVariantType, mutableLiveData);
            ConstraintLayout constraintLayout = abstractC22077M3.f72199g0;
            if (constraintLayout.getTag(R.id.original_height) == null) {
                constraintLayout.addOnLayoutChangeListener(playlistPageController.new ViewOnLayoutChangeListenerC10727l(c10577l, abstractC22077M3));
            } else {
                C19981l.m26522d(c10577l);
                playlistPageController.checkPendingRestoreHeader(c10577l, abstractC22077M3);
            }
            if (playlistPageController.pageData != null) {
                abstractC22077M3.f72208p0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o7.r0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                        PlaylistPageController.addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$14(this.f68699a, playlist, compoundButton, z10);
                    }
                });
            }
            abstractC22077M3.f72194b0.setOnClickListener(new ViewOnClickListenerC11397s(playlistPageController, 2, playlist));
            abstractC22077M3.f72196d0.setOnClickListener(new ViewOnClickListenerC11797e(playlistPageController, 2, playlist));
            View.OnClickListener onClickListenerCreatePlaybackButtonClickListener = playlistPageController.createPlaybackButtonClickListener(false);
            View.OnClickListener onClickListenerCreatePlaybackButtonClickListener2 = playlistPageController.createPlaybackButtonClickListener(true);
            AbstractC22544n1 abstractC22544n1 = abstractC22077M3.f72206n0;
            View view = abstractC22544n1.f74730Z.f31017d;
            AbstractC22646t1 abstractC22646t1 = abstractC22077M3.f72207o0;
            Iterator it = C10076o.m14390t(view, abstractC22646t1.f75211Z.f31017d).iterator();
            while (it.hasNext()) {
                ((View) it.next()).setOnClickListener(onClickListenerCreatePlaybackButtonClickListener2);
            }
            Iterator it2 = C10076o.m14390t(abstractC22544n1.f74731a0.f31017d, abstractC22646t1.f75213b0.f31017d).iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).setOnClickListener(onClickListenerCreatePlaybackButtonClickListener);
            }
            abstractC22544n1.f74728X.f31017d.setOnClickListener(new ViewOnClickListenerC10672c(playlistPageController, 2));
            View view2 = abstractC22544n1.f31017d;
            C19981l.m26524f(view2, "getRoot(...)");
            View view3 = abstractC22646t1.f31017d;
            C19981l.m26524f(view3, "getRoot(...)");
            playlistPageController.setPlaybackButtonsState(view2, view3, playlistPageController.isInSearchMode);
            abstractC22077M3.mo11685g0(playlistPageController.callbacks.getViewLifecycleOwner());
            TextureView motionView = abstractC22077M3.f72205m0;
            C19981l.m26524f(motionView, "motionView");
            playlistPageController.startCatalogHeaderMotionIfNeeded(motionView, abstractC22077M3.f72211s0, playlist.getTitle());
            FlexboxLayout captionAndAudioBadgesFlexbox = abstractC22077M3.f72192Z;
            C19981l.m26524f(captionAndAudioBadgesFlexbox, "captionAndAudioBadgesFlexbox");
            ViewTreeObserverOnPreDrawListenerC24898t.m31047a(captionAndAudioBadgesFlexbox, new RunnableC10728m(captionAndAudioBadgesFlexbox, abstractC22077M3, playlistPageController, num));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$14(PlaylistPageController playlistPageController, Playlist playlist, CompoundButton compoundButton, boolean z10) {
        C19981l.m26525g(compoundButton, "<unused var>");
        if (z10) {
            InterfaceC21058A interfaceC21058A = playlistPageController.callbacks;
            MediaApiResponse mediaApiResponse = playlistPageController.pageData;
            C19981l.m26522d(mediaApiResponse);
            interfaceC21058A.mo27816g(mediaApiResponse, playlist);
            return;
        }
        InterfaceC21058A interfaceC21058A2 = playlistPageController.callbacks;
        MediaApiResponse mediaApiResponse2 = playlistPageController.pageData;
        C19981l.m26522d(mediaApiResponse2);
        interfaceC21058A2.mo27822n(mediaApiResponse2, playlist);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$15(PlaylistPageController playlistPageController, Playlist playlist, View view) {
        C21062E c21062e = playlistPageController.playlistPageViewController;
        C19981l.m26522d(view);
        c21062e.mo2716A(playlist, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$16(PlaylistPageController playlistPageController, Playlist playlist, View view) {
        if (view.getAlpha() == 1.0f) {
            C21062E c21062e = playlistPageController.playlistPageViewController;
            Attributes attributes = playlist.getAttributes();
            c21062e.m27834N0(attributes != null ? attributes.getName() : null, playlistPageController.getNotes());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$28$lambda$24(C10577L c10577l, AbstractC10432l.a aVar) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22077M3 abstractC22077M3 = viewDataBinding instanceof AbstractC22077M3 ? (AbstractC22077M3) viewDataBinding : null;
        if (abstractC22077M3 != null) {
            abstractC22077M3.f72193a0.setVisibility(0);
            abstractC22077M3.f72191Y.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$28$lambda$26(C10577L c10577l, AbstractC10432l.a aVar, float f10, float f11, int i10, int i11) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22077M3 abstractC22077M3 = viewDataBinding instanceof AbstractC22077M3 ? (AbstractC22077M3) viewDataBinding : null;
        if (abstractC22077M3 != null) {
            TextureView.SurfaceTextureListener surfaceTextureListener = abstractC22077M3.f72205m0.getSurfaceTextureListener();
            Objects.toString(surfaceTextureListener);
            if (abstractC22077M3.f72211s0 == null || !(surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d)) {
                return;
            }
            if (f11 == 100.0f || f11 == 0.0f) {
                ((TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener).mo7364c();
            }
            if (f10 > 0.0f) {
                TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
                if (!textureViewSurfaceTextureListenerC7945d.mo7364c()) {
                    textureViewSurfaceTextureListenerC7945d.mo7363b();
                    return;
                }
            }
            if (f10 <= 0.0f) {
                TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d2 = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
                if (textureViewSurfaceTextureListenerC7945d2.mo7364c()) {
                    textureViewSurfaceTextureListenerC7945d2.mo7362a();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$28$lambda$27(PlaylistPageController playlistPageController, C10577L c10577l, AbstractC10432l.a aVar, int i10) {
        if (i10 == 0) {
            playlistPageController.floatingElementsViewModel.setTopGradientVisible(false);
        } else {
            if (i10 != 1) {
                return;
            }
            playlistPageController.floatingElementsViewModel.setTopGradientVisible(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$53$lambda$50(final PlaylistPageController playlistPageController, String str, final Playlist playlist, boolean z10, Integer num, C10574K c10574k, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22026J3 abstractC22026J3 = viewDataBinding instanceof AbstractC22026J3 ? (AbstractC22026J3) viewDataBinding : null;
        if (abstractC22026J3 != null) {
            View view = abstractC22026J3.f71929X;
            if (view != null) {
                view.setVisibility(playlistPageController.isInSearchMode ? 4 : 0);
            }
            ConstraintLayout constraintLayout = abstractC22026J3.f71940i0;
            if (constraintLayout.getTag(R.id.original_height) == null) {
                constraintLayout.addOnLayoutChangeListener(playlistPageController.new ViewOnLayoutChangeListenerC10729n(c10574k, abstractC22026J3));
            } else {
                C19981l.m26522d(c10574k);
                playlistPageController.checkPendingRestoreHeader(c10574k, abstractC22026J3);
            }
            Map<ArtworkVariantType, String> allArtworkTokens = playlist.getAllArtworkTokens();
            playlist.getImageUrl();
            Objects.toString(allArtworkTokens);
            if (!z10) {
                if (playlistPageController.context.getResources().getBoolean(R.bool.is_tablet) && playlist.isUserCreatedPlaylist()) {
                    playlistPageController.loadUserPlaylistArtworkForTablet(playlist, str);
                } else {
                    playlistPageController.populateNonUberArtwork(playlist, str, ArtworkVariantType.DEFAULT);
                }
            }
            if (playlistPageController.pageData != null) {
                abstractC22026J3.f71945n0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o7.P
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                        PlaylistPageController.addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$40(this.f68583a, playlist, compoundButton, z11);
                    }
                });
            }
            if (!playlistPageController.context.getResources().getBoolean(R.bool.isNewUIForNewPlaylistsOnly)) {
                abstractC22026J3.f71938g0.setOnClickListener(new View.OnClickListener(playlistPageController) { // from class: o7.Q

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ PlaylistPageController f68586b;

                    {
                        this.f68586b = playlistPageController;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        PlaylistPageController.addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$41(playlist, this.f68586b, view2);
                    }
                });
            }
            abstractC22026J3.f71935d0.setOnClickListener(new ViewOnClickListenerC11657b(playlistPageController, 1, playlist));
            abstractC22026J3.f71937f0.setOnClickListener(new ViewOnClickListenerC11659c(playlistPageController, 1, playlist));
            View.OnClickListener onClickListenerCreatePlaybackButtonClickListener = playlistPageController.createPlaybackButtonClickListener(false);
            View.OnClickListener onClickListenerCreatePlaybackButtonClickListener2 = playlistPageController.createPlaybackButtonClickListener(true);
            AbstractC22544n1 abstractC22544n1 = abstractC22026J3.f71943l0;
            View view2 = abstractC22544n1.f74730Z.f31017d;
            AbstractC22646t1 abstractC22646t1 = abstractC22026J3.f71944m0;
            Iterator it = C10076o.m14390t(view2, abstractC22646t1.f75211Z.f31017d).iterator();
            while (it.hasNext()) {
                ((View) it.next()).setOnClickListener(onClickListenerCreatePlaybackButtonClickListener2);
            }
            Iterator it2 = C10076o.m14390t(abstractC22544n1.f74731a0.f31017d, abstractC22646t1.f75213b0.f31017d).iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).setOnClickListener(onClickListenerCreatePlaybackButtonClickListener);
            }
            abstractC22544n1.f74728X.f31017d.setOnClickListener(new View.OnClickListener() { // from class: o7.S
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    this.f68587a.handlePlaylistActionButtonClick();
                }
            });
            View view3 = abstractC22544n1.f31017d;
            C19981l.m26524f(view3, "getRoot(...)");
            View view4 = abstractC22646t1.f31017d;
            C19981l.m26524f(view4, "getRoot(...)");
            playlistPageController.setPlaybackButtonsState(view3, view4, playlistPageController.isInSearchMode);
            abstractC22026J3.mo11685g0(playlistPageController.callbacks.getViewLifecycleOwner());
            TextureView videoTexture = abstractC22026J3.f71947p0;
            C19981l.m26524f(videoTexture, "videoTexture");
            playlistPageController.startCatalogHeaderMotionIfNeeded(videoTexture, abstractC22026J3.f71950s0, playlist.getTitle());
            abstractC22026J3.f31017d.findViewById(R.id.social_badges_container).setOnClickListener(new ViewOnClickListenerC11157k(playlistPageController, 2, playlist));
            FlexboxLayout captionAndAudioBadgesFlexbox = abstractC22026J3.f71933b0;
            C19981l.m26524f(captionAndAudioBadgesFlexbox, "captionAndAudioBadgesFlexbox");
            ViewTreeObserverOnPreDrawListenerC24898t.m31047a(captionAndAudioBadgesFlexbox, new RunnableC10730o(captionAndAudioBadgesFlexbox, abstractC22026J3, playlistPageController, num));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$40(PlaylistPageController playlistPageController, Playlist playlist, CompoundButton compoundButton, boolean z10) {
        C19981l.m26525g(compoundButton, "<unused var>");
        if (z10) {
            InterfaceC21058A interfaceC21058A = playlistPageController.callbacks;
            MediaApiResponse mediaApiResponse = playlistPageController.pageData;
            C19981l.m26522d(mediaApiResponse);
            interfaceC21058A.mo27816g(mediaApiResponse, playlist);
            return;
        }
        InterfaceC21058A interfaceC21058A2 = playlistPageController.callbacks;
        MediaApiResponse mediaApiResponse2 = playlistPageController.pageData;
        C19981l.m26522d(mediaApiResponse2);
        interfaceC21058A2.mo27822n(mediaApiResponse2, playlist);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x002b  */
    public static final void addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$41(Playlist playlist, PlaylistPageController playlistPageController, View view) {
        boolean z10;
        Relationship relationship;
        MediaEntity[] entities;
        LibraryAttributes libraryAttributes = playlist.getLibraryAttributes();
        C19981l.m26523e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
        if (((PlaylistLibraryAttributes) libraryAttributes).getIsCollaborative()) {
            LibraryAttributes libraryAttributes2 = playlist.getLibraryAttributes();
            C19981l.m26523e(libraryAttributes2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
            if (((PlaylistLibraryAttributes) libraryAttributes2).getContainerCollaboratorStatus() == EnumC0244a.Host.m508a()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = true;
        }
        LibraryAttributes libraryAttributes3 = playlist.getLibraryAttributes();
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes3 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes3 : null;
        if (playlistLibraryAttributes != null && playlistLibraryAttributes.getIsEditable() && z10) {
            Map<String, Relationship> relationships = playlist.getRelationships();
            MediaEntity mediaEntity = (relationships == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) C10075n.m14363W(0, entities);
            C21062E c21062e = playlistPageController.playlistPageViewController;
            C19981l.m26522d(view);
            String[] value = playlistPageController.headerLiveImageUrls.getValue();
            c21062e.getClass();
            Bundle bundle = new Bundle();
            bundle.putInt("launchMode", 1);
            Long persistentId = playlist.getPersistentId();
            bundle.putLong("intent_key_edit_playlist_item_id", persistentId != null ? persistentId.longValue() : 0L);
            bundle.putStringArray("artworks_url", value);
            bundle.putString("artwork_url", playlist.getImageUrl());
            ExtensionsKt.m19305k(bundle, EnumC15594w0.COVER_ONLY);
            LibraryAttributes libraryAttributes4 = playlist.getLibraryAttributes();
            C19981l.m26523e(libraryAttributes4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
            bundle.putBoolean("intent_key_edit_title", !((PlaylistLibraryAttributes) libraryAttributes4).getCanRemoveItems());
            bundle.putString("playlists_edit_title", playlist.getTitle());
            bundle.putSerializable("mediaentity_item", mediaEntity);
            bundle.putString("artwork_background_color", mediaEntity != null ? mediaEntity.getArtworkBGColor() : null);
            C3671p.m5699p(C4360Q.m6690a(view), bundle.getInt("intent_destination_id", R.id.destination_none), bundle, null, null, 12);
            EnumC13331b.m16923v(view.getContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "editCover", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$42(PlaylistPageController playlistPageController, Playlist playlist, View view) {
        C21062E c21062e = playlistPageController.playlistPageViewController;
        C19981l.m26522d(view);
        c21062e.mo2716A(playlist, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$43(PlaylistPageController playlistPageController, Playlist playlist, View view) {
        if (view.getAlpha() == 1.0f) {
            C21062E c21062e = playlistPageController.playlistPageViewController;
            Attributes attributes = playlist.getAttributes();
            c21062e.m27834N0(attributes != null ? attributes.getName() : null, playlistPageController.getNotes());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$47(PlaylistPageController playlistPageController, Playlist playlist, View view) {
        C21062E c21062e = playlistPageController.playlistPageViewController;
        C19981l.m26522d(view);
        c21062e.mo2716A(playlist, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$53$lambda$52(C10574K c10574k, AbstractC10432l.a aVar) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22026J3 abstractC22026J3 = viewDataBinding instanceof AbstractC22026J3 ? (AbstractC22026J3) viewDataBinding : null;
        if (abstractC22026J3 != null) {
            View view = abstractC22026J3.f71929X;
            if (view != null) {
                view.setVisibility(0);
            }
            abstractC22026J3.f71934c0.setVisibility(0);
            CustomTextView customTextView = abstractC22026J3.f71932a0;
            if (customTextView != null) {
                customTextView.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addModels$lambda$1$lambda$0(PlaylistPageController playlistPageController, C10552D0 c10552d0, AbstractC10432l.a aVar, View view, int i10) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
            playlistPageController.postError();
            return;
        }
        playlistPageController.addMusicCallback.startAddMusicMode();
        ActivityC18198i activityC18198i = playlistPageController.context;
        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
        EnumC13331b.m16921t(activityC18198i, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, ADD_MUSIC_TARGET_ID, null, null, null);
    }

    private final void addNoSearchResultsModel() {
        C10588Q c10588q = new C10588Q();
        c10588q.m14988p("playlist_no_search_results");
        String string = this.context.getString(R.string.search_no_result_title);
        c10588q.m14991t();
        c10588q.f38785x = string;
        int i10 = this.softKeyboardVisibleHeight;
        c10588q.m14991t();
        c10588q.f38786y = i10;
        Boolean boolValueOf = Boolean.valueOf(isDarkArtwork());
        c10588q.m14991t();
        c10588q.f38782H = boolValueOf;
        C1602w c1602w = new C1602w(this, 9);
        c10588q.m14991t();
        c10588q.f38783k = c1602w;
        C2446B c2446b = new C2446B();
        c10588q.m14991t();
        c10588q.f38784l = c2446b;
        add(c10588q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addNoSearchResultsModel$lambda$102$lambda$101(C10588Q c10588q, AbstractC10432l.a aVar) {
        View view;
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22698w2 abstractC22698w2 = viewDataBinding instanceof AbstractC22698w2 ? (AbstractC22698w2) viewDataBinding : null;
        if (abstractC22698w2 == null || (view = abstractC22698w2.f31017d) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = -1;
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addNoSearchResultsModel$lambda$102$lambda$99(PlaylistPageController playlistPageController, C10588Q c10588q, AbstractC10432l.a aVar, int i10) {
        View view;
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22698w2 abstractC22698w2 = viewDataBinding instanceof AbstractC22698w2 ? (AbstractC22698w2) viewDataBinding : null;
        if (abstractC22698w2 == null || (view = abstractC22698w2.f31017d) == null) {
            return;
        }
        ViewTreeObserverOnPreDrawListenerC24898t.m31047a(view, new RunnableC10731p(playlistPageController, view));
    }

    private final AbstractC10469w<?> addTrackModel(final MediaEntity item, final int pos) {
        Float downloadProgress;
        boolean zM19437t;
        Long durationInMillis;
        Float previewProgress;
        Boolean boolIsPreviewPlaying;
        Boolean boolIsPlaying;
        String artistName;
        String name;
        InterfaceC9131C viewLifecycleOwner = this.callbacks.getViewLifecycleOwner();
        C21861e c21861e = new C21861e(item);
        c21861e.f37199l = viewLifecycleOwner;
        c21861e.m14988p(item.getId() + pos);
        Integer numValueOf = null;
        if (shouldShowTrackPosition()) {
            LibraryAttributes libraryAttributes = item.getLibraryAttributes();
            ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
            Integer numValueOf2 = itemLibraryAttributes != null ? Integer.valueOf(itemLibraryAttributes.getPositionInPlaylist()) : null;
            if (this.isInSearchMode) {
                if (numValueOf2 == null || numValueOf2.intValue() <= 0) {
                    int searchItemPos = this.callbacks.getSearchItemPos(item) + 1;
                    c21861e.m14991t();
                    c21861e.f71148H = searchItemPos;
                } else {
                    int iIntValue = numValueOf2.intValue();
                    c21861e.m14991t();
                    c21861e.f71148H = iIntValue;
                }
            } else if (numValueOf2 == null || numValueOf2.intValue() <= 0) {
                c21861e.m14991t();
                c21861e.f71148H = pos + 1;
            } else {
                int iIntValue2 = numValueOf2.intValue();
                c21861e.m14991t();
                c21861e.f71148H = iIntValue2;
            }
        }
        Attributes attributes = item.getAttributes();
        if (attributes != null && (name = attributes.getName()) != null) {
            c21861e.m14991t();
            c21861e.f71150M = name;
        }
        Attributes attributes2 = item.getAttributes();
        if (attributes2 != null && (artistName = attributes2.getArtistName()) != null) {
            c21861e.m14991t();
            c21861e.f71151Q = artistName;
        }
        Attributes attributes3 = item.getAttributes();
        String contentRating = attributes3 != null ? attributes3.getContentRating() : null;
        boolean z10 = contentRating == null || contentRating.length() == 0;
        c21861e.m14991t();
        c21861e.f71154V = !z10;
        Attributes attributes4 = item.getAttributes();
        if (attributes4 != null && (boolIsPlaying = attributes4.getIsPlaying()) != null) {
            boolean zBooleanValue = boolIsPlaying.booleanValue();
            c21861e.m14991t();
            c21861e.f71153U = zBooleanValue;
        }
        Attributes attributes5 = item.getAttributes();
        if (attributes5 != null && (boolIsPreviewPlaying = attributes5.getIsPreviewPlaying()) != null) {
            boolean zBooleanValue2 = boolIsPreviewPlaying.booleanValue();
            c21861e.m14991t();
            c21861e.f71162d0 = zBooleanValue2;
        }
        Attributes attributes6 = item.getAttributes();
        if (attributes6 != null && (previewProgress = attributes6.getPreviewProgress()) != null) {
            float fFloatValue = previewProgress.floatValue();
            c21861e.m14991t();
            c21861e.f71163e0 = fFloatValue;
        }
        boolean z11 = this.playlistPresenter.f39740b;
        c21861e.m14991t();
        c21861e.f71155W = z11;
        boolean zIsItemAvailable = isItemAvailable(item);
        c21861e.m14991t();
        c21861e.f71157Y = zIsItemAvailable;
        boolean zM15436g = C10746b.c.m15436g(item);
        c21861e.m14991t();
        c21861e.f71164f0 = zM15436g;
        Attributes attributes7 = item.getAttributes();
        if (attributes7 != null && (durationInMillis = attributes7.getDurationInMillis()) != null) {
            String strM15433d = C10746b.c.m15433d(durationInMillis.longValue());
            c21861e.m14991t();
            c21861e.f71152T = strM15433d;
        }
        boolean zM26521c = C19981l.m26521c(this.callbacks.isItemInSession(item), Boolean.TRUE);
        c21861e.m14991t();
        c21861e.f71156X = zM26521c;
        if (!item.isAvailable()) {
            c21861e.m28550R(100);
        } else if (item.getLibraryAttributes() != null) {
            LibraryAttributes libraryAttributes2 = item.getLibraryAttributes();
            Integer numValueOf3 = libraryAttributes2 != null ? Integer.valueOf(libraryAttributes2.getActionButtonState()) : null;
            if ((numValueOf3 != null && numValueOf3.intValue() == 4) || (numValueOf3 != null && numValueOf3.intValue() == 2)) {
                LibraryAttributes libraryAttributes3 = item.getLibraryAttributes();
                if (libraryAttributes3 != null) {
                    numValueOf = Integer.valueOf(libraryAttributes3.getActionButtonState());
                }
            } else {
                C12357a.f44236a.getClass();
                numValueOf = Integer.valueOf(C12357a.m16313i(item));
            }
            c21861e.m28550R(numValueOf != null ? numValueOf.intValue() : 0);
        } else {
            c21861e.m28550R(0);
        }
        LibraryAttributes libraryAttributes4 = item.getLibraryAttributes();
        if (libraryAttributes4 == null || !libraryAttributes4.getIsDownloaded()) {
            Attributes attributes8 = item.getAttributes();
            if (attributes8 != null && (downloadProgress = attributes8.getDownloadProgress()) != null) {
                float fFloatValue2 = downloadProgress.floatValue();
                c21861e.m14991t();
                c21861e.f71161c0 = fFloatValue2;
            }
        } else {
            Attributes attributes9 = item.getAttributes();
            if (attributes9 != null) {
                attributes9.setDownloadProgress(Float.valueOf(0.0f));
            }
        }
        Object objMo27819j = this.callbacks.mo27819j();
        C19981l.m26523e(objMo27819j, "null cannot be cast to non-null type com.apple.android.music.common.BaseViewModel");
        boolean z12 = !((BaseViewModel) objMo27819j).getHasNetworkConnection();
        c21861e.m14991t();
        c21861e.f71159a0 = z12;
        Boolean bool = this.buildPassCollabEnabled;
        if (bool != null) {
            zM19437t = bool.booleanValue();
        } else {
            zM19437t = C15564i.m19437t();
            this.buildPassCollabEnabled = Boolean.valueOf(zM19437t);
        }
        boolean z13 = zM19437t && mediaEntityHasCollabAttributes(item) && !this.playlistPresenter.f39740b;
        c21861e.m14991t();
        c21861e.f71165g0 = z13;
        C20587f colorScheme = this.buildPassColorScheme;
        if (colorScheme == null) {
            colorScheme = getColorScheme();
            this.buildPassColorScheme = colorScheme;
        }
        c21861e.m14991t();
        c21861e.f71158Z = colorScheme;
        if (this.playlist != null) {
            InterfaceC10419e0 interfaceC10419e0 = new InterfaceC10419e0() { // from class: o7.Z
                @Override // com.airbnb.epoxy.InterfaceC10419e0
                /* JADX INFO: renamed from: i */
                public final void mo222i(AbstractC10469w abstractC10469w, Object obj, View view, int i10) {
                    PlaylistPageController.addTrackModel$lambda$91$lambda$84(this, item, pos, (C21861e) abstractC10469w, (AbstractC21860d.a) obj, view, i10);
                }
            };
            c21861e.m14991t();
            c21861e.f71166h0 = new ViewOnClickListenerC10448q0(interfaceC10419e0);
            C2635T1 c2635t1 = new C2635T1(this, item, pos);
            c21861e.m14991t();
            c21861e.f71167i0 = new ViewOnClickListenerC10448q0(c2635t1);
            InterfaceC10419e0 interfaceC10419e1 = new InterfaceC10419e0() { // from class: o7.a0
                @Override // com.airbnb.epoxy.InterfaceC10419e0
                /* JADX INFO: renamed from: i */
                public final void mo222i(AbstractC10469w abstractC10469w, Object obj, View view, int i10) {
                    PlaylistPageController.addTrackModel$lambda$91$lambda$86(this, item, pos, (C21861e) abstractC10469w, (AbstractC21860d.a) obj, view, i10);
                }
            };
            c21861e.m14991t();
            c21861e.f71168j0 = new ViewOnClickListenerC10448q0(interfaceC10419e1);
            InterfaceC10419e0 interfaceC10419e2 = new InterfaceC10419e0() { // from class: o7.b0
                @Override // com.airbnb.epoxy.InterfaceC10419e0
                /* JADX INFO: renamed from: i */
                public final void mo222i(AbstractC10469w abstractC10469w, Object obj, View view, int i10) {
                    PlaylistPageController playlistPageController = this;
                    MediaEntity mediaEntity = item;
                    PlaylistPageController.addTrackModel$lambda$91$lambda$87(pos, playlistPageController, mediaEntity, (C21861e) abstractC10469w, (AbstractC21860d.a) obj, view, i10);
                }
            };
            c21861e.m14991t();
            c21861e.f71169k0 = new ViewOnClickListenerC10448q0(interfaceC10419e2);
            InterfaceC10411b0<C21861e, AbstractC21860d.a> interfaceC10411b0 = new InterfaceC10411b0() { // from class: o7.c0
                @Override // com.airbnb.epoxy.InterfaceC10411b0
                public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
                    PlaylistPageController.addTrackModel$lambda$91$lambda$90(this, item, pos, (C21861e) abstractC10469w, (AbstractC21860d.a) obj, i10);
                }
            };
            c21861e.m14991t();
            c21861e.f71195m0 = interfaceC10411b0;
        }
        return c21861e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTrackModel$lambda$91$lambda$84(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, C21861e c21861e, AbstractC21860d.a aVar, View view, int i11) {
        int i12;
        MediaEntity mediaEntity2;
        Attributes attributes;
        Attributes attributes2;
        boolean zM26521c = false;
        if (playlistPageController.playlistPresenter.f39740b) {
            if (!C19981l.m26521c(playlistPageController.currentlyPreviewingSuggestedItem, mediaEntity)) {
                MediaEntity mediaEntity3 = playlistPageController.currentlyPreviewingSuggestedItem;
                if (mediaEntity3 != null && (attributes2 = mediaEntity3.getAttributes()) != null) {
                    zM26521c = C19981l.m26521c(attributes2.getIsPreviewPlaying(), Boolean.TRUE);
                }
                if (zM26521c && (mediaEntity2 = playlistPageController.currentlyPreviewingSuggestedItem) != null && (attributes = mediaEntity2.getAttributes()) != null) {
                    attributes.setPreviewPlaying(Boolean.FALSE);
                }
            }
            playlistPageController.callbacks.mo27820k(mediaEntity);
            playlistPageController.currentlyPreviewingSuggestedItem = mediaEntity;
            return;
        }
        int playlistItemIndex = playlistPageController.getPlaylistItemIndex(mediaEntity);
        List<MediaEntity> searchResultItems = playlistPageController.callbacks.getSearchResultItems();
        if (searchResultItems != null) {
            searchResultItems.size();
        }
        if (playlistPageController.isInSearchMode) {
            List<MediaEntity> list = searchResultItems;
            if (!(list == null || list.isEmpty()) && (i12 = i11 - 1) < searchResultItems.size()) {
                C21528a c21528a = new C21528a((MediaEntity[]) searchResultItems.toArray(new MediaEntity[0]), playlistPageController.arguments, playlistPageController.playlist);
                C13606L0.m17249x(c21528a, c21528a.getItemAtIndex(i12), playlistPageController.context, null, new android.util.Pair[0], 24);
                return;
            }
        }
        C21062E c21062e = playlistPageController.playlistPageViewController;
        Playlist playlist = playlistPageController.playlist;
        C19981l.m26522d(playlist);
        C19981l.m26522d(view);
        c21062e.m27832L0(playlist, mediaEntity, view, playlistItemIndex, playlistPageController.arguments);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addTrackModel$lambda$91$lambda$85(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, C21861e c21861e, AbstractC21860d.a aVar, View view, int i11) {
        playlistPageController.getPlaylistItemIndex(mediaEntity);
        C21062E c21062e = playlistPageController.playlistPageViewController;
        Playlist playlist = playlistPageController.playlist;
        C19981l.m26522d(playlist);
        C19981l.m26522d(view);
        return c21062e.m27833M0(playlist, mediaEntity, view, i11 - 1, playlistPageController.arguments);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTrackModel$lambda$91$lambda$86(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, C21861e c21861e, AbstractC21860d.a aVar, View view, int i11) {
        playlistPageController.getPlaylistItemIndex(mediaEntity);
        C21062E c21062e = playlistPageController.playlistPageViewController;
        Playlist playlist = playlistPageController.playlist;
        C19981l.m26522d(playlist);
        C19981l.m26522d(view);
        c21062e.m27833M0(playlist, mediaEntity, view, i11 - 1, playlistPageController.arguments);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTrackModel$lambda$91$lambda$87(int i10, PlaylistPageController playlistPageController, MediaEntity item, C21861e c21861e, AbstractC21860d.a aVar, View view, int i11) {
        C21062E c21062e = playlistPageController.playlistPageViewController;
        Playlist playlist = playlistPageController.playlist;
        C19981l.m26522d(playlist);
        c21062e.getClass();
        C19981l.m26525g(item, "item");
        ReactionsFragment reactionsFragment = new ReactionsFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("mediaentity_item", item);
        Long persistentId = playlist.getPersistentId();
        bundle.putLong("medialibrary_pid", persistentId != null ? persistentId.longValue() : 0L);
        reactionsFragment.setArguments(bundle);
        reactionsFragment.show(c21062e.m16066I().m12337M(), Association.REACTIONS_ASSOCIATION_KEY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTrackModel$lambda$91$lambda$90(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, C21861e c21861e, AbstractC21860d.a aVar, int i11) {
        aVar.m28547i().setOnClickListener(new ViewOnClickListenerC14740w(1));
        aVar.m28542d().setOnCheckedChangeListener(new C14741x(i10, playlistPageController, mediaEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTrackModel$lambda$91$lambda$90$lambda$89(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, CompoundButton compoundButton, boolean z10) {
        C19981l.m26525g(compoundButton, "<unused var>");
        if (z10) {
            InterfaceC21058A interfaceC21058A = playlistPageController.callbacks;
            Playlist playlist = playlistPageController.playlist;
            C19981l.m26522d(playlist);
            interfaceC21058A.mo27823o(mediaEntity, playlist, i10);
            return;
        }
        InterfaceC21058A interfaceC21058A2 = playlistPageController.callbacks;
        Playlist playlist2 = playlistPageController.playlist;
        C19981l.m26522d(playlist2);
        interfaceC21058A2.mo27811a(mediaEntity, playlist2, i10);
    }

    public static /* synthetic */ Animator animateHeader$default(PlaylistPageController playlistPageController, boolean z10, long j10, ViewDataBinding viewDataBinding, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = HEADER_ANIMATION_DURATION;
        }
        if ((i10 & 4) != 0) {
            viewDataBinding = null;
        }
        return playlistPageController.animateHeader(z10, j10, viewDataBinding);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object animateHeader$lambda$159(C19964F c19964f, boolean z10, final PlaylistPageController playlistPageController, final boolean z11) {
        final ImageView imageView;
        View view = (View) c19964f.f64587a;
        if (view == null || (imageView = (ImageView) view.findViewById(R.id.icon_search)) == null) {
            return null;
        }
        if (!z10) {
            return C4101g.m6221c(C0911a.m1575g(playlistPageController.callbacks.getViewLifecycleOwner()), null, null, new C10733r(2, null), 3).mo6129G(new InterfaceC21233l() { // from class: o7.d0
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj) {
                    return PlaylistPageController.animateHeader$lambda$159$lambda$158$lambda$157(this.f68631a, imageView, z11, (Throwable) obj);
                }
            });
        }
        playlistPageController.setSearchWidgetIcon(imageView, z11);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit animateHeader$lambda$159$lambda$158$lambda$157(PlaylistPageController playlistPageController, ImageView imageView, boolean z10, Throwable th2) {
        playlistPageController.animateSearchWidgetIcon(imageView, z10);
        return Unit.f64582a;
    }

    private final Animator animateNonUberHeader(boolean isExpand, AbstractC22026J3 binding, long animDuration) {
        ValueAnimator valueAnimatorCreatePlaybackButtonCrossFadeAnimation;
        ObjectAnimator objectAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfInt;
        float dimension = this.context.getResources().getDimension(R.dimen.search_filter_margin_bottom);
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.default_padding);
        int i10 = dimensionPixelSize * 2;
        View view = binding.f71943l0.f31017d;
        C19981l.m26522d(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int i11 = marginLayoutParams != null ? marginLayoutParams.topMargin : 0;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        int iMax = Math.max(i10, i11 + (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0));
        AbstractC22544n1 abstractC22544n1 = binding.f71943l0;
        int height = (abstractC22544n1.f31017d.getHeight() + iMax) - C22829a.m29134b(dimension);
        int i12 = 1;
        final View[] viewArr = {binding.f71929X, binding.f71930Y, binding.f71942k0, binding.f71939h0, binding.f71946o0.f31017d, binding.f71935d0, binding.f71933b0, binding.f71937f0};
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        View view2 = abstractC22544n1.f31017d;
        View view3 = binding.f71941j0;
        ConstraintLayout constraintLayout = binding.f71940i0;
        AbstractC22646t1 abstractC22646t1 = binding.f71944m0;
        if (isExpand) {
            C10718c c10718c = HEIGHT_PROPERTY;
            Object tag = constraintLayout.getTag(R.id.original_height);
            C19981l.m26523e(tag, "null cannot be cast to non-null type kotlin.Int");
            objectAnimatorOfInt = ObjectAnimator.ofInt(constraintLayout, c10718c, height, ((Integer) tag).intValue());
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o7.e0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PlaylistPageController.animateNonUberHeader$lambda$163(viewArr, valueAnimator);
                }
            });
            Property property = View.TRANSLATION_Y;
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, 0.0f);
            valueAnimatorOfFloat = ObjectAnimator.ofFloat(abstractC22646t1.f31017d, (Property<View, Float>) property, 0.0f);
            if (valueAnimatorOfFloat == null) {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.0f);
                C19981l.m26524f(valueAnimatorOfFloat, "ofFloat(...)");
            }
            C19981l.m26524f(view2, "getRoot(...)");
            View view4 = abstractC22646t1.f31017d;
            C19981l.m26524f(view4, "getRoot(...)");
            valueAnimatorCreatePlaybackButtonCrossFadeAnimation = createPlaybackButtonCrossFadeAnimation(view2, view4, true);
            objectAnimatorOfFloat = view3 != null ? ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f) : null;
        } else {
            ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(constraintLayout, HEIGHT_PROPERTY, constraintLayout.getHeight(), height);
            valueAnimatorOfFloat2.addUpdateListener(new C1676d(viewArr, i12));
            float f10 = dimensionPixelSize - dimension;
            float y10 = view2.getY();
            Property property2 = View.Y;
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property2, y10, f10);
            ValueAnimator valueAnimatorOfFloat3 = ObjectAnimator.ofFloat(abstractC22646t1.f31017d, (Property<View, Float>) property2, y10, f10);
            if (valueAnimatorOfFloat3 == null) {
                valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 0.0f);
                C19981l.m26524f(valueAnimatorOfFloat3, "ofFloat(...)");
            }
            C19981l.m26524f(view2, "getRoot(...)");
            View view5 = abstractC22646t1.f31017d;
            C19981l.m26524f(view5, "getRoot(...)");
            valueAnimatorCreatePlaybackButtonCrossFadeAnimation = createPlaybackButtonCrossFadeAnimation(view2, view5, false);
            objectAnimatorOfFloat = view3 != null ? ObjectAnimator.ofFloat(view3, (Property<View, Float>) property2, view3.getY(), height - view3.getHeight()) : null;
            valueAnimatorOfFloat = valueAnimatorOfFloat3;
            objectAnimatorOfFloat2 = objectAnimatorOfFloat3;
            objectAnimatorOfInt = objectAnimatorOfInt2;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet.Builder builderWith = animatorSet.play(objectAnimatorOfInt).with(valueAnimatorOfFloat2).with(objectAnimatorOfFloat2).with(valueAnimatorOfFloat).with(valueAnimatorCreatePlaybackButtonCrossFadeAnimation);
        if (objectAnimatorOfFloat != null) {
            builderWith.with(objectAnimatorOfFloat);
        }
        if (!isExpand) {
            animatorSet.addListener(new C10735t(binding, objectAnimatorOfFloat2, valueAnimatorOfFloat, objectAnimatorOfFloat));
        }
        animatorSet.setDuration(animDuration);
        animatorSet.setInterpolator(HEADER_ANIMATION_INTERPOLATOR);
        this.isHeaderAnimating = true;
        animatorSet.start();
        return animatorSet;
    }

    public static /* synthetic */ Animator animateNonUberHeader$default(PlaylistPageController playlistPageController, boolean z10, AbstractC22026J3 abstractC22026J3, long j10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j10 = HEADER_ANIMATION_DURATION;
        }
        return playlistPageController.animateNonUberHeader(z10, abstractC22026J3, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateNonUberHeader$lambda$163(View[] viewArr, ValueAnimator animation) {
        C19981l.m26525g(animation, "animation");
        for (View view : viewArr) {
            if (view != null) {
                view.setAlpha(animation.getAnimatedFraction());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateNonUberHeader$lambda$168(View[] viewArr, ValueAnimator animation) {
        C19981l.m26525g(animation, "animation");
        float animatedFraction = 1 - animation.getAnimatedFraction();
        for (View view : viewArr) {
            if (view != null) {
                view.setAlpha(animatedFraction);
            }
        }
    }

    private final void animateSearchWidgetIcon(ImageView view, boolean isCurrentlyInSearchMode) {
        Drawable drawable = view.getDrawable();
        int i10 = isCurrentlyInSearchMode ? R.drawable.ic_anim_search_magnifyingglass_to_back_arrow : R.drawable.ic_anim_search_back_arrow_to_magnifyingglass;
        if (drawable instanceof AnimatedVectorDrawable) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
            animatedVectorDrawable.start();
            animatedVectorDrawable.registerAnimationCallback(new C10736u((AnimatedVectorDrawable) drawable, view, i10));
        } else if (drawable instanceof C24315d) {
            C24315d c24315d = (C24315d) drawable;
            c24315d.start();
            c24315d.m30524b(new C10737v((C24315d) drawable, view, i10));
        }
    }

    private final Animator animateUberHeader(boolean isExpand, AbstractC22077M3 binding, long animDuration) {
        int i10;
        int i11;
        ObjectAnimator objectAnimatorOfFloat;
        ValueAnimator valueAnimatorCreatePlaybackButtonCrossFadeAnimation;
        ValueAnimator valueAnimatorOfObject;
        ValueAnimator valueAnimatorOfInt;
        ValueAnimator valueAnimatorOfObject2;
        char c10;
        char c11;
        char c12;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ObjectAnimator objectAnimatorOfInt;
        View viewMo27818i = this.callbacks.mo27818i();
        if (viewMo27818i == null) {
            return null;
        }
        int iM19400d = C15557f1.m19400d(this.context);
        View viewFindViewById = viewMo27818i.findViewById(R.id.collection_search_view_content);
        int height = (iM19400d - viewFindViewById.getHeight()) / 2;
        int height2 = viewMo27818i.getHeight();
        ViewGroup.LayoutParams layoutParams = viewMo27818i.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int i12 = marginLayoutParams != null ? marginLayoutParams.topMargin : 0;
        ViewGroup.LayoutParams layoutParams2 = viewMo27818i.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        int i13 = (((i12 + (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0)) + height2) - iM19400d) + height;
        int height3 = binding.f72206n0.f31017d.getHeight() + i13;
        AbstractC22544n1 abstractC22544n1 = binding.f72206n0;
        View view = abstractC22544n1.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        int i14 = height3 + (marginLayoutParams3 != null ? marginLayoutParams3.bottomMargin : 0);
        if (viewMo27818i.getTag(R.id.original_margin) == null) {
            i10 = 0;
            i11 = 1;
            viewMo27818i.setPadding(viewMo27818i.getPaddingLeft(), viewMo27818i.getPaddingTop(), viewMo27818i.getPaddingRight(), height);
            ViewGroup.LayoutParams layoutParams4 = viewMo27818i.getLayoutParams();
            if (layoutParams4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
            viewMo27818i.setTag(R.id.original_margin, Integer.valueOf(marginLayoutParams4.bottomMargin));
            marginLayoutParams4.bottomMargin -= height;
            viewMo27818i.setLayoutParams(marginLayoutParams4);
        } else {
            i10 = 0;
            i11 = 1;
        }
        CustomTextView customTextView = binding.f72198f0;
        CustomTextView customTextView2 = binding.f72194b0;
        CustomImageView customImageView = binding.f72197e0;
        TextureView textureView = binding.f72205m0;
        View view2 = binding.f72201i0;
        View view3 = binding.f72202j0;
        View view4 = binding.f72204l0;
        FlexboxLayout flexboxLayout = binding.f72192Z;
        EditorsTextParagraph editorsTextParagraph = binding.f72196d0;
        final View[] viewArr = new View[9];
        viewArr[i10] = customImageView;
        viewArr[i11] = textureView;
        viewArr[2] = view2;
        viewArr[3] = view3;
        viewArr[4] = view4;
        viewArr[5] = customTextView;
        viewArr[6] = customTextView2;
        viewArr[7] = flexboxLayout;
        viewArr[8] = editorsTextParagraph;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        final C20587f.b bVarM27136a = C20587f.b.a.m27136a(isDarkArtwork());
        View view5 = binding.f31017d;
        int i15 = (int) (i11 * view5.getResources().getDisplayMetrics().density);
        int color = view5.getContext().getColor(R.color.collection_search_filter_uber_background);
        Drawable background = viewFindViewById.getBackground();
        final GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        C20585d.a aVarM27127c = getColorScheme().m27127c();
        final ImageView imageView = (ImageView) viewMo27818i.findViewById(R.id.icon_search);
        View view6 = abstractC22544n1.f31017d;
        int i16 = aVarM27127c.f66788b;
        ConstraintLayout constraintLayout = binding.f72199g0;
        AbstractC22646t1 abstractC22646t1 = binding.f72207o0;
        int i17 = bVarM27136a.f66803a;
        if (isExpand) {
            C10718c c10718c = HEIGHT_PROPERTY;
            Object tag = constraintLayout.getTag(R.id.original_height);
            C19981l.m26523e(tag, "null cannot be cast to non-null type kotlin.Int");
            objectAnimatorOfInt = ObjectAnimator.ofInt(constraintLayout, c10718c, i14, ((Integer) tag).intValue());
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o7.f0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PlaylistPageController.animateUberHeader$lambda$199$lambda$178(viewArr, valueAnimator);
                }
            });
            Property property = View.TRANSLATION_Y;
            float[] fArr = new float[1];
            fArr[i10] = 0.0f;
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view6, (Property<View, Float>) property, fArr);
            View view7 = abstractC22646t1.f31017d;
            float[] fArr2 = new float[1];
            fArr2[i10] = 0.0f;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view7, (Property<View, Float>) property, fArr2);
            C19981l.m26524f(view6, "getRoot(...)");
            View view8 = abstractC22646t1.f31017d;
            C19981l.m26524f(view8, "getRoot(...)");
            valueAnimatorCreatePlaybackButtonCrossFadeAnimation = createPlaybackButtonCrossFadeAnimation(view6, view8, true);
            valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i17), Integer.valueOf(color));
            valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o7.g0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PlaylistPageController.animateUberHeader$lambda$199$lambda$181$lambda$180(gradientDrawable, valueAnimator);
                }
            });
            valueAnimatorOfInt = ValueAnimator.ofInt(i15, i10);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o7.h0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PlaylistPageController.animateUberHeader$lambda$199$lambda$183$lambda$182(gradientDrawable, bVarM27136a, valueAnimator);
                }
            });
            valueAnimatorOfObject2 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i16), -1);
            valueAnimatorOfObject2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o7.i0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PlaylistPageController.animateUberHeader$lambda$199$lambda$186$lambda$185(imageView, valueAnimator);
                }
            });
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewMo27818i, (Property<View, Float>) property, 0.0f);
            c10 = 2;
            c11 = 0;
            c12 = 1;
        } else {
            ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(constraintLayout, HEIGHT_PROPERTY, constraintLayout.getHeight(), i14);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o7.j0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PlaylistPageController.animateUberHeader$lambda$199$lambda$188(viewArr, valueAnimator);
                }
            });
            float y10 = view6.getY();
            Property property2 = View.Y;
            float f10 = i13;
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view6, (Property<View, Float>) property2, y10, f10);
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(abstractC22646t1.f31017d, (Property<View, Float>) property2, y10, f10);
            C19981l.m26524f(view6, "getRoot(...)");
            View view9 = abstractC22646t1.f31017d;
            C19981l.m26524f(view9, "getRoot(...)");
            valueAnimatorCreatePlaybackButtonCrossFadeAnimation = createPlaybackButtonCrossFadeAnimation(view6, view9, false);
            valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(color), Integer.valueOf(i17));
            valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o7.k0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PlaylistPageController.animateUberHeader$lambda$199$lambda$191$lambda$190(gradientDrawable, bVarM27136a, valueAnimator);
                }
            });
            valueAnimatorOfInt = ValueAnimator.ofInt(0, i15);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o7.l0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PlaylistPageController.animateUberHeader$lambda$199$lambda$193$lambda$192(gradientDrawable, bVarM27136a, valueAnimator);
                }
            });
            valueAnimatorOfObject2 = ValueAnimator.ofObject(new ArgbEvaluator(), -1, Integer.valueOf(i16));
            valueAnimatorOfObject2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o7.m0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PlaylistPageController.animateUberHeader$lambda$199$lambda$196$lambda$195(imageView, valueAnimator);
                }
            });
            c10 = 2;
            c11 = 0;
            c12 = 1;
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewMo27818i, (Property<View, Float>) View.TRANSLATION_Y, 0.0f, height - iM19400d);
            objectAnimatorOfFloat3 = objectAnimatorOfFloat4;
            objectAnimatorOfInt = objectAnimatorOfInt2;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        Animator[] animatorArr = new Animator[9];
        animatorArr[c11] = objectAnimatorOfInt;
        animatorArr[c12] = valueAnimatorOfFloat;
        animatorArr[c10] = objectAnimatorOfFloat3;
        animatorArr[3] = objectAnimatorOfFloat;
        animatorArr[4] = valueAnimatorCreatePlaybackButtonCrossFadeAnimation;
        animatorArr[5] = valueAnimatorOfObject;
        animatorArr[6] = valueAnimatorOfInt;
        animatorArr[7] = valueAnimatorOfObject2;
        animatorArr[8] = objectAnimatorOfFloat2;
        animatorSet.playTogether(animatorArr);
        if (!isExpand) {
            animatorSet.addListener(new C10739x(binding, objectAnimatorOfFloat3, objectAnimatorOfFloat));
        }
        animatorSet.setDuration(animDuration);
        animatorSet.setInterpolator(HEADER_ANIMATION_INTERPOLATOR);
        this.isHeaderAnimating = true;
        animatorSet.start();
        return animatorSet;
    }

    public static /* synthetic */ Animator animateUberHeader$default(PlaylistPageController playlistPageController, boolean z10, AbstractC22077M3 abstractC22077M3, long j10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j10 = HEADER_ANIMATION_DURATION;
        }
        return playlistPageController.animateUberHeader(z10, abstractC22077M3, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateUberHeader$lambda$199$lambda$178(View[] viewArr, ValueAnimator animation) {
        C19981l.m26525g(animation, "animation");
        for (View view : viewArr) {
            view.setAlpha(animation.getAnimatedFraction());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateUberHeader$lambda$199$lambda$181$lambda$180(GradientDrawable gradientDrawable, ValueAnimator animator) {
        C19981l.m26525g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Integer num = animatedValue instanceof Integer ? (Integer) animatedValue : null;
        if (num != null) {
            int iIntValue = num.intValue();
            if (gradientDrawable != null) {
                gradientDrawable.setColor(iIntValue);
            }
            if (animator.getAnimatedFraction() < BLEND_MODE_REMOVE_THRESHOLD || gradientDrawable == null) {
                return;
            }
            gradientDrawable.setColorFilter(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateUberHeader$lambda$199$lambda$183$lambda$182(GradientDrawable gradientDrawable, C20587f.b bVar, ValueAnimator animator) {
        C19981l.m26525g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        if (gradientDrawable != null) {
            gradientDrawable.setStroke(iIntValue, bVar.f66804b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateUberHeader$lambda$199$lambda$186$lambda$185(ImageView imageView, ValueAnimator animator) {
        C19981l.m26525g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Integer num = animatedValue instanceof Integer ? (Integer) animatedValue : null;
        if (num != null) {
            int iIntValue = num.intValue();
            if (imageView != null) {
                imageView.setImageTintList(ColorStateList.valueOf(iIntValue));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateUberHeader$lambda$199$lambda$188(View[] viewArr, ValueAnimator animation) {
        C19981l.m26525g(animation, "animation");
        float animatedFraction = 1 - animation.getAnimatedFraction();
        for (View view : viewArr) {
            view.setAlpha(animatedFraction);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateUberHeader$lambda$199$lambda$191$lambda$190(GradientDrawable gradientDrawable, C20587f.b bVar, ValueAnimator animator) {
        C19981l.m26525g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Integer num = animatedValue instanceof Integer ? (Integer) animatedValue : null;
        if (num != null) {
            int iIntValue = num.intValue();
            if (gradientDrawable != null) {
                gradientDrawable.setColor(iIntValue);
            }
            if (animator.getAnimatedFraction() < BLEND_MODE_ADD_THRESHOLD || gradientDrawable == null) {
                return;
            }
            gradientDrawable.setColorFilter(new PorterDuffColorFilter(bVar.f66803a, bVar.f66805c));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateUberHeader$lambda$199$lambda$193$lambda$192(GradientDrawable gradientDrawable, C20587f.b bVar, ValueAnimator animator) {
        C19981l.m26525g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        if (gradientDrawable != null) {
            gradientDrawable.setStroke(iIntValue, bVar.f66804b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateUberHeader$lambda$199$lambda$196$lambda$195(ImageView imageView, ValueAnimator animator) {
        C19981l.m26525g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Integer num = animatedValue instanceof Integer ? (Integer) animatedValue : null;
        if (num != null) {
            int iIntValue = num.intValue();
            if (imageView != null) {
                imageView.setImageTintList(ColorStateList.valueOf(iIntValue));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void centerViewInRemainingScreenSpace(View view) {
        Integer value;
        Integer value2;
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i10 = iArr[1];
        ActivityC18198i activityC18198i = this.context;
        C9163d0 c9163d0 = new C9163d0(C19965G.f64588a.mo26494b(MainActivityViewModel.class), new C10741z(activityC18198i), new C10740y(activityC18198i), new C10710A(activityC18198i));
        boolean z10 = this.context.getResources().getBoolean(R.bool.draws_under_system_bars);
        int iIntValue = (!z10 || (value2 = centerViewInRemainingScreenSpace$lambda$105(c9163d0).getLiveStatusBarHeight().getValue()) == null) ? 0 : value2.intValue();
        int iIntValue2 = (!z10 || (value = centerViewInRemainingScreenSpace$lambda$105(c9163d0).getLiveNavBarHeight().getValue()) == null) ? 0 : value.intValue();
        int i11 = this.context.getResources().getDisplayMetrics().heightPixels + iIntValue + iIntValue2;
        Integer value3 = centerViewInRemainingScreenSpace$lambda$105(c9163d0).getLiveNavTabsHeight().getValue();
        int iIntValue3 = iIntValue2 + (value3 != null ? value3.intValue() : 0);
        Integer value4 = centerViewInRemainingScreenSpace$lambda$105(c9163d0).getLiveMiniPlayerHeight().getValue();
        int iIntValue4 = iIntValue3 + (value4 != null ? value4.intValue() : 0);
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.header_bottom_margin);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        int iMax = ((i11 - i10) - dimensionPixelSize) - Math.max(this.softKeyboardVisibleHeight, iIntValue4);
        view.getHeight();
        if (iMax <= view.getHeight()) {
            iMax = (this.context.getResources().getDimensionPixelSize(R.dimen.smaller_margin_8) * 2) + view.getHeight();
        }
        layoutParams.height = iMax;
        view.setLayoutParams(layoutParams);
    }

    private static final MainActivityViewModel centerViewInRemainingScreenSpace$lambda$105(InterfaceC8534k<MainActivityViewModel> interfaceC8534k) {
        return interfaceC8534k.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkPendingRestoreHeader(AbstractC10469w<?> boundModel, ViewDataBinding binding) {
        Pair<Long, Boolean> pair = this.mPendingRestorePropertiesHeader;
        if (pair != null) {
            boolean zBooleanValue = pair.getSecond().booleanValue();
            Pair<Long, Boolean> pair2 = this.mPendingRestorePropertiesHeader;
            if (pair2 == null || boundModel.f38181a != pair2.getFirst().longValue()) {
                return;
            }
            animateHeader(zBooleanValue, 1L, binding);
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
            textureView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC10711B(textureView, textureViewSurfaceTextureListenerC7945d2));
        } else if (textureView.getSurfaceTextureListener() == textureViewSurfaceTextureListenerC7945d2) {
            textureViewSurfaceTextureListenerC7945d2.m10407f(textureView.getWidth(), textureView.getHeight());
            SurfaceTexture surfaceTexture2 = textureView.getSurfaceTexture();
            if (surfaceTexture2 != null) {
                textureViewSurfaceTextureListenerC7945d2.m10405d(surfaceTexture2);
            }
        }
        textureView.setSurfaceTextureListener(textureViewSurfaceTextureListenerC7945d2);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x008a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:48:0x0154  */
    /* JADX WARN: Code duplicated, block: B:50:0x0159  */
    /* JADX WARN: Multi-variable type inference failed */
    private final void createArtworkRecipeCover(Playlist playlist, CoverArtworkRecipe savedCoverRecipe) {
        List<String> listM14444Z;
        List<String> list;
        InterfaceC4124r0 interfaceC4124r0;
        Attributes attributes;
        String name;
        int iM27361a;
        View view;
        ViewGroup viewGroup;
        Relationship relationship;
        MediaEntity[] entities;
        if (savedCoverRecipe == null) {
            Map<String, Relationship> relationships = playlist.getRelationships();
            MediaEntity mediaEntity = (relationships == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities);
            if (mediaEntity != null) {
                listM14444Z = C20765a.m27358b(mediaEntity);
            } else {
                list = null;
            }
            interfaceC4124r0 = this.recipeCoverBitmapCreationJob;
            if ((interfaceC4124r0 != null || interfaceC4124r0.mo6136z()) && list != null) {
                C18447d c18447d = new C18447d(this.context, null == true ? 1 : 0, 6, 0);
                c18447d.setIncomingColors(list);
                attributes = playlist.getAttributes();
                if (attributes != null) {
                    name = attributes.getName();
                } else {
                    name = null;
                }
                iM27361a = C20765a.b.EXPRESSION_9.m27361a();
                C20765a.a aVar = new C20765a.a(name, iM27361a, list, -1, null, null, null, c18447d, null, 880);
                if (savedCoverRecipe == null) {
                    CoverArtworkRecipe coverArtworkRecipe = new CoverArtworkRecipe((String) null, Integer.valueOf(iM27361a), new ColorInfo(list.get(0), list.get(1), list.get(2), list.get(3)), String.format("#%06X", Arrays.copyOf(new Object[]{16777215}, 1)), 1, (C19976g) null);
                    this.callbacks.mo27821l(coverArtworkRecipe);
                    coverArtworkRecipe.toString();
                }
                AbstractC21940E2 abstractC21940E2 = (AbstractC21940E2) C8878g.m11715d(LayoutInflater.from(this.context), R.layout.cover_expression_holder, null, false, C8878g.f31039b);
                ComposeView composeView = abstractC21940E2.f71548b0;
                composeView.setViewCompositionStrategy(InterfaceC21454i1.a.f69615a);
                composeView.setContent(new C1852h(-944378457, new C10713D(aVar), true));
                abstractC21940E2.f71548b0.setVisibility(0);
                abstractC21940E2.mo28598r0(-1);
                abstractC21940E2.setTitle(aVar.f67420a);
                abstractC21940E2.m11694n();
                this.recipeCoverBitmapCreationJob = C4101g.m6221c(C0911a.m1575g(this.callbacks.getViewLifecycleOwner()), null, null, new C10712C(c18447d, abstractC21940E2, this, null), 3);
                view = abstractC21940E2.f31017d;
                view.setAlpha(0.0f);
                View root = this.callbacks.getRoot();
                viewGroup = root instanceof ViewGroup ? (ViewGroup) root : null;
                if (viewGroup != null) {
                    viewGroup.addView(view);
                }
                c18447d.m24590j(true);
            }
            return;
        }
        ColorInfo colorInfo = savedCoverRecipe.getColorInfo();
        String color1 = colorInfo != null ? colorInfo.getColor1() : null;
        ColorInfo colorInfo2 = savedCoverRecipe.getColorInfo();
        String color2 = colorInfo2 != null ? colorInfo2.getColor2() : null;
        ColorInfo colorInfo3 = savedCoverRecipe.getColorInfo();
        String color3 = colorInfo3 != null ? colorInfo3.getColor3() : null;
        ColorInfo colorInfo4 = savedCoverRecipe.getColorInfo();
        listM14444Z = C10083v.m14444Z(C10076o.m14392v(color1, color2, color3, colorInfo4 != null ? colorInfo4.getColor4() : null));
        list = listM14444Z;
        interfaceC4124r0 = this.recipeCoverBitmapCreationJob;
        if (interfaceC4124r0 != null) {
        }
        C18447d c18447d2 = new C18447d(this.context, null == true ? 1 : 0, 6, 0);
        c18447d2.setIncomingColors(list);
        attributes = playlist.getAttributes();
        if (attributes != null) {
            name = attributes.getName();
        } else {
            name = null;
        }
        iM27361a = C20765a.b.EXPRESSION_9.m27361a();
        C20765a.a aVar2 = new C20765a.a(name, iM27361a, list, -1, null, null, null, c18447d2, null, 880);
        if (savedCoverRecipe == null) {
            CoverArtworkRecipe coverArtworkRecipe2 = new CoverArtworkRecipe((String) null, Integer.valueOf(iM27361a), new ColorInfo(list.get(0), list.get(1), list.get(2), list.get(3)), String.format("#%06X", Arrays.copyOf(new Object[]{16777215}, 1)), 1, (C19976g) null);
            this.callbacks.mo27821l(coverArtworkRecipe2);
            coverArtworkRecipe2.toString();
        }
        AbstractC21940E2 abstractC21940E3 = (AbstractC21940E2) C8878g.m11715d(LayoutInflater.from(this.context), R.layout.cover_expression_holder, null, false, C8878g.f31039b);
        ComposeView composeView2 = abstractC21940E3.f71548b0;
        composeView2.setViewCompositionStrategy(InterfaceC21454i1.a.f69615a);
        composeView2.setContent(new C1852h(-944378457, new C10713D(aVar2), true));
        abstractC21940E3.f71548b0.setVisibility(0);
        abstractC21940E3.mo28598r0(-1);
        abstractC21940E3.setTitle(aVar2.f67420a);
        abstractC21940E3.m11694n();
        this.recipeCoverBitmapCreationJob = C4101g.m6221c(C0911a.m1575g(this.callbacks.getViewLifecycleOwner()), null, null, new C10712C(c18447d2, abstractC21940E3, this, null), 3);
        view = abstractC21940E3.f31017d;
        view.setAlpha(0.0f);
        View root2 = this.callbacks.getRoot();
        if (root2 instanceof ViewGroup) {
        }
        if (viewGroup != null) {
            viewGroup.addView(view);
        }
        c18447d2.m24590j(true);
    }

    public static /* synthetic */ void createArtworkRecipeCover$default(PlaylistPageController playlistPageController, Playlist playlist, CoverArtworkRecipe coverArtworkRecipe, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            coverArtworkRecipe = null;
        }
        playlistPageController.createArtworkRecipeCover(playlist, coverArtworkRecipe);
    }

    private final View.OnClickListener createPlaybackButtonClickListener(final boolean passPlaylistParam) {
        return new View.OnClickListener() { // from class: o7.W
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlaylistPageController.createPlaybackButtonClickListener$lambda$205(this.f68598a, passPlaylistParam, view);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createPlaybackButtonClickListener$lambda$205(PlaylistPageController playlistPageController, boolean z10, View view) {
        List<MediaEntity> list;
        if (playlistPageController.hasNoSearchResults) {
            return;
        }
        List<MediaEntity> item = playlistPageController.callbacks.getSearchResultItems();
        if (!playlistPageController.isInSearchMode || (list = item) == null || list.isEmpty()) {
            Playlist playlist = playlistPageController.playlist;
            if (playlist != null) {
                C21062E c21062e = playlistPageController.playlistPageViewController;
                C19981l.m26522d(view);
                c21062e.m27830J0(playlist, view, playlistPageController.arguments);
                return;
            }
            return;
        }
        C21062E c21062e2 = playlistPageController.playlistPageViewController;
        C19981l.m26522d(view);
        Bundle bundle = playlistPageController.arguments;
        Playlist playlist2 = playlistPageController.playlist;
        if (!z10) {
            playlist2 = null;
        }
        c21062e2.getClass();
        C19981l.m26525g(item, "item");
        if (view.getId() == R.id.button_play || view.getId() == R.id.button_play_uber || view.getId() == R.id.button_play_knockout) {
            C21528a c21528a = new C21528a((MediaEntity[]) item.toArray(new MediaEntity[0]), bundle, playlist2);
            CollectionItemView itemAtIndex = c21528a.getItemAtIndex(0);
            BaseActivity baseActivityM16067K = c21062e2.m16067K();
            C19981l.m26524f(baseActivityM16067K, "getContext(...)");
            C13606L0.m17250y(c21528a, itemAtIndex, false, true, baseActivityM16067K, null, null, new android.util.Pair[0], null, 256);
            return;
        }
        if (view.getId() == R.id.button_shuffle || view.getId() == R.id.button_shuffle_uber || view.getId() == R.id.button_shuffle_knockout) {
            C21528a c21528a2 = new C21528a((MediaEntity[]) item.toArray(new MediaEntity[0]), bundle, playlist2);
            CollectionItemView itemAtIndex2 = c21528a2.getItemAtIndex(0);
            BaseActivity baseActivityM16067K2 = c21062e2.m16067K();
            C19981l.m26524f(baseActivityM16067K2, "getContext(...)");
            C13606L0.m17250y(c21528a2, itemAtIndex2, true, false, baseActivityM16067K2, null, null, new android.util.Pair[0], null, 256);
        }
    }

    private final ValueAnimator createPlaybackButtonCrossFadeAnimation(final View regularButtons, final View searchButtons, final boolean isExpand) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o7.V
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PlaylistPageController.createPlaybackButtonCrossFadeAnimation$lambda$209$lambda$208(isExpand, searchButtons, regularButtons, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new C10714E(this, regularButtons, searchButtons, isExpand));
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createPlaybackButtonCrossFadeAnimation$lambda$209$lambda$208(boolean z10, View view, View view2, ValueAnimator animation) {
        C19981l.m26525g(animation, "animation");
        float animatedFraction = 1 - animation.getAnimatedFraction();
        if (z10) {
            view.setAlpha(animatedFraction);
            view2.setAlpha(animation.getAnimatedFraction());
        } else {
            view.setAlpha(animation.getAnimatedFraction());
            view2.setAlpha(animatedFraction);
        }
    }

    private final int getArtworkBGColor() {
        return getColorScheme().mo27126b();
    }

    private final C20587f getArtworkColorScheme() {
        C20587f artworkColorScheme = this.callbacks.mo27819j().get_artworkColorScheme();
        if (artworkColorScheme != null) {
            return artworkColorScheme;
        }
        int i10 = C20587f.f66800k;
        return C20587f.a.m27135d();
    }

    public static /* synthetic */ Bitmap getBitmapFromLayoutWithComposeView$default(PlaylistPageController playlistPageController, ViewGroup viewGroup, int i10, int i11, Bitmap bitmap, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            bitmap = null;
        }
        return playlistPageController.getBitmapFromLayoutWithComposeView(viewGroup, i10, i11, bitmap);
    }

    private final C20587f getColorScheme() {
        C20587f colorScheme = this.callbacks.mo27819j().getColorScheme();
        if (colorScheme != null) {
            return colorScheme;
        }
        int i10 = C20587f.f66800k;
        return C20587f.a.m27135d();
    }

    private final Set<Integer> getIndexesMapForItem(MediaEntity item) {
        Playlist playlist;
        Map<String, Relationship> relationships;
        Relationship relationship;
        Map<String, Set<Integer>> idsToIndex;
        String id2 = item.getId();
        if (id2 == null || (playlist = this.playlist) == null || (relationships = playlist.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (idsToIndex = relationship.getIdsToIndex()) == null) {
            return null;
        }
        return idsToIndex.get(id2);
    }

    private final int getItemIndexWithFormerIds(MediaEntity item) {
        String[] formerIds;
        Map<String, Relationship> relationships;
        Relationship relationship;
        Map<String, Set<Integer>> idsToIndex;
        Meta meta = item.getMeta();
        if (meta == null || (formerIds = meta.getFormerIds()) == null) {
            item.getId();
            item.getTitle();
            new Throwable().fillInStackTrace();
        } else {
            for (String str : formerIds) {
                Playlist playlist = this.playlist;
                Set<Integer> set = (playlist == null || (relationships = playlist.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (idsToIndex = relationship.getIdsToIndex()) == null) ? null : idsToIndex.get(str);
                Set<Integer> set2 = set;
                if (set2 != null && !set2.isEmpty()) {
                    return ((Number) C10083v.m14445a0(set)).intValue();
                }
            }
        }
        item.getId();
        item.getTitle();
        new Throwable().fillInStackTrace();
        return -1;
    }

    private final String getMotionAssetUrl(ArtworkVariantType artworkTokenFlavor, String libraryArtworkToken, EditorialVideo editorialVideo, boolean isMotionEnabled) {
        Long persistentId;
        if (C18089d.m24080a().mo27164g(this.context) && isMotionEnabled) {
            Playlist playlist = this.playlist;
            boolean z10 = playlist instanceof LibraryPlaylist;
            if (z10 && (artworkTokenFlavor == ArtworkVariantType.PORTRAIT_MOTION || artworkTokenFlavor == ArtworkVariantType.MOTION)) {
                String strM15823q = EnumC11551N.m15823q((playlist == null || (persistentId = playlist.getPersistentId()) == null) ? 0L : persistentId.longValue(), libraryArtworkToken, artworkTokenFlavor);
                if (strM15823q != null) {
                    return EnumC19125j.INSTANCE.m25363q(strM15823q);
                }
            } else {
                if (z10) {
                    Objects.toString(artworkTokenFlavor);
                    return null;
                }
                if (editorialVideo != null) {
                    return editorialVideo.getVideo();
                }
            }
        }
        return null;
    }

    private final String getNotes() {
        Attributes attributes;
        EditorialNotes editorialNotes;
        Attributes attributes2;
        EditorialNotes editorialNotes2;
        Attributes attributes3;
        EditorialNotes editorialNotes3;
        Attributes attributes4;
        Description description;
        Attributes attributes5;
        Description description2;
        Playlist playlist = this.playlist;
        if (((playlist == null || (attributes5 = playlist.getAttributes()) == null || (description2 = attributes5.getDescription()) == null) ? null : description2.getStandard()) != null) {
            Playlist playlist2 = this.playlist;
            if (playlist2 == null || (attributes4 = playlist2.getAttributes()) == null || (description = attributes4.getDescription()) == null) {
                return null;
            }
            return description.getStandard();
        }
        Playlist playlist3 = this.playlist;
        if (((playlist3 == null || (attributes3 = playlist3.getAttributes()) == null || (editorialNotes3 = attributes3.getEditorialNotes()) == null) ? null : editorialNotes3.getStandard()) != null) {
            Playlist playlist4 = this.playlist;
            if (playlist4 == null || (attributes2 = playlist4.getAttributes()) == null || (editorialNotes2 = attributes2.getEditorialNotes()) == null) {
                return null;
            }
            return editorialNotes2.getStandard();
        }
        Playlist playlist5 = this.playlist;
        if (playlist5 == null || (attributes = playlist5.getAttributes()) == null || (editorialNotes = attributes.getEditorialNotes()) == null) {
            return null;
        }
        return editorialNotes.getShort();
    }

    private final long getPlaylistDurationInMillis() {
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        Long durationInMillis;
        Attributes attributes;
        Long durationInMillis2;
        Attributes attributes2;
        Map<String, Relationship> relationships2;
        Relationship relationship2;
        MediaEntity[] entities2;
        Playlist playlist = this.playlist;
        Integer trackCount = null;
        Integer numValueOf = (playlist == null || (relationships2 = playlist.getRelationships()) == null || (relationship2 = relationships2.get("tracks")) == null || (entities2 = relationship2.getEntities()) == null) ? null : Integer.valueOf(entities2.length);
        Playlist playlist2 = this.playlist;
        if (playlist2 != null && (attributes2 = playlist2.getAttributes()) != null) {
            trackCount = attributes2.getTrackCount();
        }
        if (C19981l.m26521c(numValueOf, trackCount) && !this.isUserPlaylistAndEditable) {
            Playlist playlist3 = this.playlist;
            if (playlist3 == null || (attributes = playlist3.getAttributes()) == null || (durationInMillis2 = attributes.getDurationInMillis()) == null) {
                return 1L;
            }
            return durationInMillis2.longValue();
        }
        Playlist playlist4 = this.playlist;
        if (playlist4 == null || (relationships = playlist4.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) {
            return 1L;
        }
        long jLongValue = 0;
        for (MediaEntity mediaEntity : entities) {
            Attributes attributes3 = mediaEntity.getAttributes();
            jLongValue += (attributes3 == null || (durationInMillis = attributes3.getDurationInMillis()) == null) ? 0L : durationInMillis.longValue();
        }
        return jLongValue;
    }

    private final int getPlaylistItemIndex(MediaEntity item) {
        Meta meta;
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        if (item != null && (meta = item.getMeta()) != null) {
            meta.getFormerIds();
        }
        if (item == null) {
            C0532k.m1028e();
            return -1;
        }
        Set<Integer> indexesMapForItem = getIndexesMapForItem(item);
        Set<Integer> set = indexesMapForItem;
        return (set == null || set.isEmpty()) ? getItemIndexWithFormerIds(item) : ((Number) C10083v.m14445a0(indexesMapForItem)).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<C8544u<String, String, String>> getProfileImageAttributes(Relationship collabRelationship) {
        MediaEntity mediaEntity;
        MediaEntity mediaEntity2;
        C8543t c8543tM11031b = C8535l.m11031b(new C0708p(6));
        if (collabRelationship != null) {
            MediaEntity[] entities = collabRelationship.getEntities();
            if (entities == null || entities.length != 1) {
                MediaEntity[] entities2 = collabRelationship.getEntities();
                if (entities2 != null && entities2.length != 0) {
                    Iterator it = C10075n.m14384r0(entities2).iterator();
                    loop0: while (true) {
                        mediaEntity = null;
                        while (true) {
                            C10051C c10051c = (C10051C) it;
                            if (!c10051c.f36773a.hasNext()) {
                                break loop0;
                            }
                            C10049A c10049a = (C10049A) c10051c.next();
                            int i10 = c10049a.f36769a;
                            MediaEntity mediaEntity3 = (MediaEntity) c10049a.f36770b;
                            if (i10 > 2) {
                                break loop0;
                            }
                            if (i10 == 0) {
                                mediaEntity3.getTitle();
                                MediaEntity[] entities3 = collabRelationship.getEntities();
                                if (entities3 != null) {
                                    mediaEntity = (MediaEntity) C10075n.m14363W(0, entities3);
                                }
                            } else {
                                mediaEntity3.getTitle();
                                getProfileImageAttributes$lambda$71(c8543tM11031b).add(new C8544u<>(mediaEntity3.getTitle(), mediaEntity3.getImageUrl(), mediaEntity3.getArtworkBGColor()));
                            }
                        }
                    }
                } else {
                    mediaEntity = null;
                }
                if (mediaEntity != null) {
                    mediaEntity.getTitle();
                    getProfileImageAttributes$lambda$71(c8543tM11031b).add(getProfileImageAttributes$lambda$71(c8543tM11031b).size(), new C8544u<>(mediaEntity.getTitle(), mediaEntity.getImageUrl(), mediaEntity.getArtworkBGColor()));
                }
            } else {
                MediaEntity[] entities4 = collabRelationship.getEntities();
                if (entities4 != null && (mediaEntity2 = (MediaEntity) C10075n.m14363W(0, entities4)) != null) {
                    getProfileImageAttributes$lambda$71(c8543tM11031b).add(new C8544u<>(mediaEntity2.getTitle(), mediaEntity2.getImageUrl(), mediaEntity2.getArtworkBGColor()));
                }
            }
        }
        if (c8543tM11031b.isInitialized()) {
            return getProfileImageAttributes$lambda$71(c8543tM11031b);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getProfileImageAttributes$lambda$70() {
        return new ArrayList();
    }

    private static final List<C8544u<String, String, String>> getProfileImageAttributes$lambda$71(InterfaceC8534k<? extends List<C8544u<String, String, String>>> interfaceC8534k) {
        return interfaceC8534k.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a9  */
    private final String getSubtitle() {
        String title;
        Attributes attributes;
        MediaEntity mediaEntity;
        Map<String, Relationship> views;
        Playlist playlist = this.playlist;
        Map<String, Relationship> views2 = playlist != null ? playlist.getViews() : null;
        if (views2 == null || views2.isEmpty()) {
            title = null;
        } else {
            Playlist playlist2 = this.playlist;
            Relationship relationship = (playlist2 == null || (views = playlist2.getViews()) == null) ? null : views.get("collaborators");
            if (relationship == null) {
                title = null;
            } else {
                MediaEntity[] entities = relationship.getEntities();
                if (entities == null || entities.length != 1) {
                    MediaEntity[] entities2 = relationship.getEntities();
                    if (entities2 != null) {
                        String quantityString = null;
                        for (MediaEntity mediaEntity2 : entities2) {
                            mediaEntity2.getTitle();
                            Meta meta = mediaEntity2.getMeta();
                            Meta meta2 = mediaEntity2.getMeta();
                            if (meta2 != null) {
                                meta2.getRole();
                            }
                            Objects.toString(meta);
                            Meta meta3 = mediaEntity2.getMeta();
                            if (C19981l.m26521c(meta3 != null ? meta3.getRole() : null, "Host")) {
                                String title2 = mediaEntity2.getTitle();
                                Resources resources = this.context.getResources();
                                MediaEntity[] entities3 = relationship.getEntities();
                                C19981l.m26522d(entities3);
                                int length = entities3.length - 1;
                                MediaEntity[] entities4 = relationship.getEntities();
                                C19981l.m26522d(entities4);
                                quantityString = resources.getQuantityString(R.plurals.playlist_header_collab_details, length, title2, Integer.valueOf(entities4.length - 1));
                            }
                        }
                        title = quantityString;
                    } else {
                        title = null;
                    }
                } else {
                    MediaEntity[] entities5 = relationship.getEntities();
                    if (entities5 == null || (mediaEntity = entities5[0]) == null) {
                        title = null;
                    } else {
                        title = mediaEntity.getTitle();
                    }
                }
            }
        }
        if (title != null && title.length() != 0) {
            return title;
        }
        Playlist playlist3 = this.playlist;
        if (playlist3 != null && playlist3.isOwner()) {
            return C15564i.m19427j();
        }
        Playlist playlist4 = this.playlist;
        if (playlist4 == null || (attributes = playlist4.getAttributes()) == null) {
            return null;
        }
        return attributes.getCuratorName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlePlaylistActionButtonClick() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 != null) {
            if (((C10503a) mediaLibraryM15114d0).isReady()) {
                Playlist playlist = this.playlist;
                if (playlist != null) {
                    LibraryAttributes libraryAttributes = playlist.getLibraryAttributes();
                    if (libraryAttributes != null && libraryAttributes.getActionButtonState() == 2) {
                        this.callbacks.mo15454m();
                        return;
                    }
                    C12357a.f44236a.getClass();
                    boolean zM16319o = C12357a.m16319o(playlist);
                    if (playlist.isFavoritePlaylist() && zM16319o) {
                        ActivityC18198i activityC18198i = this.context;
                        if (C11721s.m15945g(activityC18198i instanceof BaseActivity ? (BaseActivity) activityC18198i : null, playlist, this.callbacks.mo27819j().getLaunchMode() == 1, false)) {
                            return;
                        }
                    }
                    C21062E c21062e = this.playlistPageViewController;
                    Bundle bundle = new Bundle();
                    bundle.putInt("launch_mode", this.callbacks.mo27819j().getLaunchMode());
                    Unit unit = Unit.f64582a;
                    c21062e.m27829I0(playlist, bundle);
                    if (!zM16319o) {
                        this.callbacks.mo27813c(playlist);
                    }
                    this.callbacks.mo15453e(playlist);
                    return;
                }
                return;
            }
        }
        postError();
    }

    private final boolean hasCollabData() {
        MediaEntity[] entities;
        Map<String, Relationship> views;
        Playlist playlist = this.playlist;
        Relationship relationship = (playlist == null || (views = playlist.getViews()) == null) ? null : views.get("collaborators");
        if (relationship != null && (entities = relationship.getEntities()) != null) {
            if (!(entities.length == 0)) {
                return true;
            }
        }
        return false;
    }

    private final boolean isArtworkCached(Playlist playlist, String artworkToken, ArtworkVariantType variant) {
        Long persistentId = playlist.getPersistentId();
        String strM15823q = EnumC11551N.m15823q(persistentId != null ? persistentId.longValue() : 0L, artworkToken, variant);
        if (strM15823q != null) {
            try {
                if (EnumC19125j.INSTANCE.m25363q(strM15823q) != null) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    private final boolean isDarkArtwork() {
        return getColorScheme().m27128d();
    }

    private final Boolean isDirectlyRelatedContentSection(String key) {
        return this.callbacks.mo27819j().isDirectlyRelatedContent(key);
    }

    private final boolean isEmptyFavoritePlaylist(List<? extends AbstractC10469w<?>> models) {
        Playlist playlist = this.playlist;
        return playlist != null && playlist.isFavoritePlaylist() && !this.isInSearchMode && models.isEmpty();
    }

    private final boolean isEmptyItem(List<? extends AbstractC10469w<?>> models) {
        return ((AbstractC10469w) C10083v.m14449e0(0, models)) instanceof C21865i;
    }

    private final boolean isItemAvailable(MediaEntity item) {
        Integer endPointType;
        item.isAvailable();
        Boolean bool = this.playlistPresenter.f39742d;
        LibraryAttributes libraryAttributes = item.getLibraryAttributes();
        ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
        if (itemLibraryAttributes != null) {
            itemLibraryAttributes.getEndPointType();
        }
        if (!C19981l.m26521c(this.playlistPresenter.f39742d, Boolean.TRUE)) {
            return item.isAvailable();
        }
        if (!item.isAvailable()) {
            return false;
        }
        LibraryAttributes libraryAttributes2 = item.getLibraryAttributes();
        ItemLibraryAttributes itemLibraryAttributes2 = libraryAttributes2 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes2 : null;
        return itemLibraryAttributes2 == null || (endPointType = itemLibraryAttributes2.getEndPointType()) == null || endPointType.intValue() != 2;
    }

    private final boolean isPlaylistEditable() {
        Playlist playlist = this.playlist;
        return (playlist == null || !playlist.canRemoveItems() || this.isInSearchMode || this.playlistPresenter.f39740b) ? false : true;
    }

    private final void loadUserPlaylistArtworkForTablet(Playlist playlist, String flavorArtworkToken) {
        Long persistentId;
        if (!playlist.isUserCreatedPlaylist() || ((persistentId = playlist.getPersistentId()) != null && persistentId.longValue() == 0)) {
            playlist.isUserCreatedPlaylist();
            playlist.getPersistentId();
            return;
        }
        if (flavorArtworkToken != null) {
            try {
                if (!isArtworkCached(playlist, flavorArtworkToken, ArtworkVariantType.DEFAULT)) {
                    playlist.getTitle();
                    populateNonUberArtwork(playlist, flavorArtworkToken, ArtworkVariantType.PORTRAIT);
                    return;
                }
            } catch (Exception unused) {
                playlist.getTitle();
                return;
            }
        }
        playlist.getTitle();
        populateNonUberArtwork(playlist, flavorArtworkToken, ArtworkVariantType.DEFAULT);
    }

    private final boolean mediaEntityHasCollabAttributes(MediaEntity mediaEntity) {
        String id2;
        Map<String, Association> associations;
        Association association;
        MediaEntity[] entities;
        Meta meta = mediaEntity.getMeta();
        MediaEntity mediaEntity2 = (meta == null || (associations = meta.getAssociations()) == null || (association = associations.get("collaborators")) == null || (entities = association.getEntities()) == null) ? null : (MediaEntity) C10075n.m14363W(0, entities);
        return (mediaEntity2 == null || (id2 = mediaEntity2.getId()) == null || id2.length() <= 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onDragOverScroll$lambda$149$lambda$148$lambda$147(AbstractC22077M3 abstractC22077M3, int i10) {
        ConstraintLayout collectionPageHeader = abstractC22077M3.f72199g0;
        C19981l.m26524f(collectionPageHeader, "collectionPageHeader");
        ViewGroup.LayoutParams layoutParams = collectionPageHeader.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        int i11 = layoutParams.height;
        ConstraintLayout constraintLayout = abstractC22077M3.f72199g0;
        if (i11 < 0) {
            Object tag = constraintLayout.getTag(R.id.original_height);
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            layoutParams.height = num != null ? num.intValue() : layoutParams.height;
        }
        layoutParams.height = Math.abs(i10) + layoutParams.height;
        collectionPageHeader.setLayoutParams(layoutParams);
        View[] viewArr = {abstractC22077M3.f72198f0, abstractC22077M3.f72194b0, abstractC22077M3.f72192Z, abstractC22077M3.f72207o0.f31017d, abstractC22077M3.f72206n0.f31017d, abstractC22077M3.f72196d0};
        for (int i12 = 0; i12 < 6; i12++) {
            View view = viewArr[i12];
            view.setTranslationY(view.getTranslationY() + Math.abs(i10));
        }
        constraintLayout.requestLayout();
    }

    public static /* synthetic */ void onOptionSelectedToolbar$default(PlaylistPageController playlistPageController, Playlist playlist, int i10, Integer num, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            num = null;
        }
        playlistPageController.onOptionSelectedToolbar(playlist, i10, num);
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
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
            postError();
        } else if (item != null) {
            this.playlistPageViewController.m27831K0(item, this.arguments);
        }
        putBackSwipedItem(position);
    }

    private final void populateNonUberArtwork(Playlist playlist, String artworkToken, ArtworkVariantType artworkTokenFlavor) {
        boolean z10;
        CollectionItemView collectionItemView;
        LibraryAttributes libraryAttributes = playlist.getLibraryAttributes();
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        CoverArtworkRecipe coverArtworkRecipe = playlistLibraryAttributes != null ? playlistLibraryAttributes.getCoverArtworkRecipe() : null;
        String version = coverArtworkRecipe != null ? coverArtworkRecipe.getVersion() : null;
        ColorInfo colorInfo = coverArtworkRecipe != null ? coverArtworkRecipe.getColorInfo() : null;
        String str = playlist.getAllArtworkTokens().get(ArtworkVariantType.DEFAULT);
        if ((str == null || !(!C1732w.m2973E(str, COVER_ARTWORK_TOKEN_START, false))) && ((artworkToken == null || !isArtworkCached(playlist, artworkToken, artworkTokenFlavor)) && version != null && colorInfo == null)) {
            if (!version.equals("0.0")) {
                version.equals("0.1");
            }
            z10 = false;
        } else {
            z10 = true;
        }
        InterfaceC4124r0 interfaceC4124r0 = this.recipeCoverBitmapCreationJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.isActive();
        }
        Objects.toString(interfaceC4124r0);
        if (z10) {
            InterfaceC4124r0 interfaceC4124r1 = this.recipeCoverBitmapCreationJob;
            if ((interfaceC4124r1 == null || !interfaceC4124r1.isActive()) && (collectionItemView = playlist.toCollectionItemView(null, false)) != null) {
                EnumC11551N.INSTANCE.m15831x(new DelegatingCollectionItemView(collectionItemView, this.headerLiveImageUrls, true), artworkTokenFlavor);
            }
        }
    }

    private final void postError() {
        if (C0001b.m7g()) {
            C4777a.f15977a.getClass();
            if (C4777a.m7056j()) {
                this.callbacks.mo27819j().postError(new C11155i(EnumC11154h.TRACKACTION_ML_NOT_READY));
                return;
            }
        }
        this.callbacks.mo27819j().postError(new C11155i(EnumC11154h.TRACKACTION_SHOW_UPSELL));
    }

    private final void putBackSwipedItem(int position) {
        int i10 = getAdapter().f38124l;
        if (isBuildingModels()) {
            return;
        }
        notifyModelChanged(position);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPlaybackButtonsState(View regularButtons, View searchButtons, boolean isInSearchMode) {
        if (isInSearchMode) {
            regularButtons.setVisibility(8);
            regularButtons.setClickable(false);
            regularButtons.setFocusable(false);
            searchButtons.setVisibility(0);
            return;
        }
        regularButtons.setVisibility(0);
        regularButtons.setClickable(true);
        regularButtons.setFocusable(true);
        searchButtons.setVisibility(8);
    }

    private final void setSearchWidgetIcon(ImageView view, boolean isCurrentlyInSearchMode) {
        view.setImageResource(isCurrentlyInSearchMode ? R.drawable.ic_anim_search_magnifyingglass_to_back_arrow : R.drawable.ic_anim_search_back_arrow_to_magnifyingglass);
    }

    private final boolean shouldAddNoResultsModel(List<? extends AbstractC10469w<?>> models) {
        return this.playlist != null && this.isInSearchMode && models.size() == 1 && isEmptyItem(models);
    }

    private final boolean shouldShowTrackPosition() {
        Attributes attributes;
        Attributes attributes2;
        Playlist playlist = this.playlist;
        if ((playlist == null || (attributes2 = playlist.getAttributes()) == null) ? false : C19981l.m26521c(attributes2.getIsChart(), Boolean.TRUE)) {
            return true;
        }
        Playlist playlist2 = this.playlist;
        return C19981l.m26521c((playlist2 == null || (attributes = playlist2.getAttributes()) == null) ? null : attributes.getPlaylistType(), Link.FEATURE_REPLAY);
    }

    private final void showEmptyFavoritePlaylistMessage() {
        C10605Z c10605z = new C10605Z();
        c10605z.m14988p("favorite_playlist_with_no_items");
        String string = this.context.getString(R.string.empty_favorite_playlist_title_msg);
        c10605z.m14991t();
        c10605z.f39425x = string;
        String string2 = this.context.getString(R.string.empty_favorite_playlist_description_msg);
        c10605z.m14991t();
        c10605z.f39426y = string2;
        C0079e c0079e = new C0079e(this, 4);
        c10605z.m14991t();
        c10605z.f39423k = c0079e;
        C0080f c0080f = new C0080f(4);
        c10605z.m14991t();
        c10605z.f39424l = c0080f;
        add(c10605z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEmptyFavoritePlaylistMessage$lambda$97$lambda$94(PlaylistPageController playlistPageController, C10605Z c10605z, AbstractC10432l.a aVar, int i10) {
        View view;
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22263X3 abstractC22263X3 = viewDataBinding instanceof AbstractC22263X3 ? (AbstractC22263X3) viewDataBinding : null;
        if (abstractC22263X3 == null || (view = abstractC22263X3.f31017d) == null) {
            return;
        }
        ViewTreeObserverOnPreDrawListenerC24898t.m31047a(view, new RunnableC10715F(playlistPageController, view));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEmptyFavoritePlaylistMessage$lambda$97$lambda$96(C10605Z c10605z, AbstractC10432l.a aVar) {
        View view;
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22263X3 abstractC22263X3 = viewDataBinding instanceof AbstractC22263X3 ? (AbstractC22263X3) viewDataBinding : null;
        if (abstractC22263X3 == null || (view = abstractC22263X3.f31017d) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = -2;
        view.setLayoutParams(layoutParams);
    }

    private final boolean showSeeAll(Relationship view) {
        String next = view.getNext();
        return !(next == null || C1708A.m2860Q(next));
    }

    private final void startCatalogHeaderMotionIfNeeded(TextureView videoTexture, String videoAssetUrl, String playlistName) {
        TextureView.SurfaceTextureListener surfaceTextureListener = videoTexture.getSurfaceTextureListener();
        TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d ? (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener : null;
        boolean zM26521c = textureViewSurfaceTextureListenerC7945d != null ? true ^ C19981l.m26521c(textureViewSurfaceTextureListenerC7945d.f27156a, videoAssetUrl) : true;
        if (videoAssetUrl == null || !zM26521c) {
            return;
        }
        createAndAssignMotionManager(videoTexture, videoAssetUrl, playlistName);
        restartMotion();
    }

    @Override // com.airbnb.epoxy.paging.PagedListEpoxyController
    public void addModels(List<? extends AbstractC10469w<?>> models) throws Throwable {
        C19981l.m26525g(models, "models");
        this.buildPassCollabEnabled = null;
        this.buildPassColorScheme = null;
        Playlist playlist = this.playlist;
        if (playlist != null) {
            this.cachedHeader = addHeaderModel(playlist);
        }
        super.addModels(models);
        boolean zIsPlaylistEditable = isPlaylistEditable();
        this.isUserPlaylistAndEditable = zIsPlaylistEditable;
        if (zIsPlaylistEditable) {
            C10552D0 c10552d0 = new C10552D0();
            c10552d0.m14988p("add_music");
            Boolean boolValueOf = Boolean.valueOf(isDarkArtwork());
            c10552d0.m14991t();
            c10552d0.f38546x = boolValueOf;
            Integer numValueOf = Integer.valueOf(getArtworkBGColor());
            c10552d0.m14991t();
            c10552d0.f38547y = numValueOf;
            String string = this.context.getResources().getString(R.string.playlist_edit_add_music);
            c10552d0.m14991t();
            c10552d0.f38544k = string;
            C0081g c0081g = new C0081g(this, 8);
            c10552d0.m14991t();
            c10552d0.f38545l = new ViewOnClickListenerC10448q0(c0081g);
            add(c10552d0);
        }
        Playlist playlist2 = this.playlist;
        if (playlist2 != null && !this.isInSearchMode) {
            boolean z10 = !this.playlistPresenter.m15427o(playlist2);
            Playlist playlist3 = this.playlist;
            C19981l.m26522d(playlist3);
            addFooterModel(models, playlist3, z10);
        }
        boolean zShouldAddNoResultsModel = shouldAddNoResultsModel(models);
        this.hasNoSearchResults = zShouldAddNoResultsModel;
        if (zShouldAddNoResultsModel) {
            addNoSearchResultsModel();
        } else if (isEmptyFavoritePlaylist(models)) {
            showEmptyFavoritePlaylistMessage();
        }
        if (this.playlist != null && this.isInSearchMode && this.isLoadingMoreSearchResults) {
            addBottomLoadingModel();
        }
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r5v8, types: [T, android.view.View] */
    public final Animator animateHeader(boolean isExpand, long animDuration, ViewDataBinding headerBinding) {
        AbstractC10467u abstractC10467u;
        AbstractC10467u abstractC10467u2;
        boolean z10 = this.mPendingRestorePropertiesHeader != null;
        Animator animatorAnimateUberHeader = null;
        if (isExpand == this.isHeaderExpandRequested && !z10) {
            return null;
        }
        this.isHeaderExpandRequested = isExpand;
        if (!isExpand) {
            this.isHeaderExpanded = isExpand;
        }
        C19964F c19964f = new C19964F();
        this.mPendingRestorePropertiesHeader = null;
        AbstractC10469w abstractC10469wM14970H = getAdapter().f38124l > 0 ? getAdapter().m14970H() : null;
        if (abstractC10469wM14970H instanceof C10574K) {
            c19964f.f64587a = this.callbacks.mo27817h();
            if (headerBinding == null) {
                C10392J c10392jM2125b = getAdapter().f38075f.f38079a.m2125b(abstractC10469wM14970H.f38181a);
                if (c10392jM2125b != null) {
                    c10392jM2125b.m14895s();
                    abstractC10467u2 = c10392jM2125b.f37989w;
                } else {
                    abstractC10467u2 = null;
                }
                AbstractC10432l.a aVar = abstractC10467u2 instanceof AbstractC10432l.a ? (AbstractC10432l.a) abstractC10467u2 : null;
                headerBinding = aVar != null ? aVar.f38088a : null;
            }
            AbstractC22026J3 abstractC22026J3 = headerBinding instanceof AbstractC22026J3 ? (AbstractC22026J3) headerBinding : null;
            if (abstractC22026J3 != null) {
                animatorAnimateUberHeader = animateNonUberHeader(isExpand, abstractC22026J3, animDuration);
            } else {
                this.mPendingRestorePropertiesHeader = new Pair<>(Long.valueOf(((C10574K) abstractC10469wM14970H).f38181a), Boolean.valueOf(isExpand));
            }
        } else if (abstractC10469wM14970H instanceof C10577L) {
            c19964f.f64587a = this.callbacks.mo27818i();
            if (headerBinding == null) {
                C10392J c10392jM2125b2 = getAdapter().f38075f.f38079a.m2125b(abstractC10469wM14970H.f38181a);
                if (c10392jM2125b2 != null) {
                    c10392jM2125b2.m14895s();
                    abstractC10467u = c10392jM2125b2.f37989w;
                } else {
                    abstractC10467u = null;
                }
                AbstractC10432l.a aVar2 = abstractC10467u instanceof AbstractC10432l.a ? (AbstractC10432l.a) abstractC10467u : null;
                headerBinding = aVar2 != null ? aVar2.f38088a : null;
            }
            AbstractC22077M3 abstractC22077M3 = headerBinding instanceof AbstractC22077M3 ? (AbstractC22077M3) headerBinding : null;
            if (abstractC22077M3 != null) {
                animatorAnimateUberHeader = animateUberHeader(isExpand, abstractC22077M3, animDuration);
            } else {
                this.mPendingRestorePropertiesHeader = new Pair<>(Long.valueOf(((C10577L) abstractC10469wM14970H).f38181a), Boolean.valueOf(isExpand));
            }
        } else {
            Objects.toString(abstractC10469wM14970H);
        }
        if (animatorAnimateUberHeader == null) {
            this.isHeaderExpanded = isExpand;
            this.isHeaderAnimating = false;
            animateHeader$lambda$159(c19964f, z10, this, isExpand);
            return animatorAnimateUberHeader;
        }
        if (animatorAnimateUberHeader.isStarted()) {
            animatorAnimateUberHeader.addListener(new C10732q(isExpand));
            animateHeader$lambda$159(c19964f, z10, this, isExpand);
            return animatorAnimateUberHeader;
        }
        this.isHeaderExpanded = isExpand;
        this.isHeaderAnimating = false;
        animateHeader$lambda$159(c19964f, z10, this, isExpand);
        return animatorAnimateUberHeader;
    }

    public final void clearCachedHeader() {
        this.cachedHeader = null;
    }

    public final Bitmap getBitmapFromLayoutWithComposeView(ViewGroup view, int width, int height, Bitmap composeBitmap) {
        C19981l.m26525g(view, "view");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        C19981l.m26524f(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        int childCount = view.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = view.getChildAt(i10);
            if (childAt instanceof ComposeView) {
                Bitmap bitmapCopy = composeBitmap != null ? composeBitmap.copy(Bitmap.Config.ARGB_8888, false) : null;
                if (bitmapCopy != null) {
                    canvas.drawBitmap(bitmapCopy, (canvas.getWidth() - bitmapCopy.getWidth()) / 2, (canvas.getHeight() - bitmapCopy.getHeight()) / 2, (Paint) null);
                    bitmapCopy.recycle();
                }
            } else {
                C15566i1 c15566i1 = C15566i1.f52682b;
                C19981l.m26522d(childAt);
                c15566i1.getClass();
                Bitmap bitmapM19454v = C15566i1.m19454v(childAt, width, height);
                canvas.drawBitmap(bitmapM19454v, 0.0f, 0.0f, (Paint) null);
                bitmapM19454v.recycle();
            }
        }
        return bitmapCreateBitmap;
    }

    public final boolean getHasNoSearchResults() {
        return this.hasNoSearchResults;
    }

    public final MediaApiResponse getPageData() {
        return this.pageData;
    }

    public final Playlist getPlaylist() {
        return this.playlist;
    }

    public final C10746b getPlaylistPresenter() {
        return this.playlistPresenter;
    }

    public final int getSoftKeyboardVisibleHeight() {
        return this.softKeyboardVisibleHeight;
    }

    public final List<MediaEntity> getSuggestedItems$app_fuseRelease() {
        return this.suggestedItems;
    }

    @Override // p579c8.InterfaceC10159j
    public boolean isBuildingModelsInProgress() {
        return super.isBuildingModels();
    }

    /* JADX INFO: renamed from: isHeaderAnimating, reason: from getter */
    public final boolean getIsHeaderAnimating() {
        return this.isHeaderAnimating;
    }

    public final boolean isHeaderBound() {
        if (getAdapter().f38124l <= 0) {
            return false;
        }
        AbstractC10469w abstractC10469wM14970H = getAdapter().m14970H();
        AbstractC10469w abstractC10469w = abstractC10469wM14970H instanceof C10574K ? (C10574K) abstractC10469wM14970H : null;
        if (abstractC10469w == null) {
            AbstractC10469w abstractC10469wM14970H2 = getAdapter().m14970H();
            abstractC10469w = abstractC10469wM14970H2 instanceof C10577L ? (C10577L) abstractC10469wM14970H2 : null;
        }
        return (abstractC10469w == null || getAdapter().f38075f.f38079a.m2125b(abstractC10469w.f38181a) == null) ? false : true;
    }

    /* JADX INFO: renamed from: isHeaderExpanded, reason: from getter */
    public final boolean getIsHeaderExpanded() {
        return this.isHeaderExpanded;
    }

    /* JADX INFO: renamed from: isInSearchMode, reason: from getter */
    public final boolean getIsInSearchMode() {
        return this.isInSearchMode;
    }

    /* JADX INFO: renamed from: isLoadingMoreSearchResults, reason: from getter */
    public final boolean getIsLoadingMoreSearchResults() {
        return this.isLoadingMoreSearchResults;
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
        if (item != null) {
            this.playlistPageViewController.m16074X(item);
        } else {
            postError();
        }
        putBackSwipedItem(position);
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        this.mVisibilityTracker.mo14696a(recyclerView);
        RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.f33596b0 = true;
        }
    }

    @Override // p160Ha.InterfaceC1910a
    public void onDeleteFromLibraryItemActionSwiped(MediaEntity item, int position) {
        Long persistentId;
        int i10 = position - 1;
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        if (item != null) {
            item.getPersistentId();
        }
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
            postError();
        } else if (item != null) {
            Playlist playlist = this.playlist;
            boolean z10 = false;
            if (playlist == null || !playlist.canRemoveItems() || i10 < 0) {
                Playlist playlist2 = this.playlist;
                if (playlist2 == null || !playlist2.isFavoritePlaylist()) {
                    ActivityC18198i activityC18198i = this.context;
                    if (!C11721s.m15945g(activityC18198i instanceof BaseActivity ? (BaseActivity) activityC18198i : null, item, this.callbacks.mo27819j().getLaunchMode() == 1, true)) {
                        C21062E c21062e = this.playlistPageViewController;
                        Playlist playlist3 = this.playlist;
                        c21062e.m16075Y(item, playlist3 != null ? playlist3.getId() : null, false);
                    }
                } else {
                    C21062E c21062e2 = this.playlistPageViewController;
                    Playlist playlist4 = this.playlist;
                    c21062e2.m16075Y(item, playlist4 != null ? playlist4.getId() : null, true);
                }
            } else {
                Playlist playlist5 = this.playlist;
                LibraryAttributes libraryAttributes = playlist5 != null ? playlist5.getLibraryAttributes() : null;
                C19981l.m26523e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                ((PlaylistLibraryAttributes) libraryAttributes).getCanRemoveItems();
                Playlist playlist6 = this.playlist;
                if (playlist6 == null || (persistentId = playlist6.getPersistentId()) == null) {
                    C21062E c21062e3 = this.playlistPageViewController;
                    Playlist playlist7 = this.playlist;
                    c21062e3.m16075Y(item, playlist7 != null ? playlist7.getId() : null, false);
                } else {
                    long jLongValue = persistentId.longValue();
                    C21062E c21062e4 = this.playlistPageViewController;
                    Playlist playlist8 = this.playlist;
                    String id2 = playlist8 != null ? playlist8.getId() : null;
                    C19981l.m26522d(id2);
                    c21062e4.getClass();
                    if (item.getLibraryAttributes() != null && item.getLibraryAttributes().getIsDownloaded()) {
                        z10 = true;
                    }
                    if (c21062e4.m16067K() != null) {
                        if (z10 && MediaTransferService.f50588f == MediaTransferService.EnumC14813b.ONGOING) {
                            BaseActivity baseActivityM16067K = c21062e4.m16067K();
                            C11378b.c cVar = new C11378b.c();
                            cVar.f41406a = c21062e4.m16067K().getResources().getString(R.string.move_offline_assets_while_removing_alert_title);
                            cVar.f41407b = MediaTransferService.f50587e == EnumC12368g.SDCARD ? c21062e4.m16067K().getResources().getString(R.string.move_offline_assets_to_sdcard_while_removing_alert_message) : c21062e4.m16067K().getResources().getString(R.string.move_offline_assets_to_device_while_removing_alert_message);
                            baseActivityM16067K.mo15647l0(cVar);
                        } else if (z10) {
                            BaseActivity baseActivityM16067K2 = c21062e4.m16067K();
                            ArrayList<C11378b.d> arrayList = new ArrayList<>(2);
                            C11378b.e eVar = C11378b.e.VERTICAL;
                            String string = baseActivityM16067K2.getString(R.string.delete_confirmation_dialog_message_downloaded_removed_from_playlist);
                            arrayList.add(new C11378b.d(baseActivityM16067K2.getString(R.string.remove_from_this_playlist), new ViewOnClickListenerC11661d(id2, jLongValue, item, i10)));
                            C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(baseActivityM16067K2.getString(R.string.cancel), null));
                            cVarM3638d.f41407b = string;
                            cVarM3638d.f41408c = arrayList;
                            cVarM3638d.f41409d = true;
                            if (eVar != null) {
                                cVarM3638d.f41411f = eVar;
                            }
                            baseActivityM16067K2.mo15647l0(cVarM3638d);
                        }
                    }
                }
            }
        }
        putBackSwipedItem(position);
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        this.mVisibilityTracker.mo14697c(recyclerView);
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

    public final void onDragOverScroll(final int dy) {
        AbstractC10467u abstractC10467u;
        if (dy >= 0 || !this.isHeaderExpanded || getAdapter().f38124l <= 0) {
            return;
        }
        AbstractC10469w abstractC10469wM14970H = getAdapter().m14970H();
        C10577L c10577l = abstractC10469wM14970H instanceof C10577L ? (C10577L) abstractC10469wM14970H : null;
        if (c10577l != null) {
            C10392J c10392jM2125b = getAdapter().f38075f.f38079a.m2125b(c10577l.f38181a);
            if (c10392jM2125b != null) {
                c10392jM2125b.m14895s();
                abstractC10467u = c10392jM2125b.f37989w;
            } else {
                abstractC10467u = null;
            }
            AbstractC10432l.a aVar = abstractC10467u instanceof AbstractC10432l.a ? (AbstractC10432l.a) abstractC10467u : null;
            ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
            final AbstractC22077M3 abstractC22077M3 = viewDataBinding instanceof AbstractC22077M3 ? (AbstractC22077M3) viewDataBinding : null;
            if (abstractC22077M3 != null) {
                abstractC22077M3.f72199g0.post(new Runnable() { // from class: o7.O
                    @Override // java.lang.Runnable
                    public final void run() {
                        PlaylistPageController.onDragOverScroll$lambda$149$lambda$148$lambda$147(abstractC22077M3, dy);
                    }
                });
            }
        }
    }

    public final void onDragOverScrollEnded() {
        AbstractC10467u abstractC10467u;
        int iIntValue;
        int i10;
        long jM29135c;
        if (getAdapter().f38124l > 0) {
            AbstractC10469w abstractC10469wM14970H = getAdapter().m14970H();
            C10577L c10577l = abstractC10469wM14970H instanceof C10577L ? (C10577L) abstractC10469wM14970H : null;
            if (c10577l != null) {
                C10392J c10392jM2125b = getAdapter().f38075f.f38079a.m2125b(c10577l.f38181a);
                if (c10392jM2125b != null) {
                    c10392jM2125b.m14895s();
                    abstractC10467u = c10392jM2125b.f37989w;
                } else {
                    abstractC10467u = null;
                }
                AbstractC10432l.a aVar = abstractC10467u instanceof AbstractC10432l.a ? (AbstractC10432l.a) abstractC10467u : null;
                ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
                AbstractC22077M3 abstractC22077M3 = viewDataBinding instanceof AbstractC22077M3 ? (AbstractC22077M3) viewDataBinding : null;
                if (abstractC22077M3 != null) {
                    ConstraintLayout constraintLayout = abstractC22077M3.f72199g0;
                    Object tag = constraintLayout.getTag(R.id.original_height);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    if (num == null || constraintLayout.getHeight() <= (iIntValue = num.intValue())) {
                        return;
                    }
                    ArrayList arrayListM14392v = C10076o.m14392v(ObjectAnimator.ofInt(constraintLayout, HEIGHT_PROPERTY, constraintLayout.getHeight(), iIntValue));
                    View[] viewArr = {abstractC22077M3.f72198f0, abstractC22077M3.f72194b0, abstractC22077M3.f72192Z, abstractC22077M3.f72206n0.f31017d, abstractC22077M3.f72196d0, abstractC22077M3.f72207o0.f31017d};
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < 6) {
                        View view = viewArr[i11];
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
                        C19981l.m26522d(view);
                        if (view.getVisibility() == 0) {
                            i10 = i12 + 1;
                            jM29135c = C22829a.m29135c((1 - (i12 / 10.0f)) * STAGGERED_OVERSCROLL_END_ANIM_START_DELAY * i12);
                        } else {
                            i10 = i12;
                            jM29135c = 0;
                        }
                        objectAnimatorOfFloat.setStartDelay(jM29135c);
                        arrayListM14392v.add(objectAnimatorOfFloat);
                        i11++;
                        i12 = i10;
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(arrayListM14392v);
                    animatorSet.setDuration(HEADER_ANIMATION_DURATION);
                    animatorSet.setInterpolator(new OvershootInterpolator(OVERSCROLL_OVERSHOOT_TENSION));
                    animatorSet.start();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    public final void onOptionSelectedToolbar(Playlist playlistCollection, int menuItemId, Integer launchMode) {
        boolean z10;
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity mediaEntity;
        if (playlistCollection != null && menuItemId == R.id.action_more) {
            Map<String, Relationship> relationships = playlistCollection.getRelationships();
            String id2 = (relationships == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null || (mediaEntity = (MediaEntity) C10075n.m14359S(entities)) == null) ? null : mediaEntity.getId();
            boolean zIsFavoritePlaylist = playlistCollection.isFavoritePlaylist();
            Bundle bundle = this.arguments;
            boolean z11 = bundle != null ? bundle.getBoolean("intent_key_is_playlist_public", false) : false;
            LibraryAttributes libraryAttributes = playlistCollection.getLibraryAttributes();
            if (libraryAttributes != null) {
                z10 = libraryAttributes.getIsPublic();
            }
            boolean z12 = z11 | z10;
            Bundle bundle2 = new Bundle();
            if (zIsFavoritePlaylist) {
                if (z12) {
                    bundle2.putString("ARGS_METRICS_TARGET_ID", id2);
                } else {
                    bundle2.putString("ARGS_METRICS_TARGET_ID", "FavoriteSongs");
                }
            }
            EnumC13331b.m16923v(this.context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.ACTION_SHEET, playlistCollection.getId(), null);
            this.playlistPageViewController.mo2721q(playlistCollection, new View(this.context), 0, bundle2);
        }
    }

    @Override // p160Ha.InterfaceC1910a
    public void onPlayNextItemActionSwiped(MediaEntity item, int position) {
        Playlist playlist;
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        if (item != null) {
            item.getPersistentId();
        }
        if (item == null || (playlist = this.playlist) == null) {
            postError();
        } else {
            this.playlistPageViewController.m16082e0(item, playlist);
        }
        putBackSwipedItem(position);
    }

    public final void pauseMotion() {
        this.mMotionMgrRegistry.mo10403c();
    }

    public final void restartMotion() {
        this.mVisibilityTracker.m14899b();
        this.mVisibilityTracker.m14900d(true);
    }

    public final void setHasNoSearchResults(boolean z10) {
        this.hasNoSearchResults = z10;
    }

    public final void setHeaderAnimating(boolean z10) {
        this.isHeaderAnimating = z10;
    }

    public final void setHeaderExpanded(boolean z10) {
        this.isHeaderExpanded = z10;
    }

    public final void setInSearchMode(boolean z10) {
        this.isInSearchMode = z10;
    }

    public final void setLoadingMoreSearchResults(boolean z10) {
        this.isLoadingMoreSearchResults = z10;
    }

    public final void setPageData(MediaApiResponse mediaApiResponse) {
        this.pageData = mediaApiResponse;
    }

    public final void setPlaylist(Playlist playlist) {
        this.playlist = playlist;
    }

    public final void setSoftKeyboardVisibleHeight(int i10) {
        this.softKeyboardVisibleHeight = i10;
    }

    public final void setSuggestedItems$app_fuseRelease(List<? extends MediaEntity> list) {
        this.suggestedItems = list;
    }

    public final void shareItem(Context context, CollectionItemView item, String shareTitle) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(item, "item");
        C19981l.m26525g(shareTitle, "shareTitle");
        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
        HashMap map = new HashMap();
        map.put("kind", EnumC13331b.m16918q(item));
        EnumC13331b.m16921t(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SHARE, item.getId(), null, null, map);
        this.playlistPageViewController.m16085j0(context, item, shareTitle, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaylistPageController(ActivityC18198i context, InterfaceC21058A callbacks, InterfaceC10717b addMusicCallback, C10746b playlistPresenter, FloatingElementsViewModel floatingElementsViewModel, Bundle bundle) {
        super(null, null, PAGE_LIST_PLAYLIST_ITEM_DIFF_CALLBACK, 3, null);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(callbacks, "callbacks");
        C19981l.m26525g(addMusicCallback, "addMusicCallback");
        C19981l.m26525g(playlistPresenter, "playlistPresenter");
        C19981l.m26525g(floatingElementsViewModel, "floatingElementsViewModel");
        this.context = context;
        this.callbacks = callbacks;
        this.addMusicCallback = addMusicCallback;
        this.playlistPresenter = playlistPresenter;
        this.floatingElementsViewModel = floatingElementsViewModel;
        this.arguments = bundle;
        this.STANDARD_SWOOSH_ITEMS_COLUMN_COUNT = context.getResources().getInteger(R.integer.grid_b_column_count);
        this.PROFILE_SWOOSH_ITEMS_COLUMN_COUNT = context.getResources().getInteger(R.integer.grid_c_column_count);
        this.contributors = "contributors";
        this.playlistPageViewController = new C21062E(context);
        this.isHeaderExpanded = true;
        this.isHeaderExpandRequested = true;
        this.headerLiveImageUrls = new MutableLiveData<>();
        this.mVisibilityTracker = new C10395M();
        this.mMotionMgrRegistry = new C7943b();
        this.endSpacing = context.getResources().getDimensionPixelSize(R.dimen.endMargin);
        this.itemSpacing = context.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_item_spacing_gutter);
        this.peek = context.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_peek);
        setDebugLoggingEnabled(true);
        callbacks.getViewLifecycleOwner().getLifecycle().mo12769a(new C10716a());
    }

    @Override // com.airbnb.epoxy.paging.PagedListEpoxyController
    public AbstractC10469w<?> buildItemModel(int currentPosition, MediaEntity item) {
        if (item == null || C19981l.m26521c(item.getId(), MEDIA_ENTITY_EMPTY_ID)) {
            C21865i c21865i = new C21865i();
            c21865i.m14990r(Integer.valueOf(currentPosition));
            return c21865i;
        }
        if (item.getAttributes() != null) {
            return addTrackModel(item, currentPosition);
        }
        item.getId();
        C21865i c21865i2 = new C21865i();
        c21865i2.m14990r(Integer.valueOf(currentPosition));
        return c21865i2;
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10732q implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f39705b;

        public C10732q(boolean z10) {
            this.f39705b = z10;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            boolean z10 = this.f39705b;
            PlaylistPageController playlistPageController = PlaylistPageController.this;
            playlistPageController.setHeaderExpanded(z10);
            playlistPageController.setHeaderAnimating(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$t */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10735t implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC22026J3 f39714a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ObjectAnimator f39715b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ValueAnimator f39716c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ObjectAnimator f39717d;

        public C10735t(AbstractC22026J3 abstractC22026J3, ObjectAnimator objectAnimator, ValueAnimator valueAnimator, ObjectAnimator objectAnimator2) {
            this.f39714a = abstractC22026J3;
            this.f39715b = objectAnimator;
            this.f39716c = valueAnimator;
            this.f39717d = objectAnimator2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            AbstractC22026J3 abstractC22026J3 = this.f39714a;
            abstractC22026J3.f71940i0.post(new RunnableC10734s(abstractC22026J3, this.f39715b, this.f39716c, this.f39717d));
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$x */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10739x implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC22077M3 f39729a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ObjectAnimator f39730b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ObjectAnimator f39731c;

        public C10739x(AbstractC22077M3 abstractC22077M3, ObjectAnimator objectAnimator, ObjectAnimator objectAnimator2) {
            this.f39729a = abstractC22077M3;
            this.f39730b = objectAnimator;
            this.f39731c = objectAnimator2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            AbstractC22077M3 abstractC22077M3 = this.f39729a;
            abstractC22077M3.f72199g0.post(new RunnableC10738w(abstractC22077M3, this.f39730b, this.f39731c));
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTrackModel$lambda$91$lambda$90$lambda$88(View view) {
    }
}
