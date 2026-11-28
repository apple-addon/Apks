package com.apple.android.music.collection.mediaapi.controller;

import C3.C0993k;
import Ck.C1031p;
import I.B0;
import I3.C1300v;
import J3.C1363u;
import J3.C1366x;
import J4.C1416j1;
import J4.T1;
import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.S;
import O4.Q;
import Qj.C1822a0;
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
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.L;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.M;
import com.airbnb.epoxy.b0;
import com.airbnb.epoxy.h0;
import com.airbnb.epoxy.paging.PagedListEpoxyController;
import com.airbnb.epoxy.q0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C1;
import com.apple.android.music.C3843p;
import com.apple.android.music.D0;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.F0;
import com.apple.android.music.I1;
import com.apple.android.music.K;
import com.apple.android.music.L0;
import com.apple.android.music.P;
import com.apple.android.music.R;
import com.apple.android.music.Z;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.collection.mediaapi.viewmodel.C3348b;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.commerce.fragments.ViewOnClickListenerC3384s;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.common.N;
import com.apple.android.music.common.ReactionsFragment;
import com.apple.android.music.common.actionsheet.C3427s;
import com.apple.android.music.common.actionsheet.ViewOnClickListenerC3410b;
import com.apple.android.music.common.actionsheet.ViewOnClickListenerC3411c;
import com.apple.android.music.common.actionsheet.ViewOnClickListenerC3412d;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.activity.ViewOnClickListenerC3439e;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.EditorsTextParagraph;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.common.views.ViewOnClickListenerC3543h0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.Q0;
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
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ColorInfo;
import com.apple.android.music.model.CoverArtworkRecipe;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.p1;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.profiles.C4021m;
import com.apple.android.music.q1;
import com.apple.android.music.settings.services.MediaTransferService;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.EnumC4181w0;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.J;
import com.apple.android.music.utils.f1;
import com.apple.android.music.v1;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.flexbox.FlexboxLayout;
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
import kotlin.jvm.internal.C5263g;
import p202ja.C5107c;
import p202ja.C5143u0;
import p258m7.f;
import p312p1.AbstractC5643a;
import p312p1.i1;
import p337q7.d;
import p337q7.e;
import p338q8.AbstractC5848cf;
import p338q8.AbstractC6019n0;
import p338q8.AbstractC6020n1;
import p338q8.AbstractC6067pe;
import p338q8.AbstractC6121t1;
import p338q8.AbstractC6173w2;
import p338q8.E2;
import p338q8.J3;
import p338q8.M3;
import p338q8.Me;
import p338q8.Qb;
import p338q8.W2;
import p338q8.X3;
import p453w7.c0;
import p468x2.ViewTreeObserverOnPreDrawListenerC6775t;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000î\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\b\u0007\u0018\u0000 \u0098\u00022\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0004\u0099\u0002\u009a\u0002B;\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0015J%\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u00020\u00132\u0010\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b&\u0010%J+\u0010+\u001a\u00020\u00132\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010)\u001a\u00020\u00182\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b+\u0010,J!\u0010.\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b0\u0010/J!\u00101\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b1\u0010/J!\u00102\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b2\u0010/J!\u00103\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b3\u0010/J\u0015\u00105\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u0018¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0013¢\u0006\u0004\b7\u0010\u0015J\r\u00109\u001a\u000208¢\u0006\u0004\b9\u0010:J-\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010;\u001a\u0002082\b\b\u0002\u0010=\u001a\u00020<2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>¢\u0006\u0004\bA\u0010BJ%\u0010G\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020C2\u0006\u0010\u001a\u001a\u00020D2\u0006\u0010F\u001a\u00020E¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u000208H\u0016¢\u0006\u0004\bI\u0010:J1\u0010P\u001a\u00020N2\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020\u00182\u0006\u0010M\u001a\u00020\u00182\n\b\u0002\u0010O\u001a\u0004\u0018\u00010N¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u000208H\u0002¢\u0006\u0004\bR\u0010:J!\u0010S\u001a\u0002082\u0010\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001eH\u0002¢\u0006\u0004\bS\u0010TJ!\u0010U\u001a\u0002082\u0010\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001eH\u0002¢\u0006\u0004\bU\u0010TJ!\u0010V\u001a\u0002082\u0010\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001eH\u0002¢\u0006\u0004\bV\u0010TJ\u0019\u0010Y\u001a\u0004\u0018\u00010X2\u0006\u0010W\u001a\u00020'H\u0002¢\u0006\u0004\bY\u0010ZJ!\u0010\\\u001a\u00020\u00132\u0006\u0010W\u001a\u00020'2\b\u0010[\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\b\\\u0010]J+\u0010b\u001a\u00020\u00132\u0006\u0010_\u001a\u00020^2\b\u0010`\u001a\u0004\u0018\u00010E2\b\u0010a\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\bb\u0010cJ'\u0010d\u001a\u00020\u0013*\u00020^2\b\u0010`\u001a\u0004\u0018\u00010E2\b\u0010a\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\bd\u0010cJ5\u0010k\u001a\u0004\u0018\u00010E2\u0006\u0010f\u001a\u00020e2\b\u0010g\u001a\u0004\u0018\u00010E2\b\u0010i\u001a\u0004\u0018\u00010h2\u0006\u0010j\u001a\u000208H\u0002¢\u0006\u0004\bk\u0010lJ)\u0010n\u001a\u00020\u00132\u0006\u0010W\u001a\u00020'2\b\u0010m\u001a\u0004\u0018\u00010E2\u0006\u0010f\u001a\u00020eH\u0002¢\u0006\u0004\bn\u0010oJ'\u0010q\u001a\u0002082\u0006\u0010W\u001a\u00020'2\u0006\u0010m\u001a\u00020E2\u0006\u0010p\u001a\u00020eH\u0002¢\u0006\u0004\bq\u0010rJ\u000f\u0010s\u001a\u000208H\u0002¢\u0006\u0004\bs\u0010:J\u0017\u0010u\u001a\u0002082\u0006\u0010t\u001a\u00020\u0002H\u0002¢\u0006\u0004\bu\u0010vJ9\u0010z\u001a\"\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\u0006\u0012\u0004\u0018\u00010E0y\u0018\u00010\u001e2\b\u0010x\u001a\u0004\u0018\u00010wH\u0002¢\u0006\u0004\bz\u0010{J\u0011\u0010|\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0004\b|\u0010}J&\u0010\u0080\u0001\u001a\u00020\u00132\n\u0010~\u001a\u0006\u0012\u0002\b\u00030\u001b2\u0006\u0010\u007f\u001a\u00020>H\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0013\u0010\u0082\u0001\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0005\b\u0082\u0001\u0010}J'\u0010\u0084\u0001\u001a\u0006\u0012\u0002\b\u00030\u001b2\u0006\u0010\u001a\u001a\u00020\u00022\u0007\u0010\u0083\u0001\u001a\u00020\u0018H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0019\u0010\u0086\u0001\u001a\u0002082\u0006\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0005\b\u0086\u0001\u0010vJ\u0011\u0010\u0087\u0001\u001a\u000208H\u0002¢\u0006\u0005\b\u0087\u0001\u0010:J\u0011\u0010\u0088\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u0088\u0001\u0010\u0015J\u0011\u0010\u0089\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u0089\u0001\u0010\u0015J\u0011\u0010\u008a\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u008a\u0001\u0010\u0015J\u0012\u0010\u008b\u0001\u001a\u00020<H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001b\u0010\u008e\u0001\u001a\u00020\u00132\u0007\u0010K\u001a\u00030\u008d\u0001H\u0002¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J5\u0010\u0091\u0001\u001a\u00020\u00132\u0010\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001e2\u0006\u0010W\u001a\u00020'2\u0007\u0010\u0090\u0001\u001a\u000208H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J5\u0010\u0096\u0001\u001a\u00020\u00132\u0007\u0010\u0093\u0001\u001a\u00020E2\u0006\u0010K\u001a\u00020w2\u0006\u0010W\u001a\u00020'2\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0002¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u001a\u0010\u0098\u0001\u001a\u0002082\u0006\u0010K\u001a\u00020wH\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J#\u0010\u009a\u0001\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020\u0018H\u0002¢\u0006\u0005\b\u009a\u0001\u0010/J\u001c\u0010\u009b\u0001\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J#\u0010\u009e\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u009d\u00012\u0006\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u001a\u0010 \u0001\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0006\b \u0001\u0010\u009c\u0001J\u0019\u0010¡\u0001\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u0018H\u0002¢\u0006\u0005\b¡\u0001\u00106J\u0011\u0010¢\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b¢\u0001\u0010\u0015J-\u0010¤\u0001\u001a\u00020@2\u0006\u0010;\u001a\u0002082\u0007\u0010\u007f\u001a\u00030£\u00012\b\b\u0002\u0010=\u001a\u00020<H\u0002¢\u0006\u0006\b¤\u0001\u0010¥\u0001J/\u0010§\u0001\u001a\u0004\u0018\u00010@2\u0006\u0010;\u001a\u0002082\u0007\u0010\u007f\u001a\u00030¦\u00012\b\b\u0002\u0010=\u001a\u00020<H\u0002¢\u0006\u0006\b§\u0001\u0010¨\u0001J$\u0010«\u0001\u001a\u00020\u00132\u0007\u0010K\u001a\u00030©\u00012\u0007\u0010ª\u0001\u001a\u000208H\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J$\u0010\u00ad\u0001\u001a\u00020\u00132\u0007\u0010K\u001a\u00030©\u00012\u0007\u0010ª\u0001\u001a\u000208H\u0002¢\u0006\u0006\b\u00ad\u0001\u0010¬\u0001J(\u0010°\u0001\u001a\u00020\u00132\u0006\u0010W\u001a\u00020'2\f\b\u0002\u0010¯\u0001\u001a\u0005\u0018\u00010®\u0001H\u0002¢\u0006\u0006\b°\u0001\u0010±\u0001J\u001c\u0010´\u0001\u001a\u00030³\u00012\u0007\u0010²\u0001\u001a\u000208H\u0002¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u0011\u0010¶\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b¶\u0001\u0010\u0015J/\u0010º\u0001\u001a\u00020\u00132\b\u0010·\u0001\u001a\u00030\u008d\u00012\b\u0010¸\u0001\u001a\u00030\u008d\u00012\u0007\u0010¹\u0001\u001a\u000208H\u0002¢\u0006\u0006\bº\u0001\u0010»\u0001J/\u0010½\u0001\u001a\u00030¼\u00012\b\u0010·\u0001\u001a\u00030\u008d\u00012\b\u0010¸\u0001\u001a\u00030\u008d\u00012\u0006\u0010;\u001a\u000208H\u0002¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u001d\u0010¿\u0001\u001a\u0004\u0018\u0001082\u0007\u0010\u0093\u0001\u001a\u00020EH\u0002¢\u0006\u0006\b¿\u0001\u0010À\u0001R\u0015\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0006\u0010Á\u0001R\u0015\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010Â\u0001R\u0015\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\n\u0010Ã\u0001R\u001a\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\u000f\n\u0005\b\f\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010Ç\u0001R\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010È\u0001R\u0017\u0010É\u0001\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\u0017\u0010Ë\u0001\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010Ê\u0001R\u0017\u0010Ì\u0001\u001a\u00020E8\u0002X\u0082D¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u0018\u0010Ï\u0001\u001a\u00030Î\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R)\u0010W\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bW\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R,\u0010×\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b×\u0001\u0010Ø\u0001\u001a\u0006\bÙ\u0001\u0010Ú\u0001\"\u0006\bÛ\u0001\u0010Ü\u0001R0\u0010Ý\u0001\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÝ\u0001\u0010Þ\u0001\u001a\u0006\bß\u0001\u0010à\u0001\"\u0005\bá\u0001\u0010!R\u001b\u0010â\u0001\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R(\u0010¹\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¹\u0001\u0010ä\u0001\u001a\u0005\b¹\u0001\u0010:\"\u0006\bå\u0001\u0010æ\u0001R(\u0010ç\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bç\u0001\u0010ä\u0001\u001a\u0005\bè\u0001\u0010:\"\u0006\bé\u0001\u0010æ\u0001R(\u0010ê\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bê\u0001\u0010Ê\u0001\u001a\u0006\bë\u0001\u0010ì\u0001\"\u0005\bí\u0001\u00106R(\u0010î\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bî\u0001\u0010ä\u0001\u001a\u0005\bî\u0001\u0010:\"\u0006\bï\u0001\u0010æ\u0001R(\u0010ð\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bð\u0001\u0010ä\u0001\u001a\u0005\bð\u0001\u0010:\"\u0006\bñ\u0001\u0010æ\u0001R(\u0010ò\u0001\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bò\u0001\u0010ä\u0001\u001a\u0005\bò\u0001\u0010:\"\u0006\bó\u0001\u0010æ\u0001R\u0019\u0010ô\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0001\u0010ä\u0001R(\u0010ö\u0001\u001a\u0011\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u000208\u0018\u00010õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R%\u0010ú\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020E0ù\u00010ø\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u0018\u0010ý\u0001\u001a\u00030ü\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001R\u0018\u0010\u0080\u0002\u001a\u00030ÿ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0081\u0002R\u0019\u0010\u0082\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010ä\u0001R\u001c\u0010\u0084\u0002\u001a\u0005\u0018\u00010\u0083\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010\u0085\u0002R\u001b\u0010\u0086\u0002\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0087\u0002R\u001b\u0010\u0088\u0002\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010\u0089\u0002R\u001c\u0010\u008b\u0002\u001a\u0005\u0018\u00010\u008a\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0002\u0010\u008c\u0002R\u0017\u0010\u008d\u0002\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0002\u0010Ê\u0001R\u0017\u0010\u008e\u0002\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0002\u0010Ê\u0001R\u0017\u0010\u008f\u0002\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0002\u0010Ê\u0001R\u0018\u0010\u0092\u0002\u001a\u00030\u008a\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0090\u0002\u0010\u0091\u0002R\u0016\u0010\u0093\u0002\u001a\u0002088BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0093\u0002\u0010:R\u0017\u0010\u0095\u0002\u001a\u00020\u00188BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0094\u0002\u0010ì\u0001R\u0018\u0010\u0097\u0002\u001a\u00030\u008a\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0096\u0002\u0010\u0091\u0002¨\u0006\u009f\u0002²\u0006\u000e\u0010\u009c\u0002\u001a\u00030\u009b\u00028\nX\u008a\u0084\u0002²\u0006,\u0010\u009e\u0002\u001a!\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\u0006\u0012\u0004\u0018\u00010E0y0\u009d\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u009c\u0002\u001a\u00030\u009b\u00028\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;", "Lcom/airbnb/epoxy/paging/PagedListEpoxyController;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "LHa/a;", "Lc8/j;", "Le/i;", "context", "Lo7/A;", "callbacks", "Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;", "addMusicCallback", "Lcom/apple/android/music/collection/mediaapi/controller/b;", "playlistPresenter", "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "floatingElementsViewModel", "Landroid/os/Bundle;", "arguments", "<init>", "(Le/i;Lo7/A;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Landroid/os/Bundle;)V", "", "pauseMotion", "()V", "restartMotion", "clearCachedHeader", "", "currentPosition", LookupType.ITEM, "Lcom/airbnb/epoxy/w;", "buildItemModel", "(ILcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/airbnb/epoxy/w;", "", "models", "addModels", "(Ljava/util/List;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "Lcom/apple/android/music/mediaapi/models/Playlist;", "playlistCollection", "menuItemId", "launchMode", "onOptionSelectedToolbar", "(Lcom/apple/android/music/mediaapi/models/Playlist;ILjava/lang/Integer;)V", "position", "onAddToLibraryItemActionSwiped", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "onDownloadItemActionSwiped", "onDeleteFromLibraryItemActionSwiped", "onPlayNextItemActionSwiped", "onAddToQueueItemActionSwiped", "dy", "onDragOverScroll", "(I)V", "onDragOverScrollEnded", "", "isHeaderBound", "()Z", "isExpand", "", "animDuration", "Landroidx/databinding/ViewDataBinding;", "headerBinding", "Landroid/animation/Animator;", "animateHeader", "(ZJLandroidx/databinding/ViewDataBinding;)Landroid/animation/Animator;", "Landroid/content/Context;", "Lcom/apple/android/music/model/CollectionItemView;", "", "shareTitle", "shareItem", "(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)V", "isBuildingModelsInProgress", "Landroid/view/ViewGroup;", "view", "width", "height", "Landroid/graphics/Bitmap;", "composeBitmap", "getBitmapFromLayoutWithComposeView", "(Landroid/view/ViewGroup;IILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "isPlaylistEditable", "shouldAddNoResultsModel", "(Ljava/util/List;)Z", "isEmptyFavoritePlaylist", "isEmptyItem", Relationship.PLAYLIST_RELATIONSHIP_KEY, "Lcom/airbnb/epoxy/l;", "addHeaderModel", "(Lcom/apple/android/music/mediaapi/models/Playlist;)Lcom/airbnb/epoxy/l;", "flavorArtworkToken", "loadUserPlaylistArtworkForTablet", "(Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/String;)V", "Landroid/view/TextureView;", "videoTexture", "videoAssetUrl", "playlistName", "startCatalogHeaderMotionIfNeeded", "(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V", "createAndAssignMotionManager", "Lcom/apple/android/music/model/ArtworkVariantType;", "artworkTokenFlavor", "libraryArtworkToken", "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;", "editorialVideo", "isMotionEnabled", "getMotionAssetUrl", "(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Z)Ljava/lang/String;", PersonalSocialProfile.Attribute.ARTWORK_TOKEN, "populateNonUberArtwork", "(Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V", "variant", "isArtworkCached", "(Lcom/apple/android/music/mediaapi/models/Playlist;Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Z", "hasCollabData", "mediaEntity", "mediaEntityHasCollabAttributes", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "collabRelationship", "Lai/u;", "getProfileImageAttributes", "(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Ljava/util/List;", "getSubtitle", "()Ljava/lang/String;", "boundModel", "binding", "checkPendingRestoreHeader", "(Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V", "getNotes", "pos", "addTrackModel", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)Lcom/airbnb/epoxy/w;", "isItemAvailable", "shouldShowTrackPosition", "addBottomLoadingModel", "showEmptyFavoritePlaylistMessage", "addNoSearchResultsModel", "getPlaylistDurationInMillis", "()J", "Landroid/view/View;", "centerViewInRemainingScreenSpace", "(Landroid/view/View;)V", "forceSquare", "addFooterModel", "(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/Playlist;Z)V", "key", "Lm7/j;", TtmlNode.TAG_STYLE, "addExtraSection", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/Playlist;Lm7/j;)V", "showSeeAll", "(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z", "onSwipeItem", "getPlaylistItemIndex", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "", "getIndexesMapForItem", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/Set;", "getItemIndexWithFormerIds", "putBackSwipedItem", "postError", "Lq8/J3;", "animateNonUberHeader", "(ZLq8/J3;J)Landroid/animation/Animator;", "Lq8/M3;", "animateUberHeader", "(ZLq8/M3;J)Landroid/animation/Animator;", "Landroid/widget/ImageView;", "isCurrentlyInSearchMode", "animateSearchWidgetIcon", "(Landroid/widget/ImageView;Z)V", "setSearchWidgetIcon", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "savedCoverRecipe", "createArtworkRecipeCover", "(Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/model/CoverArtworkRecipe;)V", "passPlaylistParam", "Landroid/view/View$OnClickListener;", "createPlaybackButtonClickListener", "(Z)Landroid/view/View$OnClickListener;", "handlePlaylistActionButtonClick", "regularButtons", "searchButtons", "isInSearchMode", "setPlaybackButtonsState", "(Landroid/view/View;Landroid/view/View;Z)V", "Landroid/animation/ValueAnimator;", "createPlaybackButtonCrossFadeAnimation", "(Landroid/view/View;Landroid/view/View;Z)Landroid/animation/ValueAnimator;", "isDirectlyRelatedContentSection", "(Ljava/lang/String;)Ljava/lang/Boolean;", "Le/i;", "Lo7/A;", "Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;", "Lcom/apple/android/music/collection/mediaapi/controller/b;", "getPlaylistPresenter", "()Lcom/apple/android/music/collection/mediaapi/controller/b;", "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "Landroid/os/Bundle;", "STANDARD_SWOOSH_ITEMS_COLUMN_COUNT", "I", "PROFILE_SWOOSH_ITEMS_COLUMN_COUNT", "contributors", "Ljava/lang/String;", "Lo7/E;", "playlistPageViewController", "Lo7/E;", "Lcom/apple/android/music/mediaapi/models/Playlist;", "getPlaylist", "()Lcom/apple/android/music/mediaapi/models/Playlist;", "setPlaylist", "(Lcom/apple/android/music/mediaapi/models/Playlist;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "pageData", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getPageData", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "setPageData", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "suggestedItems", "Ljava/util/List;", "getSuggestedItems$app_fuseRelease", "()Ljava/util/List;", "setSuggestedItems$app_fuseRelease", "currentlyPreviewingSuggestedItem", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Z", "setInSearchMode", "(Z)V", "hasNoSearchResults", "getHasNoSearchResults", "setHasNoSearchResults", "softKeyboardVisibleHeight", "getSoftKeyboardVisibleHeight", "()I", "setSoftKeyboardVisibleHeight", "isLoadingMoreSearchResults", "setLoadingMoreSearchResults", "isHeaderExpanded", "setHeaderExpanded", "isHeaderAnimating", "setHeaderAnimating", "isHeaderExpandRequested", "Lkotlin/Pair;", "mPendingRestorePropertiesHeader", "Lkotlin/Pair;", "Landroidx/lifecycle/MutableLiveData;", "", "headerLiveImageUrls", "Landroidx/lifecycle/MutableLiveData;", "Lcom/airbnb/epoxy/M;", "mVisibilityTracker", "Lcom/airbnb/epoxy/M;", "LY7/b;", "mMotionMgrRegistry", "LY7/b;", "isUserPlaylistAndEditable", "LNj/r0;", "recipeCoverBitmapCreationJob", "LNj/r0;", "cachedHeader", "Lcom/airbnb/epoxy/l;", "buildPassCollabEnabled", "Ljava/lang/Boolean;", "Lm7/f;", "buildPassColorScheme", "Lm7/f;", "endSpacing", "itemSpacing", "peek", "getColorScheme", "()Lm7/f;", "colorScheme", "isDarkArtwork", "getArtworkBGColor", "artworkBGColor", "getArtworkColorScheme", "artworkColorScheme", "Companion", "e", "b", "Lcom/apple/android/music/common/MainActivityViewModel;", "mainViewModel", "", "profileAttribs", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaylistPageController extends PagedListEpoxyController<MediaEntity> implements Ha.a, p054c8.j {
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
    private final InterfaceC3259b addMusicCallback;
    private final Bundle arguments;
    private Boolean buildPassCollabEnabled;
    private f buildPassColorScheme;
    private AbstractC3235l cachedHeader;
    private final p297o7.A callbacks;
    private final p089e.i context;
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
    private final Y7.b mMotionMgrRegistry;
    private Pair<Long, Boolean> mPendingRestorePropertiesHeader;
    private final M mVisibilityTracker;
    private MediaApiResponse pageData;
    private final int peek;
    private Playlist playlist;
    private final p297o7.E playlistPageViewController;
    private final b playlistPresenter;
    private InterfaceC1721r0 recipeCoverBitmapCreationJob;
    private int softKeyboardVisibleHeight;
    private List<? extends MediaEntity> suggestedItems;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private static final C3261d PAGE_LIST_PLAYLIST_ITEM_DIFF_CALLBACK = new C3261d();
    private static final C3260c HEIGHT_PROPERTY = new C3260c(Integer.TYPE, "height");

    /* JADX INFO: compiled from: MusicApp */
    public static final class A extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f38499a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public A(p089e.i iVar) {
            super(0);
            this.f38499a = iVar;
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return this.f38499a.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class B implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextureView f38500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y7.d f38501b;

        public B(TextureView textureView, Y7.d dVar) {
            this.f38500a = textureView;
            this.f38501b = dVar;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            TextureView textureView = this.f38500a;
            TextureView.SurfaceTextureListener surfaceTextureListener = textureView.getSurfaceTextureListener();
            Y7.d dVar = this.f38501b;
            if (surfaceTextureListener == dVar) {
                dVar.f(view.getWidth(), view.getHeight());
                SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
                if (surfaceTexture != null) {
                    dVar.d(surfaceTexture);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$createArtworkRecipeCover$1", f = "PlaylistPageController.kt", l = {3171}, m = "invokeSuspend")
    public static final class C extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p123fc.d f38503b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ E2 f38504c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ PlaylistPageController f38505d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C(p123fc.d dVar, E2 e10, PlaylistPageController playlistPageController, Continuation<? super C> continuation) {
            super(2, continuation);
            this.f38503b = dVar;
            this.f38504c = e10;
            this.f38505d = playlistPageController;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C(this.f38503b, this.f38504c, this.f38505d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f38502a;
            p123fc.d dVar = this.f38503b;
            if (i10 == 0) {
                p020ai.r.b(obj);
                C1822a0 c1822a0 = new C1822a0(dVar.getOnBitmapGenerated());
                this.f38502a = 1;
                obj = Q0.v(c1822a0, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            Bitmap bitmap = (Bitmap) obj;
            String unused = PlaylistPageController.TAG;
            Objects.toString(bitmap);
            E2 e10 = this.f38504c;
            e10.f30564d.setVisibility(8);
            PlaylistPageController playlistPageController = this.f38505d;
            int dimensionPixelSize = playlistPageController.context.getResources().getDimensionPixelSize(R.dimen.artwork_container_size);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, dimensionPixelSize, dimensionPixelSize, false);
            kotlin.jvm.internal.l.f(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
            ConstraintLayout constraintLayout = e10.f69837Y;
            kotlin.jvm.internal.l.e(constraintLayout, "null cannot be cast to non-null type android.view.ViewGroup");
            Bitmap bitmapFromLayoutWithComposeView = playlistPageController.getBitmapFromLayoutWithComposeView(constraintLayout, dimensionPixelSize, dimensionPixelSize, bitmapCreateScaledBitmap);
            dVar.f58088k.setValue(null);
            if (bitmapCreateScaledBitmap != bitmap) {
                bitmapCreateScaledBitmap.recycle();
            }
            bitmap.recycle();
            String strB = c0.b(bitmapFromLayoutWithComposeView, playlistPageController.context, "plCover-" + System.currentTimeMillis() + ".png");
            if (strB != null) {
                playlistPageController.headerLiveImageUrls.postValue(new String[]{strB});
                playlistPageController.callbacks.p(strB);
            }
            bitmapFromLayoutWithComposeView.recycle();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class D implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p277n7.a.C0776a f38506a;

        public D(p277n7.a.C0776a c0776a) {
            this.f38506a = c0776a;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                AbstractC5643a abstractC5643a = this.f38506a.f65771h;
                if (abstractC5643a != null) {
                    int i10 = AbstractC5643a.f67873j;
                    abstractC5643a.a(interfaceC6988n2, 8);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class E extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f38507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f38508b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f38509c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ PlaylistPageController f38510d;

        public E(PlaylistPageController playlistPageController, View view, View view2, boolean z10) {
            this.f38507a = z10;
            this.f38508b = view;
            this.f38509c = view2;
            this.f38510d = playlistPageController;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            this.f38510d.setPlaybackButtonsState(this.f38508b, this.f38509c, !this.f38507a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            if (this.f38507a) {
                this.f38508b.setVisibility(0);
            } else {
                this.f38509c.setVisibility(0);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class F implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f38511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PlaylistPageController f38512b;

        public F(PlaylistPageController playlistPageController, View view) {
            this.f38511a = view;
            this.f38512b = playlistPageController;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f38512b.centerViewInRemainingScreenSpace(this.f38511a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3258a implements androidx.lifecycle.B {
        public C3258a() {
        }

        @L(AbstractC2922u.a.ON_STOP)
        public final void pauseAllMotion() {
            PlaylistPageController.this.pauseMotion();
        }

        @L(AbstractC2922u.a.ON_DESTROY)
        public final void removeSelf() {
            String unused = PlaylistPageController.TAG;
            PlaylistPageController.this.callbacks.getViewLifecycleOwner().getLifecycle().d(this);
        }

        @L(AbstractC2922u.a.ON_START)
        public final void restartMotionOnVisibleCards() {
            PlaylistPageController.this.restartMotion();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC3259b {
        void k0();

        void startAddMusicMode();
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3260c extends Property<View, Integer> {
        @Override // android.util.Property
        public final Integer get(View view) {
            View view2 = view;
            kotlin.jvm.internal.l.g(view2, "view");
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, Integer num) {
            View view2 = view;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(view2, "view");
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = iIntValue;
            view2.setLayoutParams(layoutParams);
            view2.requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3261d extends androidx.recyclerview.widget.m.e<MediaEntity> {
        @Override // androidx.recyclerview.widget.m.e
        public final boolean a(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
            MediaEntity oldItem = mediaEntity;
            MediaEntity newItem = mediaEntity2;
            kotlin.jvm.internal.l.g(oldItem, "oldItem");
            kotlin.jvm.internal.l.g(newItem, "newItem");
            oldItem.equals(newItem);
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:23:0x004e  */
        @Override // androidx.recyclerview.widget.m.e
        public final boolean b(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
            boolean z10;
            MediaEntity oldItem = mediaEntity;
            MediaEntity newItem = mediaEntity2;
            kotlin.jvm.internal.l.g(oldItem, "oldItem");
            kotlin.jvm.internal.l.g(newItem, "newItem");
            if (kotlin.jvm.internal.l.c(oldItem.getId(), newItem.getId())) {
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

        @Override // androidx.recyclerview.widget.m.e
        public final Object c(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
            MediaEntity oldItem = mediaEntity;
            MediaEntity newItem = mediaEntity2;
            kotlin.jvm.internal.l.g(oldItem, "oldItem");
            kotlin.jvm.internal.l.g(newItem, "newItem");
            String unused = PlaylistPageController.TAG;
            newItem.toString();
            return newItem;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$e, reason: case insensitive filesystem and from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3263f extends K {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public final /* synthetic */ Playlist f38515f0;

        public C3263f(Playlist playlist) {
            this.f38515f0 = playlist;
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final void u(AbstractC3235l.a vh2) {
            String str;
            kotlin.jvm.internal.l.g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f37500a;
            J3 j10 = viewDataBinding instanceof J3 ? (J3) viewDataBinding : null;
            if (j10 == null || (str = j10.f70242s0) == null) {
                return;
            }
            TextureView videoTexture = j10.f70239p0;
            kotlin.jvm.internal.l.f(videoTexture, "videoTexture");
            PlaylistPageController.this.createAndAssignMotionManager(videoTexture, str, this.f38515f0.getTitle());
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final void v(AbstractC3235l.a vh2) {
            kotlin.jvm.internal.l.g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f37500a;
            J3 j10 = viewDataBinding instanceof J3 ? (J3) viewDataBinding : null;
            if (j10 != null) {
                TextureView textureView = j10.f70239p0;
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView.getSurfaceTextureListener();
                Y7.d dVar = surfaceTextureListener instanceof Y7.d ? (Y7.d) surfaceTextureListener : null;
                if (dVar != null) {
                    dVar.e();
                    textureView.setSurfaceTextureListener(null);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends com.apple.android.music.L {

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public final /* synthetic */ Playlist f38517i0;

        public g(Playlist playlist) {
            this.f38517i0 = playlist;
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public final void u(AbstractC3235l.a vh2) {
            String str;
            kotlin.jvm.internal.l.g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f37500a;
            M3 m10 = viewDataBinding instanceof M3 ? (M3) viewDataBinding : null;
            if (m10 == null || (str = m10.f70503s0) == null) {
                return;
            }
            TextureView motionView = m10.f70497m0;
            kotlin.jvm.internal.l.f(motionView, "motionView");
            PlaylistPageController.this.createAndAssignMotionManager(motionView, str, this.f38517i0.getTitle());
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public final void v(AbstractC3235l.a vh2) {
            kotlin.jvm.internal.l.g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f37500a;
            M3 m10 = viewDataBinding instanceof M3 ? (M3) viewDataBinding : null;
            if (m10 != null) {
                TextureView textureView = m10.f70497m0;
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView.getSurfaceTextureListener();
                Y7.d dVar = surfaceTextureListener instanceof Y7.d ? (Y7.d) surfaceTextureListener : null;
                if (dVar != null) {
                    dVar.e();
                    textureView.setSurfaceTextureListener(null);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements h0<K, AbstractC3235l.a> {
        @Override // com.airbnb.epoxy.h0
        public final void a(AbstractC3235l abstractC3235l, AbstractC3235l.a aVar, float f10, float f11, int i10, int i11) {
            ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
            J3 j10 = viewDataBinding instanceof J3 ? (J3) viewDataBinding : null;
            if (j10 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = j10.f70239p0.getSurfaceTextureListener();
                if (j10.f70242s0 == null || !(surfaceTextureListener instanceof Y7.d)) {
                    return;
                }
                if (f11 >= 100.0f || f11 == 0.0f) {
                    String unused = PlaylistPageController.TAG;
                    ((Y7.d) surfaceTextureListener).c();
                }
                if (f10 > 0.0f) {
                    Y7.d dVar = (Y7.d) surfaceTextureListener;
                    if (!dVar.c()) {
                        String unused2 = PlaylistPageController.TAG;
                        dVar.b();
                        return;
                    }
                }
                if (f10 <= 0.0f) {
                    Y7.d dVar2 = (Y7.d) surfaceTextureListener;
                    if (dVar2.c()) {
                        String unused3 = PlaylistPageController.TAG;
                        dVar2.a();
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f38518a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(p089e.i iVar) {
            super(0);
            this.f38518a = iVar;
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            return this.f38518a.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f38519a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(p089e.i iVar) {
            super(0);
            this.f38519a = iVar;
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return this.f38519a.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f38520a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(p089e.i iVar) {
            super(0);
            this.f38520a = iVar;
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return this.f38520a.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.L f38522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ M3 f38523c;

        public l(com.apple.android.music.L l, M3 m10) {
            this.f38522b = l;
            this.f38523c = m10;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            String unused = PlaylistPageController.TAG;
            view.getHeight();
            view.setTag(R.id.original_height, Integer.valueOf(view.getHeight()));
            com.apple.android.music.L l = this.f38522b;
            kotlin.jvm.internal.l.d(l);
            PlaylistPageController.this.checkPendingRestoreHeader(l, this.f38523c);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ M3 f38524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PlaylistPageController f38525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Integer f38526c;

        public m(FlexboxLayout flexboxLayout, M3 m10, PlaylistPageController playlistPageController, Integer num) {
            this.f38524a = m10;
            this.f38525b = playlistPageController;
            this.f38526c = num;
        }

        @Override // java.lang.Runnable
        public final void run() {
            M3 m10 = this.f38524a;
            int size = m10.f70484Z.getFlexLines().size();
            CustomTextView customTextView = m10.f70483Y;
            CustomTextView customTextView2 = m10.f70485a0;
            if (size != 1 || !b.c.h(this.f38525b.context, this.f38526c)) {
                customTextView2.setVisibility(8);
                customTextView.setVisibility(8);
                return;
            }
            String str = m10.f70507w0;
            if (str == null || Gj.A.Q(str)) {
                customTextView2.setVisibility(8);
                customTextView.setVisibility(8);
            } else {
                customTextView2.setVisibility(0);
                customTextView.setVisibility(8);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ K f38528b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ J3 f38529c;

        public n(K k10, J3 j10) {
            this.f38528b = k10;
            this.f38529c = j10;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            String unused = PlaylistPageController.TAG;
            view.getHeight();
            view.setTag(R.id.original_height, Integer.valueOf(view.getHeight()));
            K k10 = this.f38528b;
            kotlin.jvm.internal.l.d(k10);
            PlaylistPageController.this.checkPendingRestoreHeader(k10, this.f38529c);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J3 f38530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PlaylistPageController f38531b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Integer f38532c;

        public o(FlexboxLayout flexboxLayout, J3 j10, PlaylistPageController playlistPageController, Integer num) {
            this.f38530a = j10;
            this.f38531b = playlistPageController;
            this.f38532c = num;
        }

        @Override // java.lang.Runnable
        public final void run() {
            J3 j10 = this.f38530a;
            int size = j10.f70225b0.getFlexLines().size();
            CustomTextView customTextView = j10.f70224a0;
            CustomTextView customTextView2 = j10.f70226c0;
            if (size != 1 || !b.c.h(this.f38531b.context, this.f38532c)) {
                customTextView2.setVisibility(8);
                if (customTextView != null) {
                    customTextView.setVisibility(8);
                    return;
                }
                return;
            }
            String str = j10.f70246w0;
            if (str == null || Gj.A.Q(str)) {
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class p implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f38533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PlaylistPageController f38534b;

        public p(PlaylistPageController playlistPageController, View view) {
            this.f38533a = view;
            this.f38534b = playlistPageController;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f38534b.centerViewInRemainingScreenSpace(this.f38533a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$animateHeader$magGlassAnimationAction$1$1$1", f = "PlaylistPageController.kt", l = {2657}, m = "invokeSuspend")
    public static final class r extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38537a;

        public r() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new r(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((r) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f38537a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f38537a = 1;
                if (S.b(PlaylistPageController.MAG_GLASS_ANIMATION_START_DELAY, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J3 f38538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ObjectAnimator f38539b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ValueAnimator f38540c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ObjectAnimator f38541d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements View.OnLayoutChangeListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ObjectAnimator f38542a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ValueAnimator f38543b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ ObjectAnimator f38544c;

            public a(ObjectAnimator objectAnimator, ValueAnimator valueAnimator, ObjectAnimator objectAnimator2) {
                this.f38542a = objectAnimator;
                this.f38543b = valueAnimator;
                this.f38544c = objectAnimator2;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                view.removeOnLayoutChangeListener(this);
                this.f38542a.end();
                this.f38543b.end();
                ObjectAnimator objectAnimator = this.f38544c;
                if (objectAnimator != null) {
                    objectAnimator.end();
                }
            }
        }

        public s(J3 j10, ObjectAnimator objectAnimator, ValueAnimator valueAnimator, ObjectAnimator objectAnimator2) {
            this.f38538a = j10;
            this.f38539b = objectAnimator;
            this.f38540c = valueAnimator;
            this.f38541d = objectAnimator2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ConstraintLayout collectionPageHeader = this.f38538a.f70232i0;
            if (!collectionPageHeader.isInLayout() && !collectionPageHeader.isLayoutRequested()) {
                collectionPageHeader.requestLayout();
            }
            kotlin.jvm.internal.l.f(collectionPageHeader, "collectionPageHeader");
            collectionPageHeader.addOnLayoutChangeListener(new a(this.f38539b, this.f38540c, this.f38541d));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class u extends Animatable2.AnimationCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AnimatedVectorDrawable f38549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ImageView f38550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f38551c;

        public u(AnimatedVectorDrawable animatedVectorDrawable, ImageView imageView, int i10) {
            this.f38549a = animatedVectorDrawable;
            this.f38550b = imageView;
            this.f38551c = i10;
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public final void onAnimationEnd(Drawable drawable) {
            this.f38549a.unregisterAnimationCallback(this);
            this.f38550b.setImageResource(this.f38551c);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class v extends p451w5.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p451w5.d f38552b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ImageView f38553c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f38554d;

        public v(p451w5.d dVar, ImageView imageView, int i10) {
            this.f38552b = dVar;
            this.f38553c = imageView;
            this.f38554d = i10;
        }

        @Override // p451w5.c
        public final void a(Drawable drawable) {
            this.f38552b.c(this);
            this.f38553c.setImageResource(this.f38554d);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class w implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ M3 f38555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ObjectAnimator f38556b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ObjectAnimator f38557c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements View.OnLayoutChangeListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ObjectAnimator f38558a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ObjectAnimator f38559b;

            public a(ObjectAnimator objectAnimator, ObjectAnimator objectAnimator2) {
                this.f38558a = objectAnimator;
                this.f38559b = objectAnimator2;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                view.removeOnLayoutChangeListener(this);
                this.f38558a.end();
                this.f38559b.end();
            }
        }

        public w(M3 m10, ObjectAnimator objectAnimator, ObjectAnimator objectAnimator2) {
            this.f38555a = m10;
            this.f38556b = objectAnimator;
            this.f38557c = objectAnimator2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ConstraintLayout collectionPageHeader = this.f38555a.f70491g0;
            if (!collectionPageHeader.isInLayout() && !collectionPageHeader.isLayoutRequested()) {
                collectionPageHeader.requestLayout();
            }
            kotlin.jvm.internal.l.f(collectionPageHeader, "collectionPageHeader");
            collectionPageHeader.addOnLayoutChangeListener(new a(this.f38556b, this.f38557c));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class y extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f38563a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(p089e.i iVar) {
            super(0);
            this.f38563a = iVar;
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            return this.f38563a.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class z extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f38564a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(p089e.i iVar) {
            super(0);
            this.f38564a = iVar;
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return this.f38564a.getViewModelStore();
        }
    }

    static {
        String strB = C5107c.b();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        boolean zEquals = strB.equals(AppleMusicApplication.a.a().getString(R.string.setting_anim_standard));
        IS_STANDARD_ANIMATION_MODE = zEquals;
        OVERSCROLL_OVERSHOOT_TENSION = zEquals ? 0.0f : 0.9f;
        STAGGERED_OVERSCROLL_END_ANIM_START_DELAY = zEquals ? 0 : 20;
        HEADER_ANIMATION_INTERPOLATOR = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
    }

    public /* synthetic */ PlaylistPageController(p089e.i iVar, p297o7.A a10, InterfaceC3259b interfaceC3259b, b bVar, FloatingElementsViewModel floatingElementsViewModel, Bundle bundle, int i10, C5263g c5263g) {
        this(iVar, a10, interfaceC3259b, bVar, floatingElementsViewModel, (i10 & 32) != 0 ? null : bundle);
    }

    private final void addBottomLoadingModel() {
        P p8 = new P();
        p8.p("loading_more_items_from_pages");
        add(p8);
    }

    private final void addExtraSection(final String key, final Relationship view, final Playlist playlist, p258m7.j style) {
        String title;
        SpannableString spannableString;
        Object obj;
        MediaEntity[] entities = view.getEntities();
        MediaEntity mediaEntity = entities != null ? (MediaEntity) p042bi.n.S(entities) : null;
        boolean z10 = this.playlistPresenter.f38571b;
        view.getTitle();
        if (mediaEntity != null) {
            mediaEntity.getContentType();
        }
        boolean zShowSeeAll = showSeeAll(view);
        F0 f10 = new F0();
        f10.p("extra:header:" + key);
        if (kotlin.jvm.internal.l.c(key, "collaborators")) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            title = AppleMusicApplication.a.a().getString(R.string.collaborators_see_all_title);
        } else {
            title = view.getTitle();
        }
        if (zShowSeeAll) {
            p020ai.t tVar = p223ka.d.f62653a;
            spannableString = ka.d.a.j(this.context, title);
        } else {
            spannableString = new SpannableString(title);
        }
        f10.O(spannableString);
        f10.N(false);
        Float fValueOf = Float.valueOf(style.f65159a);
        f10.t();
        f10.f37977Q = fValueOf;
        f10.t();
        Integer num = style.f65162d;
        f10.f37979U = num;
        int i10 = style.f65161c;
        Integer numValueOf = Integer.valueOf(i10);
        f10.t();
        f10.f37980V = numValueOf;
        Boolean boolValueOf = Boolean.valueOf(isDarkArtwork());
        f10.t();
        f10.f37978T = boolValueOf;
        com.airbnb.epoxy.e0 e0Var = zShowSeeAll ? new com.airbnb.epoxy.e0() { // from class: o7.U
            @Override // com.airbnb.epoxy.e0
            public final void i(AbstractC3245w abstractC3245w, Object obj2, View view2, int i11) {
                PlaylistPageController playlistPageController = this;
                Relationship relationship = view;
                PlaylistPageController.addExtraSection$lambda$126$lambda$125(key, playlist, playlistPageController, relationship, (F0) abstractC3245w, (AbstractC3235l.a) obj2, view2, i11);
            }
        } : null;
        f10.t();
        if (e0Var == null) {
            f10.f37981W = null;
        } else {
            f10.f37981W = new q0(e0Var);
        }
        add(f10);
        p054c8.a aVar = new p054c8.a();
        aVar.p("extra:carousel:" + key);
        if (mediaEntity != null) {
            if (mediaEntity.getContentType() == 6 || mediaEntity.getContentType() == 37 || mediaEntity.getContentType() == 52) {
                aVar.G(this.PROFILE_SWOOSH_ITEMS_COLUMN_COUNT);
            } else {
                aVar.G(this.STANDARD_SWOOSH_ITEMS_COLUMN_COUNT);
            }
        }
        aVar.L(this.peek);
        aVar.K(new Carousel.b(this.endSpacing, this.context.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top), this.endSpacing, this.context.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), this.itemSpacing));
        MediaEntity[] entities2 = view.getEntities();
        aVar.t();
        aVar.f36609L = i10;
        if (entities2 != null) {
            ArrayList arrayList = new ArrayList();
            for (MediaEntity mediaEntity2 : entities2) {
                if (mediaEntity2.getAttributes() == null) {
                    obj = null;
                } else if (mediaEntity2 instanceof SocialProfile) {
                    C1 c10 = new C1();
                    String id2 = mediaEntity2.getId();
                    if (id2 == null) {
                        id2 = ((SocialProfile) mediaEntity2).getTitle();
                    }
                    c10.p(id2);
                    String artworkBGColor = mediaEntity2.getArtworkBGColor();
                    c10.t();
                    c10.f37932x = artworkBGColor;
                    SocialProfile socialProfile = (SocialProfile) mediaEntity2;
                    Integer numValueOf2 = Integer.valueOf(socialProfile.getContentType());
                    c10.t();
                    c10.f37927Q = numValueOf2;
                    String imageUrl = mediaEntity2.getImageUrl();
                    c10.t();
                    c10.l = imageUrl;
                    EnumC3607i0 enumC3607i0 = EnumC3607i0.CIRCLE;
                    c10.t();
                    c10.f37924H = enumC3607i0;
                    float imageAspectRatio = mediaEntity2.getImageAspectRatio();
                    c10.t();
                    c10.f37928T = imageAspectRatio;
                    String title2 = socialProfile.getTitle();
                    c10.t();
                    c10.f37925L = title2;
                    String subtitle = socialProfile.getSubtitle();
                    c10.t();
                    c10.f37926M = subtitle;
                    Boolean boolValueOf2 = Boolean.valueOf(isDarkArtwork());
                    c10.t();
                    c10.f37929U = boolValueOf2;
                    c10.t();
                    c10.f37930V = num;
                    C1363u c1363u = new C1363u(this, mediaEntity2);
                    c10.t();
                    c10.f37931k = c1363u;
                    obj = c10;
                } else {
                    v1 v1Var = new v1();
                    String id3 = mediaEntity2.getId();
                    if (id3 == null) {
                        id3 = mediaEntity2.getTitle();
                    }
                    v1Var.p(id3);
                    String artworkBGColor2 = mediaEntity2.getArtworkBGColor();
                    v1Var.t();
                    v1Var.f51508H = artworkBGColor2;
                    Integer numValueOf3 = Integer.valueOf(mediaEntity2.getContentType());
                    v1Var.t();
                    v1Var.f51514V = numValueOf3;
                    String imageUrl2 = mediaEntity2.getImageUrl();
                    v1Var.t();
                    v1Var.f51525y = imageUrl2;
                    EnumC3607i0 enumC3607i1 = EnumC3607i0.CIRCLE;
                    v1Var.t();
                    v1Var.f51510M = enumC3607i1;
                    float imageAspectRatio2 = mediaEntity2.getImageAspectRatio();
                    v1Var.t();
                    v1Var.f51515W = imageAspectRatio2;
                    String title3 = mediaEntity2.getTitle();
                    v1Var.t();
                    v1Var.f51511Q = title3;
                    boolean zIsExplicit = mediaEntity2.isExplicit();
                    v1Var.t();
                    v1Var.f51517Y = zIsExplicit;
                    boolean zG = b.c.g(mediaEntity2);
                    v1Var.t();
                    v1Var.f51518Z = zG;
                    String subtitle2 = mediaEntity2.getSubtitle();
                    v1Var.t();
                    v1Var.f51512T = subtitle2;
                    Boolean boolValueOf3 = Boolean.valueOf(isDarkArtwork());
                    v1Var.t();
                    v1Var.f51521c0 = boolValueOf3;
                    v1Var.t();
                    v1Var.f51522d0 = num;
                    Ea.l lVar = new Ea.l(this, 3, mediaEntity2);
                    v1Var.t();
                    v1Var.f51523k = lVar;
                    obj = v1Var;
                }
                if (obj != null) {
                    arrayList.add(obj);
                }
            }
            aVar.F(arrayList);
        }
        add(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addExtraSection$lambda$126$lambda$125(String str, Playlist playlist, PlaylistPageController playlistPageController, Relationship relationship, F0 f10, AbstractC3235l.a aVar, View view, int i10) {
        if (!kotlin.jvm.internal.l.c(str, "collaborators") || !playlist.hasValidCollaboration()) {
            p297o7.E e10 = playlistPageController.playlistPageViewController;
            kotlin.jvm.internal.l.d(view);
            e10.B0(relationship, view, str, null);
        } else {
            p297o7.E e11 = playlistPageController.playlistPageViewController;
            Bundle bundleB = A.b.b(view);
            Long persistentId = playlist.getPersistentId();
            bundleB.putLong("collabroom_playlist_pid", persistentId != null ? persistentId.longValue() : 0L);
            Unit unit = Unit.f62964a;
            e11.B0(relationship, view, str, bundleB);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130(final PlaylistPageController playlistPageController, final MediaEntity mediaEntity, C1 c10, AbstractC3235l.a aVar, final int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        AbstractC5848cf abstractC5848cf = viewDataBinding instanceof AbstractC5848cf ? (AbstractC5848cf) viewDataBinding : null;
        if (abstractC5848cf != null) {
            com.apple.android.music.search.fragments.viewpager.E e10 = new com.apple.android.music.search.fragments.viewpager.E(playlistPageController, mediaEntity, i10, 1);
            ConstraintLayout constraintLayout = abstractC5848cf.f72067b0;
            constraintLayout.setOnClickListener(e10);
            constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: o7.T
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return PlaylistPageController.addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130$lambda$129$lambda$128(playlistPageController, mediaEntity, i10, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130$lambda$129$lambda$127(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, View view) {
        p297o7.E e10 = playlistPageController.playlistPageViewController;
        kotlin.jvm.internal.l.d(view);
        e10.j(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130$lambda$129$lambda$128(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, View view) {
        p297o7.E e10 = playlistPageController.playlistPageViewController;
        kotlin.jvm.internal.l.d(view);
        return e10.q(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134(final PlaylistPageController playlistPageController, final MediaEntity mediaEntity, v1 v1Var, AbstractC3235l.a aVar, final int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        Me me2 = viewDataBinding instanceof Me ? (Me) viewDataBinding : null;
        if (me2 != null) {
            p122fb.b bVar = new p122fb.b(playlistPageController, mediaEntity, i10, 1);
            ConstraintLayout constraintLayout = me2.f70586c0;
            constraintLayout.setOnClickListener(bVar);
            constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: o7.n0
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return PlaylistPageController.addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134$lambda$133$lambda$132(playlistPageController, mediaEntity, i10, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134$lambda$133$lambda$131(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, View view) {
        p297o7.E e10 = playlistPageController.playlistPageViewController;
        kotlin.jvm.internal.l.d(view);
        e10.j(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addExtraSection$lambda$137$lambda$136$lambda$135$lambda$134$lambda$133$lambda$132(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, View view) {
        p297o7.E e10 = playlistPageController.playlistPageViewController;
        kotlin.jvm.internal.l.d(view);
        return e10.q(mediaEntity, view, i10, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addFooterModel(List<? extends AbstractC3245w<?>> models, Playlist playlist, boolean forceSquare) throws Throwable {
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
        String strC = this.playlistPresenter.c((relationships == null || (relationship2 = relationships.get("tracks")) == null || (entities3 = relationship2.getEntities()) == null) ? models.size() : entities3.length, getPlaylistDurationInMillis());
        if (!models.isEmpty()) {
            L0 l10 = new L0();
            l10.q("footer", A.b.e("name: ", playlist.getTitle()), A.b.e("id: ", playlist.getId()));
            l10.t();
            l10.f38077x = strC;
            Boolean boolValueOf = Boolean.valueOf(isDarkArtwork());
            l10.t();
            l10.f38076k = boolValueOf;
            Integer numValueOf = Integer.valueOf(getArtworkBGColor());
            l10.t();
            l10.l = numValueOf;
            add(l10);
        }
        Throwable th2 = null;
        if (this.isUserPlaylistAndEditable && (list = this.suggestedItems) != null && !list.isEmpty()) {
            q1 q1Var = new q1();
            q1Var.q("suggested Songs", A.b.e("name: ", playlist.getTitle()), A.b.e("id: ", playlist.getId()));
            Boolean boolValueOf2 = Boolean.valueOf(isDarkArtwork());
            q1Var.t();
            q1Var.l = boolValueOf2;
            Integer numValueOf2 = Integer.valueOf(getArtworkBGColor());
            q1Var.t();
            q1Var.f47980x = numValueOf2;
            C1416j1 c1416j1 = new C1416j1(this);
            q1Var.t();
            q1Var.f47979k = c1416j1;
            add(q1Var);
            playlist.getTitle();
            List<? extends MediaEntity> list2 = this.suggestedItems;
            if (list2 != null) {
                int i10 = 0;
                for (Object obj : list2) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        p042bi.o.z();
                        throw null;
                    }
                    MediaEntity mediaEntity = (MediaEntity) obj;
                    if (mediaEntity.getAttributes() == null) {
                        mediaEntity.getId();
                    } else {
                        p020ai.t tVar = p223ka.d.f62653a;
                        Attributes attributes = mediaEntity.getAttributes();
                        if (attributes == null || (artistName = attributes.getArtistName()) == null) {
                            artistName = "";
                        }
                        com.apple.android.music.Q0 q2 = new com.apple.android.music.Q0();
                        q2.p(mediaEntity.getId());
                        String title = mediaEntity.getTitle();
                        q2.t();
                        q2.f38161L = title;
                        q2.t();
                        q2.f38162M = artistName;
                        String imageUrl = mediaEntity.getImageUrl();
                        q2.t();
                        q2.l = imageUrl;
                        String artworkBGColor = mediaEntity.getArtworkBGColor();
                        q2.t();
                        q2.f38169x = artworkBGColor;
                        Integer numValueOf3 = Integer.valueOf(getArtworkBGColor());
                        q2.t();
                        q2.f38170y = numValueOf3;
                        int contentType = mediaEntity.getContentType();
                        q2.t();
                        q2.f38163Q = contentType;
                        Boolean bool = Boolean.FALSE;
                        q2.t();
                        q2.f38164T = bool;
                        boolean zIsExplicit = mediaEntity.isExplicit();
                        q2.t();
                        q2.f38167W = zIsExplicit;
                        Attributes attributes2 = mediaEntity.getAttributes();
                        boolean zC = attributes2 != null ? kotlin.jvm.internal.l.c(attributes2.getIsPreviewPlaying(), Boolean.TRUE) : false;
                        q2.t();
                        q2.f38165U = zC;
                        Attributes attributes3 = mediaEntity.getAttributes();
                        float fFloatValue = (attributes3 == null || (previewProgress = attributes3.getPreviewProgress()) == null) ? 0.0f : previewProgress.floatValue();
                        q2.t();
                        q2.f38166V = fFloatValue;
                        PlaylistSuggestionData suggestedSongsImpressionData = this.callbacks.j().getSuggestionsDataImpressions();
                        if (suggestedSongsImpressionData != null) {
                            suggestedSongsImpressionData.addOfferedSuggestion(mediaEntity, true, false, PlaylistSuggestionData.SuggestedSongsSourceName.SUGGESTED.getTitle());
                        }
                        Boolean boolValueOf3 = Boolean.valueOf(isDarkArtwork());
                        q2.t();
                        q2.f38160H = boolValueOf3;
                        p297o7.q0 q0Var = new p297o7.q0(this, mediaEntity, i10, playlist);
                        q2.t();
                        q2.f38168k = q0Var;
                        add(q2);
                    }
                    i10 = i11;
                }
            }
            p1 p1Var = new p1();
            p1Var.p("suggestedSongsBottomBackground");
            Boolean boolValueOf4 = Boolean.valueOf(isDarkArtwork());
            p1Var.t();
            p1Var.f45700k = boolValueOf4;
            Integer numValueOf4 = Integer.valueOf(getArtworkBGColor());
            p1Var.t();
            p1Var.l = numValueOf4;
            add(p1Var);
        }
        Map<String, Relationship> views3 = playlist.getViews();
        if (views3 == null || views3.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Map<String, Relationship> views4 = playlist.getViews();
        if (views4 != null && views4.containsKey(this.contributors) && (meta = playlist.getMeta()) != null && (views2 = meta.getViews()) != null && (order2 = views2.getOrder()) != null && !p042bi.n.N(order2, this.contributors)) {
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
                p042bi.o.z();
                throw th3;
            }
            Pair pair = (Pair) obj2;
            String str2 = (String) pair.component1();
            Relationship relationship4 = (Relationship) pair.component2();
            p089e.i iVar = this.context;
            boolean z12 = this.playlistPresenter.f38571b;
            int artworkBGColor2 = getArtworkBGColor();
            Integer numValueOf5 = Integer.valueOf(artworkBGColor2);
            boolean z13 = (!z12 && i12 == 0) ? z11 : z10;
            Object obj3 = z12 ? th2 : Boolean.FALSE;
            float dimension = z13 ? iVar.getResources().getDimension(R.dimen.default_padding) : iVar.getResources().getDimension(R.dimen.smaller_margin_0);
            Boolean bool2 = Boolean.FALSE;
            int iL = kotlin.jvm.internal.l.c(obj3, bool2) ? com.apple.android.music.utils.F.l(0.04f, artworkBGColor2, -16777216) : 0;
            Integer num = numValueOf5;
            if (!kotlin.jvm.internal.l.c(obj3, Boolean.TRUE)) {
                num = numValueOf5;
                if (!kotlin.jvm.internal.l.c(obj3, bool2)) {
                    if (obj3 != null) {
                        throw new p020ai.n();
                    }
                    num = th2;
                }
            }
            p258m7.j jVar = new p258m7.j(dimension, z13, iL, num);
            if (z13) {
                I1 i14 = new I1();
                i14.p("relatedContentSpacer");
                float dimension2 = this.context.getResources().getDimension(R.dimen.margin_26);
                i14.t();
                i14.f38021k = dimension2;
                add(i14);
            }
            addExtraSection(str2, relationship4, playlist, jVar);
            if (i12 == p042bi.o.s(arrayList)) {
                this.floatingElementsViewModel.setContainerBottomGradientOverlayColor(iL);
            }
            th2 = th2;
            i12 = i13;
            z10 = false;
            z11 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addFooterModel$lambda$111$lambda$110(PlaylistPageController playlistPageController, q1 q1Var, AbstractC3235l.a aVar, int i10) {
        TintableImageView tintableImageView;
        ViewDataBinding viewDataBinding = aVar.f37500a;
        AbstractC6067pe abstractC6067pe = viewDataBinding instanceof AbstractC6067pe ? (AbstractC6067pe) viewDataBinding : null;
        if (abstractC6067pe == null || (tintableImageView = abstractC6067pe.f73222a0) == null) {
            return;
        }
        tintableImageView.setOnClickListener(new com.apple.android.music.collection.mediaapi.fragment.r(playlistPageController, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addFooterModel$lambda$111$lambda$110$lambda$109$lambda$108(PlaylistPageController playlistPageController, View view) {
        playlistPageController.addMusicCallback.k0();
        p089e.i iVar = playlistPageController.context;
        com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
        ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
        ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.REFRESH;
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.apple.android.music.metrics.b.e(REFRESH_SUGGESTED_TARGET_ID, 0, clickTargetType.getTargetName(), null));
        arrayList.add(com.apple.android.music.metrics.b.e(REFRESH_SUGGESTED_TARGET_ID, 1, "Shelf", SUGGESTED_LOCATION_NAME));
        com.apple.android.music.metrics.b.t(iVar, clickTargetType, clickActionType, REFRESH_SUGGESTED_TARGET_ID, null, arrayList, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addFooterModel$lambda$118$lambda$117$lambda$116(final PlaylistPageController playlistPageController, final MediaEntity mediaEntity, final int i10, final Playlist playlist, com.apple.android.music.Q0 q2, AbstractC3235l.a aVar, final int i11) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        final Qb qb = viewDataBinding instanceof Qb ? (Qb) viewDataBinding : null;
        if (qb != null) {
            qb.f70927Z.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o7.o0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    Qb qb2 = qb;
                    PlaylistPageController.addFooterModel$lambda$118$lambda$117$lambda$116$lambda$115$lambda$112(this.f67002a, mediaEntity, i10, playlist, qb2, compoundButton, z10);
                }
            });
            View.OnLongClickListener onLongClickListener = new View.OnLongClickListener() { // from class: o7.p0
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return PlaylistPageController.addFooterModel$lambda$118$lambda$117$lambda$116$lambda$115$lambda$113(playlistPageController, mediaEntity, i11, view);
                }
            };
            View view = qb.f30564d;
            view.setOnLongClickListener(onLongClickListener);
            view.setOnClickListener(new ViewOnClickListenerC3543h0(playlistPageController, 1, mediaEntity));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addFooterModel$lambda$118$lambda$117$lambda$116$lambda$115$lambda$112(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, Playlist playlist, Qb qb, CompoundButton compoundButton, boolean z10) {
        kotlin.jvm.internal.l.g(compoundButton, "<unused var>");
        if (z10) {
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
                qb.f70927Z.setChecked(false);
                playlistPageController.postError();
            } else {
                playlistPageController.callbacks.f(mediaEntity, i10);
                com.apple.android.music.metrics.b.R(playlistPageController.context, MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null), SUGGESTED_SECTION_NAME, ClickEvent.ClickActionType.ADD, playlist.getId());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addFooterModel$lambda$118$lambda$117$lambda$116$lambda$115$lambda$113(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, View view) {
        p297o7.E e10 = playlistPageController.playlistPageViewController;
        kotlin.jvm.internal.l.d(view);
        return e10.q(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addFooterModel$lambda$118$lambda$117$lambda$116$lambda$115$lambda$114(PlaylistPageController playlistPageController, MediaEntity mediaEntity, View view) {
        MediaEntity mediaEntity2;
        Attributes attributes;
        Attributes attributes2;
        if (!kotlin.jvm.internal.l.c(playlistPageController.currentlyPreviewingSuggestedItem, mediaEntity)) {
            MediaEntity mediaEntity3 = playlistPageController.currentlyPreviewingSuggestedItem;
            if (((mediaEntity3 == null || (attributes2 = mediaEntity3.getAttributes()) == null) ? false : kotlin.jvm.internal.l.c(attributes2.getIsPreviewPlaying(), Boolean.TRUE)) && (mediaEntity2 = playlistPageController.currentlyPreviewingSuggestedItem) != null && (attributes = mediaEntity2.getAttributes()) != null) {
                attributes.setPreviewPlaying(Boolean.FALSE);
            }
        }
        playlistPageController.callbacks.k(mediaEntity);
        p089e.i iVar = playlistPageController.context;
        CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
        Attributes attributes3 = mediaEntity.getAttributes();
        com.apple.android.music.metrics.b.R(iVar, collectionItemView$default, SUGGESTED_SECTION_NAME, attributes3 != null ? kotlin.jvm.internal.l.c(attributes3.getIsPreviewPlaying(), Boolean.TRUE) : false ? ClickEvent.ClickActionType.PREVIEW : ClickEvent.ClickActionType.PAUSE, null);
        playlistPageController.currentlyPreviewingSuggestedItem = mediaEntity;
        playlistPageController.requestModelBuild();
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:150:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:174:0x0464  */
    /* JADX WARN: Code duplicated, block: B:211:0x0520  */
    private final AbstractC3235l addHeaderModel(final Playlist playlist) {
        String strK;
        boolean z10;
        String strQ;
        boolean z11;
        boolean z12;
        String strK2;
        Relationship relationship;
        MediaEntity[] entities;
        Artwork artworkI;
        boolean z13;
        Relationship relationship2;
        MediaEntity[] entities2;
        String[] imageTraits;
        Relationship relationship3;
        MediaEntity[] entities3;
        String name;
        if (this.playlistPresenter.f38571b) {
            C3843p c3843p = new C3843p();
            c3843p.p("Header");
            Attributes attributes = playlist.getAttributes();
            String string = (attributes == null || (name = attributes.getName()) == null) ? null : Html.fromHtml(name, 63, null, null).toString();
            c3843p.t();
            c3843p.f45691H = string;
            Boolean bool = Boolean.TRUE;
            c3843p.t();
            c3843p.f45695T = bool;
            Attributes attributes2 = playlist.getAttributes();
            String curatorName = attributes2 != null ? attributes2.getCuratorName() : null;
            c3843p.t();
            c3843p.f45692L = curatorName;
            this.playlistPresenter.getClass();
            String strK3 = b.k(playlist, true);
            this.playlistPresenter.getClass();
            String strJ = b.j(playlist, true);
            MutableLiveData<String[]> mutableLiveData = this.headerLiveImageUrls;
            c3843p.t();
            c3843p.f45697x = mutableLiveData;
            CollectionItemView collectionItemView = playlist.toCollectionItemView(null, false);
            if (strK3 != null) {
                this.headerLiveImageUrls.postValue(new String[]{strK3});
                Unit unit = Unit.f62964a;
            } else {
                if (playlist.getPersistentId() != null && collectionItemView != null) {
                    N.INSTANCE.w(new DelegatingCollectionItemView(collectionItemView, this.headerLiveImageUrls, true));
                    Unit unit2 = Unit.f62964a;
                }
                Unit unit3 = Unit.f62964a;
            }
            Integer numValueOf = strJ != null ? Integer.valueOf(com.apple.android.music.utils.F.o(strJ)) : null;
            c3843p.t();
            c3843p.f45698y = numValueOf;
            Map<String, Relationship> relationships = playlist.getRelationships();
            int length = (relationships == null || (relationship3 = relationships.get("tracks")) == null || (entities3 = relationship3.getEntities()) == null) ? 0 : entities3.length;
            String quantityString = this.context.getResources().getQuantityString(R.plurals.song_number, length, Integer.valueOf(length));
            c3843p.t();
            c3843p.f45694Q = quantityString;
            Set<String> selectedItemIds = this.callbacks.j().getSelectedItemIds();
            boolean z14 = this.callbacks.j().getIsContainerSelected() || length == this.callbacks.j().getFilteredOutItemCount() + (selectedItemIds != null ? selectedItemIds.size() : 0);
            c3843p.t();
            c3843p.f45693M = z14;
            b0<C3843p, AbstractC3235l.a> b0Var = new b0() { // from class: o7.X
                @Override // com.airbnb.epoxy.b0
                public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
                    PlaylistPageController.addHeaderModel$lambda$10$lambda$9(this.f66926a, playlist, (C3843p) abstractC3245w, (AbstractC3235l.a) obj, i10);
                }
            };
            c3843p.t();
            c3843p.f45696k = b0Var;
            add(c3843p);
            return null;
        }
        Attributes attributes3 = playlist.getAttributes();
        Integer audioTraits = attributes3 != null ? attributes3.getAudioTraits() : null;
        boolean zO = this.playlistPresenter.o(playlist);
        Map<ArtworkVariantType, String> allArtworkTokens = playlist.getAllArtworkTokens();
        playlist.toString();
        Objects.toString(allArtworkTokens);
        String str = "";
        if (zO) {
            this.playlistPresenter.getClass();
            EditorialVideo editorialVideoG = b.g(playlist, false);
            boolean zC = C5143u0.c();
            ArtworkVariantType artworkVariantTypeD = this.playlistPresenter.d(playlist);
            String strF = this.playlistPresenter.f(playlist);
            String strE = this.playlistPresenter.e(playlist, ArtworkVariantType.PORTRAIT, editorialVideoG, false);
            int iB = getArtworkColorScheme().b();
            byte[] bArr = kk.b.f62957a;
            String hexString = Integer.toHexString(iB);
            kotlin.jvm.internal.l.f(hexString, "toHexString(this)");
            if (!zC || editorialVideoG == null || (artworkI = editorialVideoG.getPreviewFrame()) == null) {
                this.playlistPresenter.getClass();
                artworkI = b.i(playlist);
            }
            Boolean boolValueOf = (artworkI == null || (imageTraits = artworkI.getImageTraits()) == null) ? null : Boolean.valueOf(p042bi.n.N(imageTraits, Artwork.ImageTrait.HAS_TITLE));
            String motionAssetUrl = getMotionAssetUrl(artworkVariantTypeD, strF, editorialVideoG, zC);
            int iL = this.playlistPresenter.l(playlist, editorialVideoG, artworkI, strE, motionAssetUrl, getArtworkColorScheme().d());
            g gVar = new g(playlist);
            gVar.p("Header");
            p089e.i iVar = this.context;
            MutableLiveData<Integer> liveStatusBarHeight = addHeaderModel$lambda$28$lambda$11(new d0(kotlin.jvm.internal.G.f62970a.b(MainActivityViewModel.class), new j(iVar), new i(iVar), new k(iVar))).getLiveStatusBarHeight();
            gVar.t();
            gVar.f38056L = liveStatusBarHeight;
            String title = playlist.getTitle();
            gVar.t();
            gVar.f38059T = title;
            boolean zG = b.c.g(playlist);
            gVar.t();
            gVar.f38070e0 = zG;
            Attributes attributes4 = playlist.getAttributes();
            String curatorName2 = attributes4 != null ? attributes4.getCuratorName() : null;
            gVar.t();
            gVar.f38060U = curatorName2;
            b bVar = this.playlistPresenter;
            Attributes attributes5 = playlist.getAttributes();
            String lastModifiedDate = attributes5 != null ? attributes5.getLastModifiedDate() : null;
            bVar.getClass();
            if (lastModifiedDate != null && !Gj.A.Q(lastModifiedDate)) {
                try {
                    int i10 = J.f51137b;
                    Date dateFrom = Date.from(Instant.parse(lastModifiedDate));
                    kotlin.jvm.internal.l.d(dateFrom);
                    String strK4 = C4153i.k(bVar.f38570a, dateFrom);
                    if (strK4 != null) {
                        str = strK4;
                    }
                } catch (DateTimeParseException unused) {
                }
            }
            if (!Gj.A.Q(str)) {
                gVar.t();
                gVar.f38061V = str;
            }
            gVar.t();
            gVar.f38063X = audioTraits;
            Boolean boolValueOf2 = Boolean.valueOf(this.playlistPresenter.f38571b);
            gVar.t();
            gVar.f38064Y = boolValueOf2;
            Map<String, Relationship> relationships2 = playlist.getRelationships();
            Integer numValueOf2 = (relationships2 == null || (relationship2 = relationships2.get("tracks")) == null || (entities2 = relationship2.getEntities()) == null) ? null : Integer.valueOf(entities2.length);
            Set<String> selectedItemIds2 = this.callbacks.j().getSelectedItemIds();
            int size = selectedItemIds2 != null ? selectedItemIds2.size() : 0;
            int filteredOutItemCount = this.callbacks.j().getFilteredOutItemCount();
            if (this.playlistPresenter.f38571b) {
                int i11 = filteredOutItemCount + size;
                if (numValueOf2 != null && i11 == numValueOf2.intValue()) {
                    z13 = true;
                } else {
                    z13 = false;
                }
            } else {
                z13 = false;
            }
            gVar.t();
            gVar.f38065Z = z13;
            String notes = getNotes();
            gVar.t();
            gVar.f38062W = notes;
            f colorScheme = this.isInSearchMode ? getColorScheme() : getArtworkColorScheme();
            Integer numValueOf3 = Integer.valueOf(colorScheme.b());
            gVar.t();
            gVar.f38068c0 = numValueOf3;
            boolean zD = colorScheme.d();
            gVar.t();
            gVar.f38066a0 = zD;
            Integer numValueOf4 = Integer.valueOf(com.apple.android.music.utils.F.o(hexString));
            gVar.t();
            gVar.f38069d0 = numValueOf4;
            boolean zC2 = kotlin.jvm.internal.l.c(boolValueOf, Boolean.TRUE);
            gVar.t();
            gVar.f38067b0 = zC2;
            MutableLiveData<String[]> mutableLiveData2 = this.headerLiveImageUrls;
            gVar.t();
            gVar.f38055H = mutableLiveData2;
            if (strE != null) {
                this.headerLiveImageUrls.postValue(new String[]{strE});
                Unit unit4 = Unit.f62964a;
            }
            Integer numValueOf5 = Integer.valueOf(iL);
            gVar.t();
            gVar.f38071f0 = numValueOf5;
            Integer numValueOf6 = Integer.valueOf(playlist.getContentType());
            gVar.t();
            gVar.f38058Q = numValueOf6;
            String str2 = (motionAssetUrl == null || motionAssetUrl.length() == 0) ? null : motionAssetUrl;
            gVar.t();
            gVar.f38057M = str2;
            if (this.isInSearchMode) {
                gVar.t();
                gVar.f38072g0 = null;
            } else {
                C3348b actionButtonState = this.callbacks.j().getActionButtonState(playlist);
                gVar.t();
                gVar.f38072g0 = actionButtonState;
            }
            M5.o oVar = new M5.o(playlist, this, audioTraits);
            gVar.t();
            gVar.f38073k = oVar;
            H6.d dVar = new H6.d(4);
            gVar.t();
            gVar.l = dVar;
            C1366x c1366x = new C1366x();
            gVar.t();
            gVar.f38075y = c1366x;
            C1300v c1300v = new C1300v(this, 10);
            gVar.t();
            gVar.f38074x = c1300v;
            add(gVar);
            return gVar;
        }
        if ((this.cachedHeader instanceof com.apple.android.music.L) && !playlist.isUserCreatedPlaylist()) {
            AbstractC3235l abstractC3235l = this.cachedHeader;
            add(abstractC3235l);
            return abstractC3235l;
        }
        C3263f c3263f = new C3263f(playlist);
        c3263f.p("Header");
        String title2 = playlist.getTitle();
        c3263f.t();
        c3263f.f38032Q = title2;
        boolean zG2 = b.c.g(playlist);
        c3263f.t();
        c3263f.f38040a0 = zG2;
        String subtitle = getSubtitle();
        c3263f.t();
        c3263f.f38033T = subtitle;
        if (hasCollabData()) {
            Map<String, Relationship> views = playlist.getViews();
            List<p020ai.u<String, String, String>> profileImageAttributes = getProfileImageAttributes(views != null ? views.get("collaborators") : null);
            c3263f.t();
            c3263f.f38039Z = profileImageAttributes;
        }
        b bVar2 = this.playlistPresenter;
        Attributes attributes6 = playlist.getAttributes();
        String lastModifiedDate2 = attributes6 != null ? attributes6.getLastModifiedDate() : null;
        bVar2.getClass();
        if (lastModifiedDate2 == null || Gj.A.Q(lastModifiedDate2)) {
            strK = "";
        } else {
            try {
                int i12 = J.f51137b;
                Date dateFrom2 = Date.from(Instant.parse(lastModifiedDate2));
                kotlin.jvm.internal.l.d(dateFrom2);
                strK = C4153i.k(bVar2.f38570a, dateFrom2);
                if (strK == null) {
                    strK = "";
                }
            } catch (DateTimeParseException unused2) {
            }
        }
        if (!Gj.A.Q(strK)) {
            c3263f.t();
            c3263f.f38034U = strK;
        }
        c3263f.t();
        c3263f.f38038Y = audioTraits;
        Boolean boolValueOf3 = Boolean.valueOf(this.playlistPresenter.f38571b);
        c3263f.t();
        c3263f.f38036W = boolValueOf3;
        Map<String, Relationship> relationships3 = playlist.getRelationships();
        Integer numValueOf7 = (relationships3 == null || (relationship = relationships3.get("tracks")) == null || (entities = relationship.getEntities()) == null) ? null : Integer.valueOf(entities.length);
        Set<String> selectedItemIds3 = this.callbacks.j().getSelectedItemIds();
        int size2 = selectedItemIds3 != null ? selectedItemIds3.size() : 0;
        if (this.playlistPresenter.f38571b) {
            int filteredOutItemCount2 = this.callbacks.j().getFilteredOutItemCount() + size2;
            if (numValueOf7 != null && filteredOutItemCount2 == numValueOf7.intValue()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        c3263f.t();
        c3263f.f38037X = z10;
        String notes2 = getNotes();
        c3263f.t();
        c3263f.f38035V = notes2;
        this.playlistPresenter.getClass();
        EditorialVideo editorialVideoG2 = b.g(playlist, true);
        ArtworkVariantType artworkVariantTypeH = this.playlistPresenter.h(playlist);
        final String strF2 = this.playlistPresenter.f(playlist);
        boolean zC3 = C5143u0.c();
        String motionAssetUrl2 = getMotionAssetUrl(artworkVariantTypeH, strF2, editorialVideoG2, zC3);
        Long persistentId = playlist.getPersistentId();
        String strQ2 = N.q(persistentId != null ? persistentId.longValue() : 0L, strF2, artworkVariantTypeH);
        Long persistentId2 = playlist.getPersistentId();
        long jLongValue = persistentId2 != null ? persistentId2.longValue() : 0L;
        boolean zG3 = p080dc.d.a().g(this.context);
        LibraryAttributes libraryAttributes = playlist.getLibraryAttributes();
        final boolean z15 = libraryAttributes != null && libraryAttributes.getIsDownloaded() && !zG3 && p179i7.a.i(jLongValue);
        if (z15) {
            strQ = p179i7.a.f(jLongValue);
        } else {
            strQ = strQ2 != null ? p179i7.j.INSTANCE.q(strQ2) : null;
        }
        playlist.toString();
        Objects.toString(artworkVariantTypeH);
        if (strF2 != 0) {
            Uri uri = Uri.parse(strF2);
            uri.getScheme();
            z12 = uri.getScheme() == null;
            if (kotlin.jvm.internal.l.c(uri.getScheme(), FILE_SCHEME)) {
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
            strK2 = strF2;
        } else if (z12 && !z15) {
            strK2 = null;
        } else if (z15 && strQ != null && strQ.length() != 0) {
            strK2 = strQ;
        } else if (!zC3 || editorialVideoG2 == null || (strK2 = editorialVideoG2.getPreviewFrameImageUrl()) == null) {
            this.playlistPresenter.getClass();
            strK2 = b.k(playlist, true);
        }
        boolean zIsDarkArtwork = isDarkArtwork();
        c3263f.t();
        c3263f.f38041b0 = zIsDarkArtwork;
        Integer numValueOf8 = Integer.valueOf(getColorScheme().f65150j);
        c3263f.t();
        c3263f.f38043d0 = numValueOf8;
        MutableLiveData<String[]> mutableLiveData3 = this.headerLiveImageUrls;
        c3263f.t();
        c3263f.f38046y = mutableLiveData3;
        CollectionItemView collectionItemView2 = playlist.toCollectionItemView(null, false);
        if (strK2 != null) {
            this.headerLiveImageUrls.postValue(new String[]{strK2});
            Unit unit5 = Unit.f62964a;
        } else {
            if (playlist.getPersistentId() != null) {
                LibraryAttributes libraryAttributes2 = playlist.getLibraryAttributes();
                PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes2 instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes2 : null;
                CoverArtworkRecipe coverArtworkRecipe = playlistLibraryAttributes != null ? playlistLibraryAttributes.getCoverArtworkRecipe() : null;
                String version = coverArtworkRecipe != null ? coverArtworkRecipe.getVersion() : null;
                ColorInfo colorInfo = coverArtworkRecipe != null ? coverArtworkRecipe.getColorInfo() : null;
                if (version == null || colorInfo != null || version.equals("0.0")) {
                    InterfaceC1721r0 interfaceC1721r0 = this.recipeCoverBitmapCreationJob;
                    if ((interfaceC1721r0 == null || !interfaceC1721r0.isActive()) && strF2 == 0 && version != null && !version.equals("0.0")) {
                        createArtworkRecipeCover(playlist, coverArtworkRecipe);
                    }
                    Unit unit6 = Unit.f62964a;
                } else {
                    createArtworkRecipeCover$default(this, playlist, null, 2, null);
                    Unit unit7 = Unit.f62964a;
                }
            }
            Unit unit8 = Unit.f62964a;
        }
        Integer numValueOf9 = Integer.valueOf(getArtworkBGColor());
        c3263f.t();
        c3263f.f38029H = numValueOf9;
        c3263f.t();
        c3263f.f38030L = motionAssetUrl2;
        if (this.isInSearchMode) {
            c3263f.t();
            c3263f.f38042c0 = null;
        } else {
            C3348b actionButtonState2 = this.callbacks.j().getActionButtonState(playlist);
            c3263f.t();
            c3263f.f38042c0 = actionButtonState2;
        }
        Integer numValueOf10 = Integer.valueOf(new W2().b(collectionItemView2));
        c3263f.t();
        c3263f.f38031M = numValueOf10;
        final Integer num = audioTraits;
        b0<K, AbstractC3235l.a> b0Var2 = new b0() { // from class: o7.Y
            @Override // com.airbnb.epoxy.b0
            public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i13) {
                PlaylistPageController playlistPageController = this.f66928a;
                Playlist playlist2 = playlist;
                boolean z16 = z15;
                Integer num2 = num;
                PlaylistPageController.addHeaderModel$lambda$53$lambda$50(playlistPageController, strF2, playlist2, z16, num2, (K) abstractC3245w, (AbstractC3235l.a) obj, i13);
            }
        };
        c3263f.t();
        c3263f.f38044k = b0Var2;
        B0 b10 = new B0();
        c3263f.t();
        c3263f.l = b10;
        h hVar = new h();
        c3263f.t();
        c3263f.f38045x = hVar;
        add(c3263f);
        return c3263f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$10$lambda$9(PlaylistPageController playlistPageController, Playlist playlist, C3843p c3843p, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        AbstractC6019n0 abstractC6019n0 = viewDataBinding instanceof AbstractC6019n0 ? (AbstractC6019n0) viewDataBinding : null;
        if (abstractC6019n0 != null) {
            abstractC6019n0.g0(playlistPageController.callbacks.getViewLifecycleOwner());
            abstractC6019n0.f73010c0.setOnCheckedChangeListener(new C4021m(playlistPageController, playlist, 1));
            abstractC6019n0.f73006Y.setClipToOutline(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$10$lambda$9$lambda$8$lambda$7(PlaylistPageController playlistPageController, Playlist playlist, CompoundButton compoundButton, boolean z10) {
        kotlin.jvm.internal.l.g(compoundButton, "<unused var>");
        if (z10) {
            p297o7.A a10 = playlistPageController.callbacks;
            MediaApiResponse mediaApiResponse = playlistPageController.pageData;
            kotlin.jvm.internal.l.d(mediaApiResponse);
            a10.g(mediaApiResponse, playlist);
        } else {
            p297o7.A a11 = playlistPageController.callbacks;
            MediaApiResponse mediaApiResponse2 = playlistPageController.pageData;
            kotlin.jvm.internal.l.d(mediaApiResponse2);
            a11.n(mediaApiResponse2, playlist);
        }
        playlistPageController.callbacks.j().setContainerSelected(z10);
    }

    private static final MainActivityViewModel addHeaderModel$lambda$28$lambda$11(p020ai.k<MainActivityViewModel> kVar) {
        return kVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$28$lambda$22(final PlaylistPageController playlistPageController, final Playlist playlist, Integer num, com.apple.android.music.L l10, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        M3 m10 = viewDataBinding instanceof M3 ? (M3) viewDataBinding : null;
        if (m10 != null) {
            b bVar = playlistPageController.playlistPresenter;
            ArtworkVariantType artworkVariantType = ArtworkVariantType.PORTRAIT;
            MutableLiveData<String[]> mutableLiveData = playlistPageController.headerLiveImageUrls;
            bVar.getClass();
            b.r(playlist, artworkVariantType, mutableLiveData);
            ConstraintLayout constraintLayout = m10.f70491g0;
            if (constraintLayout.getTag(R.id.original_height) == null) {
                constraintLayout.addOnLayoutChangeListener(playlistPageController.new l(l10, m10));
            } else {
                kotlin.jvm.internal.l.d(l10);
                playlistPageController.checkPendingRestoreHeader(l10, m10);
            }
            if (playlistPageController.pageData != null) {
                m10.f70500p0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o7.r0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                        PlaylistPageController.addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$14(this.f67025a, playlist, compoundButton, z10);
                    }
                });
            }
            m10.f70486b0.setOnClickListener(new ViewOnClickListenerC3384s(playlistPageController, 2, playlist));
            m10.f70488d0.setOnClickListener(new ViewOnClickListenerC3439e(playlistPageController, 2, playlist));
            View.OnClickListener onClickListenerCreatePlaybackButtonClickListener = playlistPageController.createPlaybackButtonClickListener(false);
            View.OnClickListener onClickListenerCreatePlaybackButtonClickListener2 = playlistPageController.createPlaybackButtonClickListener(true);
            AbstractC6020n1 abstractC6020n1 = m10.f70498n0;
            View view = abstractC6020n1.f73022Z.f30564d;
            AbstractC6121t1 abstractC6121t1 = m10.f70499o0;
            Iterator it = p042bi.o.t(view, abstractC6121t1.f73503Z.f30564d).iterator();
            while (it.hasNext()) {
                ((View) it.next()).setOnClickListener(onClickListenerCreatePlaybackButtonClickListener2);
            }
            Iterator it2 = p042bi.o.t(abstractC6020n1.f73023a0.f30564d, abstractC6121t1.f73505b0.f30564d).iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).setOnClickListener(onClickListenerCreatePlaybackButtonClickListener);
            }
            abstractC6020n1.f73020X.f30564d.setOnClickListener(new com.apple.android.music.collection.fragment.c(playlistPageController, 2));
            View view2 = abstractC6020n1.f30564d;
            kotlin.jvm.internal.l.f(view2, "getRoot(...)");
            View view3 = abstractC6121t1.f30564d;
            kotlin.jvm.internal.l.f(view3, "getRoot(...)");
            playlistPageController.setPlaybackButtonsState(view2, view3, playlistPageController.isInSearchMode);
            m10.g0(playlistPageController.callbacks.getViewLifecycleOwner());
            TextureView motionView = m10.f70497m0;
            kotlin.jvm.internal.l.f(motionView, "motionView");
            playlistPageController.startCatalogHeaderMotionIfNeeded(motionView, m10.f70503s0, playlist.getTitle());
            FlexboxLayout captionAndAudioBadgesFlexbox = m10.f70484Z;
            kotlin.jvm.internal.l.f(captionAndAudioBadgesFlexbox, "captionAndAudioBadgesFlexbox");
            ViewTreeObserverOnPreDrawListenerC6775t.a(captionAndAudioBadgesFlexbox, new m(captionAndAudioBadgesFlexbox, m10, playlistPageController, num));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$14(PlaylistPageController playlistPageController, Playlist playlist, CompoundButton compoundButton, boolean z10) {
        kotlin.jvm.internal.l.g(compoundButton, "<unused var>");
        if (z10) {
            p297o7.A a10 = playlistPageController.callbacks;
            MediaApiResponse mediaApiResponse = playlistPageController.pageData;
            kotlin.jvm.internal.l.d(mediaApiResponse);
            a10.g(mediaApiResponse, playlist);
            return;
        }
        p297o7.A a11 = playlistPageController.callbacks;
        MediaApiResponse mediaApiResponse2 = playlistPageController.pageData;
        kotlin.jvm.internal.l.d(mediaApiResponse2);
        a11.n(mediaApiResponse2, playlist);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$15(PlaylistPageController playlistPageController, Playlist playlist, View view) {
        p297o7.E e10 = playlistPageController.playlistPageViewController;
        kotlin.jvm.internal.l.d(view);
        e10.A(playlist, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$16(PlaylistPageController playlistPageController, Playlist playlist, View view) {
        if (view.getAlpha() == 1.0f) {
            p297o7.E e10 = playlistPageController.playlistPageViewController;
            Attributes attributes = playlist.getAttributes();
            e10.N0(attributes != null ? attributes.getName() : null, playlistPageController.getNotes());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$28$lambda$24(com.apple.android.music.L l10, AbstractC3235l.a aVar) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        M3 m10 = viewDataBinding instanceof M3 ? (M3) viewDataBinding : null;
        if (m10 != null) {
            m10.f70485a0.setVisibility(0);
            m10.f70483Y.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$28$lambda$26(com.apple.android.music.L l10, AbstractC3235l.a aVar, float f10, float f11, int i10, int i11) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        M3 m10 = viewDataBinding instanceof M3 ? (M3) viewDataBinding : null;
        if (m10 != null) {
            TextureView.SurfaceTextureListener surfaceTextureListener = m10.f70497m0.getSurfaceTextureListener();
            Objects.toString(surfaceTextureListener);
            if (m10.f70503s0 == null || !(surfaceTextureListener instanceof Y7.d)) {
                return;
            }
            if (f11 == 100.0f || f11 == 0.0f) {
                ((Y7.d) surfaceTextureListener).c();
            }
            if (f10 > 0.0f) {
                Y7.d dVar = (Y7.d) surfaceTextureListener;
                if (!dVar.c()) {
                    dVar.b();
                    return;
                }
            }
            if (f10 <= 0.0f) {
                Y7.d dVar2 = (Y7.d) surfaceTextureListener;
                if (dVar2.c()) {
                    dVar2.a();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$28$lambda$27(PlaylistPageController playlistPageController, com.apple.android.music.L l10, AbstractC3235l.a aVar, int i10) {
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
    public static final void addHeaderModel$lambda$53$lambda$50(final PlaylistPageController playlistPageController, String str, final Playlist playlist, boolean z10, Integer num, K k10, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        J3 j10 = viewDataBinding instanceof J3 ? (J3) viewDataBinding : null;
        if (j10 != null) {
            View view = j10.f70221X;
            if (view != null) {
                view.setVisibility(playlistPageController.isInSearchMode ? 4 : 0);
            }
            ConstraintLayout constraintLayout = j10.f70232i0;
            if (constraintLayout.getTag(R.id.original_height) == null) {
                constraintLayout.addOnLayoutChangeListener(playlistPageController.new n(k10, j10));
            } else {
                kotlin.jvm.internal.l.d(k10);
                playlistPageController.checkPendingRestoreHeader(k10, j10);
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
                j10.f70237n0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o7.P
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                        PlaylistPageController.addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$40(this.f66909a, playlist, compoundButton, z11);
                    }
                });
            }
            if (!playlistPageController.context.getResources().getBoolean(R.bool.isNewUIForNewPlaylistsOnly)) {
                j10.f70230g0.setOnClickListener(new View.OnClickListener(playlistPageController) { // from class: o7.Q

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ PlaylistPageController f66912b;

                    {
                        this.f66912b = playlistPageController;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        PlaylistPageController.addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$41(playlist, this.f66912b, view2);
                    }
                });
            }
            j10.f70227d0.setOnClickListener(new ViewOnClickListenerC3410b(playlistPageController, 1, playlist));
            j10.f70229f0.setOnClickListener(new ViewOnClickListenerC3411c(playlistPageController, 1, playlist));
            View.OnClickListener onClickListenerCreatePlaybackButtonClickListener = playlistPageController.createPlaybackButtonClickListener(false);
            View.OnClickListener onClickListenerCreatePlaybackButtonClickListener2 = playlistPageController.createPlaybackButtonClickListener(true);
            AbstractC6020n1 abstractC6020n1 = j10.f70235l0;
            View view2 = abstractC6020n1.f73022Z.f30564d;
            AbstractC6121t1 abstractC6121t1 = j10.f70236m0;
            Iterator it = p042bi.o.t(view2, abstractC6121t1.f73503Z.f30564d).iterator();
            while (it.hasNext()) {
                ((View) it.next()).setOnClickListener(onClickListenerCreatePlaybackButtonClickListener2);
            }
            Iterator it2 = p042bi.o.t(abstractC6020n1.f73023a0.f30564d, abstractC6121t1.f73505b0.f30564d).iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).setOnClickListener(onClickListenerCreatePlaybackButtonClickListener);
            }
            abstractC6020n1.f73020X.f30564d.setOnClickListener(new View.OnClickListener() { // from class: o7.S
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    this.f66913a.handlePlaylistActionButtonClick();
                }
            });
            View view3 = abstractC6020n1.f30564d;
            kotlin.jvm.internal.l.f(view3, "getRoot(...)");
            View view4 = abstractC6121t1.f30564d;
            kotlin.jvm.internal.l.f(view4, "getRoot(...)");
            playlistPageController.setPlaybackButtonsState(view3, view4, playlistPageController.isInSearchMode);
            j10.g0(playlistPageController.callbacks.getViewLifecycleOwner());
            TextureView videoTexture = j10.f70239p0;
            kotlin.jvm.internal.l.f(videoTexture, "videoTexture");
            playlistPageController.startCatalogHeaderMotionIfNeeded(videoTexture, j10.f70242s0, playlist.getTitle());
            j10.f30564d.findViewById(R.id.social_badges_container).setOnClickListener(new com.apple.android.music.collection.mediaapi.viewmodel.k(playlistPageController, 2, playlist));
            FlexboxLayout captionAndAudioBadgesFlexbox = j10.f70225b0;
            kotlin.jvm.internal.l.f(captionAndAudioBadgesFlexbox, "captionAndAudioBadgesFlexbox");
            ViewTreeObserverOnPreDrawListenerC6775t.a(captionAndAudioBadgesFlexbox, new o(captionAndAudioBadgesFlexbox, j10, playlistPageController, num));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$40(PlaylistPageController playlistPageController, Playlist playlist, CompoundButton compoundButton, boolean z10) {
        kotlin.jvm.internal.l.g(compoundButton, "<unused var>");
        if (z10) {
            p297o7.A a10 = playlistPageController.callbacks;
            MediaApiResponse mediaApiResponse = playlistPageController.pageData;
            kotlin.jvm.internal.l.d(mediaApiResponse);
            a10.g(mediaApiResponse, playlist);
            return;
        }
        p297o7.A a11 = playlistPageController.callbacks;
        MediaApiResponse mediaApiResponse2 = playlistPageController.pageData;
        kotlin.jvm.internal.l.d(mediaApiResponse2);
        a11.n(mediaApiResponse2, playlist);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x002b  */
    public static final void addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$41(Playlist playlist, PlaylistPageController playlistPageController, View view) {
        boolean z10;
        Relationship relationship;
        MediaEntity[] entities;
        LibraryAttributes libraryAttributes = playlist.getLibraryAttributes();
        kotlin.jvm.internal.l.e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
        if (((PlaylistLibraryAttributes) libraryAttributes).getIsCollaborative()) {
            LibraryAttributes libraryAttributes2 = playlist.getLibraryAttributes();
            kotlin.jvm.internal.l.e(libraryAttributes2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
            if (((PlaylistLibraryAttributes) libraryAttributes2).getContainerCollaboratorStatus() == B6.a.Host.a()) {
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
            MediaEntity mediaEntity = (relationships == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) p042bi.n.W(0, entities);
            p297o7.E e10 = playlistPageController.playlistPageViewController;
            kotlin.jvm.internal.l.d(view);
            String[] value = playlistPageController.headerLiveImageUrls.getValue();
            e10.getClass();
            Bundle bundle = new Bundle();
            bundle.putInt("launchMode", 1);
            Long persistentId = playlist.getPersistentId();
            bundle.putLong("intent_key_edit_playlist_item_id", persistentId != null ? persistentId.longValue() : 0L);
            bundle.putStringArray("artworks_url", value);
            bundle.putString("artwork_url", playlist.getImageUrl());
            ExtensionsKt.k(bundle, EnumC4181w0.COVER_ONLY);
            LibraryAttributes libraryAttributes4 = playlist.getLibraryAttributes();
            kotlin.jvm.internal.l.e(libraryAttributes4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
            bundle.putBoolean("intent_key_edit_title", !((PlaylistLibraryAttributes) libraryAttributes4).getCanRemoveItems());
            bundle.putString("playlists_edit_title", playlist.getTitle());
            bundle.putSerializable("mediaentity_item", mediaEntity);
            bundle.putString("artwork_background_color", mediaEntity != null ? mediaEntity.getArtworkBGColor() : null);
            M9.p.p(Q.a(view), bundle.getInt("intent_destination_id", R.id.destination_none), bundle, null, null, 12);
            com.apple.android.music.metrics.b.v(view.getContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "editCover", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$42(PlaylistPageController playlistPageController, Playlist playlist, View view) {
        p297o7.E e10 = playlistPageController.playlistPageViewController;
        kotlin.jvm.internal.l.d(view);
        e10.A(playlist, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$43(PlaylistPageController playlistPageController, Playlist playlist, View view) {
        if (view.getAlpha() == 1.0f) {
            p297o7.E e10 = playlistPageController.playlistPageViewController;
            Attributes attributes = playlist.getAttributes();
            e10.N0(attributes != null ? attributes.getName() : null, playlistPageController.getNotes());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$53$lambda$50$lambda$49$lambda$47(PlaylistPageController playlistPageController, Playlist playlist, View view) {
        p297o7.E e10 = playlistPageController.playlistPageViewController;
        kotlin.jvm.internal.l.d(view);
        e10.A(playlist, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addHeaderModel$lambda$53$lambda$52(K k10, AbstractC3235l.a aVar) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        J3 j10 = viewDataBinding instanceof J3 ? (J3) viewDataBinding : null;
        if (j10 != null) {
            View view = j10.f70221X;
            if (view != null) {
                view.setVisibility(0);
            }
            j10.f70226c0.setVisibility(0);
            CustomTextView customTextView = j10.f70224a0;
            if (customTextView != null) {
                customTextView.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addModels$lambda$1$lambda$0(PlaylistPageController playlistPageController, D0 d10, AbstractC3235l.a aVar, View view, int i10) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            playlistPageController.postError();
            return;
        }
        playlistPageController.addMusicCallback.startAddMusicMode();
        p089e.i iVar = playlistPageController.context;
        com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
        com.apple.android.music.metrics.b.t(iVar, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, ADD_MUSIC_TARGET_ID, null, null, null);
    }

    private final void addNoSearchResultsModel() {
        com.apple.android.music.Q q2 = new com.apple.android.music.Q();
        q2.p("playlist_no_search_results");
        String string = this.context.getString(R.string.search_no_result_title);
        q2.t();
        q2.f38158x = string;
        int i10 = this.softKeyboardVisibleHeight;
        q2.t();
        q2.f38159y = i10;
        Boolean boolValueOf = Boolean.valueOf(isDarkArtwork());
        q2.t();
        q2.f38156H = boolValueOf;
        G8.w wVar = new G8.w(this, 9);
        q2.t();
        q2.f38157k = wVar;
        J3.B b10 = new J3.B();
        q2.t();
        q2.l = b10;
        add(q2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addNoSearchResultsModel$lambda$102$lambda$101(com.apple.android.music.Q q2, AbstractC3235l.a aVar) {
        View view;
        ViewDataBinding viewDataBinding = aVar.f37500a;
        AbstractC6173w2 abstractC6173w2 = viewDataBinding instanceof AbstractC6173w2 ? (AbstractC6173w2) viewDataBinding : null;
        if (abstractC6173w2 == null || (view = abstractC6173w2.f30564d) == null) {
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
    public static final void addNoSearchResultsModel$lambda$102$lambda$99(PlaylistPageController playlistPageController, com.apple.android.music.Q q2, AbstractC3235l.a aVar, int i10) {
        View view;
        ViewDataBinding viewDataBinding = aVar.f37500a;
        AbstractC6173w2 abstractC6173w2 = viewDataBinding instanceof AbstractC6173w2 ? (AbstractC6173w2) viewDataBinding : null;
        if (abstractC6173w2 == null || (view = abstractC6173w2.f30564d) == null) {
            return;
        }
        ViewTreeObserverOnPreDrawListenerC6775t.a(view, new p(playlistPageController, view));
    }

    private final AbstractC3245w<?> addTrackModel(final MediaEntity item, final int pos) {
        Float downloadProgress;
        boolean zT;
        Long durationInMillis;
        Float previewProgress;
        Boolean boolIsPreviewPlaying;
        Boolean boolIsPlaying;
        String artistName;
        String name;
        androidx.lifecycle.C viewLifecycleOwner = this.callbacks.getViewLifecycleOwner();
        p337q7.e eVar = new p337q7.e(item);
        eVar.l = viewLifecycleOwner;
        eVar.p(item.getId() + pos);
        Integer numValueOf = null;
        if (shouldShowTrackPosition()) {
            LibraryAttributes libraryAttributes = item.getLibraryAttributes();
            ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
            Integer numValueOf2 = itemLibraryAttributes != null ? Integer.valueOf(itemLibraryAttributes.getPositionInPlaylist()) : null;
            if (this.isInSearchMode) {
                if (numValueOf2 == null || numValueOf2.intValue() <= 0) {
                    int searchItemPos = this.callbacks.getSearchItemPos(item) + 1;
                    eVar.t();
                    eVar.f69441H = searchItemPos;
                } else {
                    int iIntValue = numValueOf2.intValue();
                    eVar.t();
                    eVar.f69441H = iIntValue;
                }
            } else if (numValueOf2 == null || numValueOf2.intValue() <= 0) {
                eVar.t();
                eVar.f69441H = pos + 1;
            } else {
                int iIntValue2 = numValueOf2.intValue();
                eVar.t();
                eVar.f69441H = iIntValue2;
            }
        }
        Attributes attributes = item.getAttributes();
        if (attributes != null && (name = attributes.getName()) != null) {
            eVar.t();
            eVar.f69443M = name;
        }
        Attributes attributes2 = item.getAttributes();
        if (attributes2 != null && (artistName = attributes2.getArtistName()) != null) {
            eVar.t();
            eVar.f69444Q = artistName;
        }
        Attributes attributes3 = item.getAttributes();
        String contentRating = attributes3 != null ? attributes3.getContentRating() : null;
        boolean z10 = contentRating == null || contentRating.length() == 0;
        eVar.t();
        eVar.f69447V = !z10;
        Attributes attributes4 = item.getAttributes();
        if (attributes4 != null && (boolIsPlaying = attributes4.getIsPlaying()) != null) {
            boolean zBooleanValue = boolIsPlaying.booleanValue();
            eVar.t();
            eVar.f69446U = zBooleanValue;
        }
        Attributes attributes5 = item.getAttributes();
        if (attributes5 != null && (boolIsPreviewPlaying = attributes5.getIsPreviewPlaying()) != null) {
            boolean zBooleanValue2 = boolIsPreviewPlaying.booleanValue();
            eVar.t();
            eVar.f69455d0 = zBooleanValue2;
        }
        Attributes attributes6 = item.getAttributes();
        if (attributes6 != null && (previewProgress = attributes6.getPreviewProgress()) != null) {
            float fFloatValue = previewProgress.floatValue();
            eVar.t();
            eVar.f69456e0 = fFloatValue;
        }
        boolean z11 = this.playlistPresenter.f38571b;
        eVar.t();
        eVar.f69448W = z11;
        boolean zIsItemAvailable = isItemAvailable(item);
        eVar.t();
        eVar.f69450Y = zIsItemAvailable;
        boolean zG = b.c.g(item);
        eVar.t();
        eVar.f69457f0 = zG;
        Attributes attributes7 = item.getAttributes();
        if (attributes7 != null && (durationInMillis = attributes7.getDurationInMillis()) != null) {
            String strD = b.c.d(durationInMillis.longValue());
            eVar.t();
            eVar.f69445T = strD;
        }
        boolean zC = kotlin.jvm.internal.l.c(this.callbacks.isItemInSession(item), Boolean.TRUE);
        eVar.t();
        eVar.f69449X = zC;
        if (!item.isAvailable()) {
            eVar.R(100);
        } else if (item.getLibraryAttributes() != null) {
            LibraryAttributes libraryAttributes2 = item.getLibraryAttributes();
            Integer numValueOf3 = libraryAttributes2 != null ? Integer.valueOf(libraryAttributes2.getActionButtonState()) : null;
            if ((numValueOf3 != null && numValueOf3.intValue() == 4) || (numValueOf3 != null && numValueOf3.intValue() == 2)) {
                LibraryAttributes libraryAttributes3 = item.getLibraryAttributes();
                if (libraryAttributes3 != null) {
                    numValueOf = Integer.valueOf(libraryAttributes3.getActionButtonState());
                }
            } else {
                com.apple.android.music.download.controller.a.f43025a.getClass();
                numValueOf = Integer.valueOf(com.apple.android.music.download.controller.a.i(item));
            }
            eVar.R(numValueOf != null ? numValueOf.intValue() : 0);
        } else {
            eVar.R(0);
        }
        LibraryAttributes libraryAttributes4 = item.getLibraryAttributes();
        if (libraryAttributes4 == null || !libraryAttributes4.getIsDownloaded()) {
            Attributes attributes8 = item.getAttributes();
            if (attributes8 != null && (downloadProgress = attributes8.getDownloadProgress()) != null) {
                float fFloatValue2 = downloadProgress.floatValue();
                eVar.t();
                eVar.f69454c0 = fFloatValue2;
            }
        } else {
            Attributes attributes9 = item.getAttributes();
            if (attributes9 != null) {
                attributes9.setDownloadProgress(Float.valueOf(0.0f));
            }
        }
        Object objJ = this.callbacks.j();
        kotlin.jvm.internal.l.e(objJ, "null cannot be cast to non-null type com.apple.android.music.common.BaseViewModel");
        boolean z12 = !((BaseViewModel) objJ).getHasNetworkConnection();
        eVar.t();
        eVar.f69452a0 = z12;
        Boolean bool = this.buildPassCollabEnabled;
        if (bool != null) {
            zT = bool.booleanValue();
        } else {
            zT = C4153i.t();
            this.buildPassCollabEnabled = Boolean.valueOf(zT);
        }
        boolean z13 = zT && mediaEntityHasCollabAttributes(item) && !this.playlistPresenter.f38571b;
        eVar.t();
        eVar.f69458g0 = z13;
        f colorScheme = this.buildPassColorScheme;
        if (colorScheme == null) {
            colorScheme = getColorScheme();
            this.buildPassColorScheme = colorScheme;
        }
        eVar.t();
        eVar.f69451Z = colorScheme;
        if (this.playlist != null) {
            com.airbnb.epoxy.e0 e0Var = new com.airbnb.epoxy.e0() { // from class: o7.Z
                @Override // com.airbnb.epoxy.e0
                public final void i(AbstractC3245w abstractC3245w, Object obj, View view, int i10) {
                    PlaylistPageController.addTrackModel$lambda$91$lambda$84(this, item, pos, (e) abstractC3245w, (d.a) obj, view, i10);
                }
            };
            eVar.t();
            eVar.f69459h0 = new q0(e0Var);
            T1 t9 = new T1(this, item, pos);
            eVar.t();
            eVar.f69460i0 = new q0(t9);
            com.airbnb.epoxy.e0 e0Var2 = new com.airbnb.epoxy.e0() { // from class: o7.a0
                @Override // com.airbnb.epoxy.e0
                public final void i(AbstractC3245w abstractC3245w, Object obj, View view, int i10) {
                    PlaylistPageController.addTrackModel$lambda$91$lambda$86(this, item, pos, (e) abstractC3245w, (d.a) obj, view, i10);
                }
            };
            eVar.t();
            eVar.f69461j0 = new q0(e0Var2);
            com.airbnb.epoxy.e0 e0Var3 = new com.airbnb.epoxy.e0() { // from class: o7.b0
                @Override // com.airbnb.epoxy.e0
                public final void i(AbstractC3245w abstractC3245w, Object obj, View view, int i10) {
                    PlaylistPageController playlistPageController = this;
                    MediaEntity mediaEntity = item;
                    PlaylistPageController.addTrackModel$lambda$91$lambda$87(pos, playlistPageController, mediaEntity, (e) abstractC3245w, (d.a) obj, view, i10);
                }
            };
            eVar.t();
            eVar.f69462k0 = new q0(e0Var3);
            b0<p337q7.e, q7.d.a> b0Var = new b0() { // from class: o7.c0
                @Override // com.airbnb.epoxy.b0
                public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
                    PlaylistPageController.addTrackModel$lambda$91$lambda$90(this, item, pos, (e) abstractC3245w, (d.a) obj, i10);
                }
            };
            eVar.t();
            eVar.f69487m0 = b0Var;
        }
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTrackModel$lambda$91$lambda$84(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, p337q7.e eVar, q7.d.a aVar, View view, int i11) {
        int i12;
        MediaEntity mediaEntity2;
        Attributes attributes;
        Attributes attributes2;
        boolean zC = false;
        if (playlistPageController.playlistPresenter.f38571b) {
            if (!kotlin.jvm.internal.l.c(playlistPageController.currentlyPreviewingSuggestedItem, mediaEntity)) {
                MediaEntity mediaEntity3 = playlistPageController.currentlyPreviewingSuggestedItem;
                if (mediaEntity3 != null && (attributes2 = mediaEntity3.getAttributes()) != null) {
                    zC = kotlin.jvm.internal.l.c(attributes2.getIsPreviewPlaying(), Boolean.TRUE);
                }
                if (zC && (mediaEntity2 = playlistPageController.currentlyPreviewingSuggestedItem) != null && (attributes = mediaEntity2.getAttributes()) != null) {
                    attributes.setPreviewPlaying(Boolean.FALSE);
                }
            }
            playlistPageController.callbacks.k(mediaEntity);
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
                p318p7.a aVar2 = new p318p7.a((MediaEntity[]) searchResultItems.toArray(new MediaEntity[0]), playlistPageController.arguments, playlistPageController.playlist);
                com.apple.android.music.player.L0.x(aVar2, aVar2.getItemAtIndex(i12), playlistPageController.context, null, new android.util.Pair[0], 24);
                return;
            }
        }
        p297o7.E e10 = playlistPageController.playlistPageViewController;
        Playlist playlist = playlistPageController.playlist;
        kotlin.jvm.internal.l.d(playlist);
        kotlin.jvm.internal.l.d(view);
        e10.L0(playlist, mediaEntity, view, playlistItemIndex, playlistPageController.arguments);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addTrackModel$lambda$91$lambda$85(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, p337q7.e eVar, q7.d.a aVar, View view, int i11) {
        playlistPageController.getPlaylistItemIndex(mediaEntity);
        p297o7.E e10 = playlistPageController.playlistPageViewController;
        Playlist playlist = playlistPageController.playlist;
        kotlin.jvm.internal.l.d(playlist);
        kotlin.jvm.internal.l.d(view);
        return e10.M0(playlist, mediaEntity, view, i11 - 1, playlistPageController.arguments);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTrackModel$lambda$91$lambda$86(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, p337q7.e eVar, q7.d.a aVar, View view, int i11) {
        playlistPageController.getPlaylistItemIndex(mediaEntity);
        p297o7.E e10 = playlistPageController.playlistPageViewController;
        Playlist playlist = playlistPageController.playlist;
        kotlin.jvm.internal.l.d(playlist);
        kotlin.jvm.internal.l.d(view);
        e10.M0(playlist, mediaEntity, view, i11 - 1, playlistPageController.arguments);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTrackModel$lambda$91$lambda$87(int i10, PlaylistPageController playlistPageController, MediaEntity item, p337q7.e eVar, q7.d.a aVar, View view, int i11) {
        p297o7.E e10 = playlistPageController.playlistPageViewController;
        Playlist playlist = playlistPageController.playlist;
        kotlin.jvm.internal.l.d(playlist);
        e10.getClass();
        kotlin.jvm.internal.l.g(item, "item");
        ReactionsFragment reactionsFragment = new ReactionsFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("mediaentity_item", item);
        Long persistentId = playlist.getPersistentId();
        bundle.putLong("medialibrary_pid", persistentId != null ? persistentId.longValue() : 0L);
        reactionsFragment.setArguments(bundle);
        reactionsFragment.show(e10.I().M(), Association.REACTIONS_ASSOCIATION_KEY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTrackModel$lambda$91$lambda$90(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, p337q7.e eVar, q7.d.a aVar, int i11) {
        aVar.i().setOnClickListener(new com.apple.android.music.search.fragments.viewpager.w(1));
        aVar.d().setOnCheckedChangeListener(new com.apple.android.music.search.fragments.viewpager.x(i10, playlistPageController, mediaEntity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTrackModel$lambda$91$lambda$90$lambda$89(PlaylistPageController playlistPageController, MediaEntity mediaEntity, int i10, CompoundButton compoundButton, boolean z10) {
        kotlin.jvm.internal.l.g(compoundButton, "<unused var>");
        if (z10) {
            p297o7.A a10 = playlistPageController.callbacks;
            Playlist playlist = playlistPageController.playlist;
            kotlin.jvm.internal.l.d(playlist);
            a10.o(mediaEntity, playlist, i10);
            return;
        }
        p297o7.A a11 = playlistPageController.callbacks;
        Playlist playlist2 = playlistPageController.playlist;
        kotlin.jvm.internal.l.d(playlist2);
        a11.a(mediaEntity, playlist2, i10);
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
    public static final Object animateHeader$lambda$159(kotlin.jvm.internal.F f10, boolean z10, final PlaylistPageController playlistPageController, final boolean z11) {
        final ImageView imageView;
        View view = (View) f10.f62969a;
        if (view == null || (imageView = (ImageView) view.findViewById(R.id.icon_search)) == null) {
            return null;
        }
        if (!z10) {
            return C1699g.c(E.a.g(playlistPageController.callbacks.getViewLifecycleOwner()), null, null, new r(2, null), 3).G(new p308oi.l() { // from class: o7.d0
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    return PlaylistPageController.animateHeader$lambda$159$lambda$158$lambda$157(this.f66957a, imageView, z11, (Throwable) obj);
                }
            });
        }
        playlistPageController.setSearchWidgetIcon(imageView, z11);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit animateHeader$lambda$159$lambda$158$lambda$157(PlaylistPageController playlistPageController, ImageView imageView, boolean z10, Throwable th2) {
        playlistPageController.animateSearchWidgetIcon(imageView, z10);
        return Unit.f62964a;
    }

    private final Animator animateNonUberHeader(boolean isExpand, J3 binding, long animDuration) {
        ValueAnimator valueAnimatorCreatePlaybackButtonCrossFadeAnimation;
        ObjectAnimator objectAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfInt;
        float dimension = this.context.getResources().getDimension(R.dimen.search_filter_margin_bottom);
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.default_padding);
        int i10 = dimensionPixelSize * 2;
        View view = binding.f70235l0.f30564d;
        kotlin.jvm.internal.l.d(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int i11 = marginLayoutParams != null ? marginLayoutParams.topMargin : 0;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        int iMax = Math.max(i10, i11 + (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0));
        AbstractC6020n1 abstractC6020n1 = binding.f70235l0;
        int height = (abstractC6020n1.f30564d.getHeight() + iMax) - p347qi.a.b(dimension);
        int i12 = 1;
        final View[] viewArr = {binding.f70221X, binding.f70222Y, binding.f70234k0, binding.f70231h0, binding.f70238o0.f30564d, binding.f70227d0, binding.f70225b0, binding.f70229f0};
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        View view2 = abstractC6020n1.f30564d;
        View view3 = binding.f70233j0;
        ConstraintLayout constraintLayout = binding.f70232i0;
        AbstractC6121t1 abstractC6121t1 = binding.f70236m0;
        if (isExpand) {
            C3260c c3260c = HEIGHT_PROPERTY;
            Object tag = constraintLayout.getTag(R.id.original_height);
            kotlin.jvm.internal.l.e(tag, "null cannot be cast to non-null type kotlin.Int");
            objectAnimatorOfInt = ObjectAnimator.ofInt(constraintLayout, c3260c, height, ((Integer) tag).intValue());
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o7.e0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PlaylistPageController.animateNonUberHeader$lambda$163(viewArr, valueAnimator);
                }
            });
            Property property = View.TRANSLATION_Y;
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, 0.0f);
            valueAnimatorOfFloat = ObjectAnimator.ofFloat(abstractC6121t1.f30564d, (Property<View, Float>) property, 0.0f);
            if (valueAnimatorOfFloat == null) {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.0f);
                kotlin.jvm.internal.l.f(valueAnimatorOfFloat, "ofFloat(...)");
            }
            kotlin.jvm.internal.l.f(view2, "getRoot(...)");
            View view4 = abstractC6121t1.f30564d;
            kotlin.jvm.internal.l.f(view4, "getRoot(...)");
            valueAnimatorCreatePlaybackButtonCrossFadeAnimation = createPlaybackButtonCrossFadeAnimation(view2, view4, true);
            objectAnimatorOfFloat = view3 != null ? ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f) : null;
        } else {
            ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(constraintLayout, HEIGHT_PROPERTY, constraintLayout.getHeight(), height);
            valueAnimatorOfFloat2.addUpdateListener(new Gf.d(viewArr, i12));
            float f10 = dimensionPixelSize - dimension;
            float y10 = view2.getY();
            Property property2 = View.Y;
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property2, y10, f10);
            ValueAnimator valueAnimatorOfFloat3 = ObjectAnimator.ofFloat(abstractC6121t1.f30564d, (Property<View, Float>) property2, y10, f10);
            if (valueAnimatorOfFloat3 == null) {
                valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 0.0f);
                kotlin.jvm.internal.l.f(valueAnimatorOfFloat3, "ofFloat(...)");
            }
            kotlin.jvm.internal.l.f(view2, "getRoot(...)");
            View view5 = abstractC6121t1.f30564d;
            kotlin.jvm.internal.l.f(view5, "getRoot(...)");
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
            animatorSet.addListener(new t(binding, objectAnimatorOfFloat2, valueAnimatorOfFloat, objectAnimatorOfFloat));
        }
        animatorSet.setDuration(animDuration);
        animatorSet.setInterpolator(HEADER_ANIMATION_INTERPOLATOR);
        this.isHeaderAnimating = true;
        animatorSet.start();
        return animatorSet;
    }

    public static /* synthetic */ Animator animateNonUberHeader$default(PlaylistPageController playlistPageController, boolean z10, J3 j10, long j11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j11 = HEADER_ANIMATION_DURATION;
        }
        return playlistPageController.animateNonUberHeader(z10, j10, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateNonUberHeader$lambda$163(View[] viewArr, ValueAnimator animation) {
        kotlin.jvm.internal.l.g(animation, "animation");
        for (View view : viewArr) {
            if (view != null) {
                view.setAlpha(animation.getAnimatedFraction());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateNonUberHeader$lambda$168(View[] viewArr, ValueAnimator animation) {
        kotlin.jvm.internal.l.g(animation, "animation");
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
            animatedVectorDrawable.registerAnimationCallback(new u((AnimatedVectorDrawable) drawable, view, i10));
        } else if (drawable instanceof p451w5.d) {
            p451w5.d dVar = (p451w5.d) drawable;
            dVar.start();
            dVar.b(new v((p451w5.d) drawable, view, i10));
        }
    }

    private final Animator animateUberHeader(boolean isExpand, M3 binding, long animDuration) {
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
        View viewI = this.callbacks.i();
        if (viewI == null) {
            return null;
        }
        int iD = f1.d(this.context);
        View viewFindViewById = viewI.findViewById(R.id.collection_search_view_content);
        int height = (iD - viewFindViewById.getHeight()) / 2;
        int height2 = viewI.getHeight();
        ViewGroup.LayoutParams layoutParams = viewI.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int i12 = marginLayoutParams != null ? marginLayoutParams.topMargin : 0;
        ViewGroup.LayoutParams layoutParams2 = viewI.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        int i13 = (((i12 + (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0)) + height2) - iD) + height;
        int height3 = binding.f70498n0.f30564d.getHeight() + i13;
        AbstractC6020n1 abstractC6020n1 = binding.f70498n0;
        View view = abstractC6020n1.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        int i14 = height3 + (marginLayoutParams3 != null ? marginLayoutParams3.bottomMargin : 0);
        if (viewI.getTag(R.id.original_margin) == null) {
            i10 = 0;
            i11 = 1;
            viewI.setPadding(viewI.getPaddingLeft(), viewI.getPaddingTop(), viewI.getPaddingRight(), height);
            ViewGroup.LayoutParams layoutParams4 = viewI.getLayoutParams();
            if (layoutParams4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
            viewI.setTag(R.id.original_margin, Integer.valueOf(marginLayoutParams4.bottomMargin));
            marginLayoutParams4.bottomMargin -= height;
            viewI.setLayoutParams(marginLayoutParams4);
        } else {
            i10 = 0;
            i11 = 1;
        }
        CustomTextView customTextView = binding.f70490f0;
        CustomTextView customTextView2 = binding.f70486b0;
        CustomImageView customImageView = binding.f70489e0;
        TextureView textureView = binding.f70497m0;
        View view2 = binding.f70493i0;
        View view3 = binding.f70494j0;
        View view4 = binding.f70496l0;
        FlexboxLayout flexboxLayout = binding.f70484Z;
        EditorsTextParagraph editorsTextParagraph = binding.f70488d0;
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
        final f.b bVarA = f.b.a.a(isDarkArtwork());
        View view5 = binding.f30564d;
        int i15 = (int) (i11 * view5.getResources().getDisplayMetrics().density);
        int color = view5.getContext().getColor(R.color.collection_search_filter_uber_background);
        Drawable background = viewFindViewById.getBackground();
        final GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        m7.d.a aVarC = getColorScheme().c();
        final ImageView imageView = (ImageView) viewI.findViewById(R.id.icon_search);
        View view6 = abstractC6020n1.f30564d;
        int i16 = aVarC.f65136b;
        ConstraintLayout constraintLayout = binding.f70491g0;
        AbstractC6121t1 abstractC6121t1 = binding.f70499o0;
        int i17 = bVarA.f65151a;
        if (isExpand) {
            C3260c c3260c = HEIGHT_PROPERTY;
            Object tag = constraintLayout.getTag(R.id.original_height);
            kotlin.jvm.internal.l.e(tag, "null cannot be cast to non-null type kotlin.Int");
            objectAnimatorOfInt = ObjectAnimator.ofInt(constraintLayout, c3260c, i14, ((Integer) tag).intValue());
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
            View view7 = abstractC6121t1.f30564d;
            float[] fArr2 = new float[1];
            fArr2[i10] = 0.0f;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view7, (Property<View, Float>) property, fArr2);
            kotlin.jvm.internal.l.f(view6, "getRoot(...)");
            View view8 = abstractC6121t1.f30564d;
            kotlin.jvm.internal.l.f(view8, "getRoot(...)");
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
                    PlaylistPageController.animateUberHeader$lambda$199$lambda$183$lambda$182(gradientDrawable, bVarA, valueAnimator);
                }
            });
            valueAnimatorOfObject2 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i16), -1);
            valueAnimatorOfObject2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o7.i0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PlaylistPageController.animateUberHeader$lambda$199$lambda$186$lambda$185(imageView, valueAnimator);
                }
            });
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewI, (Property<View, Float>) property, 0.0f);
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
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(abstractC6121t1.f30564d, (Property<View, Float>) property2, y10, f10);
            kotlin.jvm.internal.l.f(view6, "getRoot(...)");
            View view9 = abstractC6121t1.f30564d;
            kotlin.jvm.internal.l.f(view9, "getRoot(...)");
            valueAnimatorCreatePlaybackButtonCrossFadeAnimation = createPlaybackButtonCrossFadeAnimation(view6, view9, false);
            valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(color), Integer.valueOf(i17));
            valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o7.k0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PlaylistPageController.animateUberHeader$lambda$199$lambda$191$lambda$190(gradientDrawable, bVarA, valueAnimator);
                }
            });
            valueAnimatorOfInt = ValueAnimator.ofInt(0, i15);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o7.l0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PlaylistPageController.animateUberHeader$lambda$199$lambda$193$lambda$192(gradientDrawable, bVarA, valueAnimator);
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
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewI, (Property<View, Float>) View.TRANSLATION_Y, 0.0f, height - iD);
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
            animatorSet.addListener(new x(binding, objectAnimatorOfFloat3, objectAnimatorOfFloat));
        }
        animatorSet.setDuration(animDuration);
        animatorSet.setInterpolator(HEADER_ANIMATION_INTERPOLATOR);
        this.isHeaderAnimating = true;
        animatorSet.start();
        return animatorSet;
    }

    public static /* synthetic */ Animator animateUberHeader$default(PlaylistPageController playlistPageController, boolean z10, M3 m10, long j10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j10 = HEADER_ANIMATION_DURATION;
        }
        return playlistPageController.animateUberHeader(z10, m10, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateUberHeader$lambda$199$lambda$178(View[] viewArr, ValueAnimator animation) {
        kotlin.jvm.internal.l.g(animation, "animation");
        for (View view : viewArr) {
            view.setAlpha(animation.getAnimatedFraction());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateUberHeader$lambda$199$lambda$181$lambda$180(GradientDrawable gradientDrawable, ValueAnimator animator) {
        kotlin.jvm.internal.l.g(animator, "animator");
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
    public static final void animateUberHeader$lambda$199$lambda$183$lambda$182(GradientDrawable gradientDrawable, f.b bVar, ValueAnimator animator) {
        kotlin.jvm.internal.l.g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        if (gradientDrawable != null) {
            gradientDrawable.setStroke(iIntValue, bVar.f65152b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateUberHeader$lambda$199$lambda$186$lambda$185(ImageView imageView, ValueAnimator animator) {
        kotlin.jvm.internal.l.g(animator, "animator");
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
        kotlin.jvm.internal.l.g(animation, "animation");
        float animatedFraction = 1 - animation.getAnimatedFraction();
        for (View view : viewArr) {
            view.setAlpha(animatedFraction);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateUberHeader$lambda$199$lambda$191$lambda$190(GradientDrawable gradientDrawable, f.b bVar, ValueAnimator animator) {
        kotlin.jvm.internal.l.g(animator, "animator");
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
            gradientDrawable.setColorFilter(new PorterDuffColorFilter(bVar.f65151a, bVar.f65153c));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateUberHeader$lambda$199$lambda$193$lambda$192(GradientDrawable gradientDrawable, f.b bVar, ValueAnimator animator) {
        kotlin.jvm.internal.l.g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        if (gradientDrawable != null) {
            gradientDrawable.setStroke(iIntValue, bVar.f65152b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateUberHeader$lambda$199$lambda$196$lambda$195(ImageView imageView, ValueAnimator animator) {
        kotlin.jvm.internal.l.g(animator, "animator");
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
        p089e.i iVar = this.context;
        d0 d0Var = new d0(kotlin.jvm.internal.G.f62970a.b(MainActivityViewModel.class), new z(iVar), new y(iVar), new A(iVar));
        boolean z10 = this.context.getResources().getBoolean(R.bool.draws_under_system_bars);
        int iIntValue = (!z10 || (value2 = centerViewInRemainingScreenSpace$lambda$105(d0Var).getLiveStatusBarHeight().getValue()) == null) ? 0 : value2.intValue();
        int iIntValue2 = (!z10 || (value = centerViewInRemainingScreenSpace$lambda$105(d0Var).getLiveNavBarHeight().getValue()) == null) ? 0 : value.intValue();
        int i11 = this.context.getResources().getDisplayMetrics().heightPixels + iIntValue + iIntValue2;
        Integer value3 = centerViewInRemainingScreenSpace$lambda$105(d0Var).getLiveNavTabsHeight().getValue();
        int iIntValue3 = iIntValue2 + (value3 != null ? value3.intValue() : 0);
        Integer value4 = centerViewInRemainingScreenSpace$lambda$105(d0Var).getLiveMiniPlayerHeight().getValue();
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

    private static final MainActivityViewModel centerViewInRemainingScreenSpace$lambda$105(p020ai.k<MainActivityViewModel> kVar) {
        return kVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkPendingRestoreHeader(AbstractC3245w<?> boundModel, ViewDataBinding binding) {
        Pair<Long, Boolean> pair = this.mPendingRestorePropertiesHeader;
        if (pair != null) {
            boolean zBooleanValue = pair.getSecond().booleanValue();
            Pair<Long, Boolean> pair2 = this.mPendingRestorePropertiesHeader;
            if (pair2 == null || boundModel.f37592a != pair2.getFirst().longValue()) {
                return;
            }
            animateHeader(zBooleanValue, 1L, binding);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createAndAssignMotionManager(TextureView textureView, String str, String str2) {
        TextureView.SurfaceTextureListener surfaceTextureListener = textureView.getSurfaceTextureListener();
        Y7.d dVar = surfaceTextureListener instanceof Y7.d ? (Y7.d) surfaceTextureListener : null;
        if (dVar != null) {
            dVar.e();
        }
        Y7.d dVar2 = new Y7.d(str, this.mMotionMgrRegistry, null, str2, 52);
        if (textureView.getWidth() > 0 && textureView.getHeight() > 0) {
            dVar2.f(textureView.getWidth(), textureView.getHeight());
            SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
            if (surfaceTexture != null) {
                dVar2.d(surfaceTexture);
            }
        } else if (!textureView.isLaidOut() || textureView.isLayoutRequested()) {
            textureView.addOnLayoutChangeListener(new B(textureView, dVar2));
        } else if (textureView.getSurfaceTextureListener() == dVar2) {
            dVar2.f(textureView.getWidth(), textureView.getHeight());
            SurfaceTexture surfaceTexture2 = textureView.getSurfaceTexture();
            if (surfaceTexture2 != null) {
                dVar2.d(surfaceTexture2);
            }
        }
        textureView.setSurfaceTextureListener(dVar2);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x008a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:48:0x0154  */
    /* JADX WARN: Code duplicated, block: B:50:0x0159  */
    /* JADX WARN: Multi-variable type inference failed */
    private final void createArtworkRecipeCover(Playlist playlist, CoverArtworkRecipe savedCoverRecipe) {
        List<String> listZ;
        List<String> list;
        InterfaceC1721r0 interfaceC1721r0;
        Attributes attributes;
        String name;
        int iA;
        View view;
        ViewGroup viewGroup;
        Relationship relationship;
        MediaEntity[] entities;
        if (savedCoverRecipe == null) {
            Map<String, Relationship> relationships = playlist.getRelationships();
            MediaEntity mediaEntity = (relationships == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities);
            if (mediaEntity != null) {
                listZ = p277n7.a.b(mediaEntity);
            } else {
                list = null;
            }
            interfaceC1721r0 = this.recipeCoverBitmapCreationJob;
            if ((interfaceC1721r0 != null || interfaceC1721r0.z()) && list != null) {
                p123fc.d dVar = new p123fc.d(this.context, null == true ? 1 : 0, 6, 0);
                dVar.setIncomingColors(list);
                attributes = playlist.getAttributes();
                if (attributes != null) {
                    name = attributes.getName();
                } else {
                    name = null;
                }
                iA = n7.a.b.EXPRESSION_9.a();
                p277n7.a.C0776a c0776a = new p277n7.a.C0776a(name, iA, list, -1, null, null, null, dVar, null, 880);
                if (savedCoverRecipe == null) {
                    CoverArtworkRecipe coverArtworkRecipe = new CoverArtworkRecipe((String) null, Integer.valueOf(iA), new ColorInfo(list.get(0), list.get(1), list.get(2), list.get(3)), String.format("#%06X", Arrays.copyOf(new Object[]{16777215}, 1)), 1, (C5263g) null);
                    this.callbacks.l(coverArtworkRecipe);
                    coverArtworkRecipe.toString();
                }
                E2 e10 = (E2) androidx.databinding.g.d(LayoutInflater.from(this.context), R.layout.cover_expression_holder, null, false, androidx.databinding.g.f30585b);
                ComposeView composeView = e10.f69840b0;
                composeView.setViewCompositionStrategy(i1.a.f67930a);
                composeView.setContent(new H0.h(-944378457, new D(c0776a), true));
                e10.f69840b0.setVisibility(0);
                e10.r0(-1);
                e10.setTitle(c0776a.f65764a);
                e10.n();
                this.recipeCoverBitmapCreationJob = C1699g.c(E.a.g(this.callbacks.getViewLifecycleOwner()), null, null, new C(dVar, e10, this, null), 3);
                view = e10.f30564d;
                view.setAlpha(0.0f);
                View root = this.callbacks.getRoot();
                viewGroup = root instanceof ViewGroup ? (ViewGroup) root : null;
                if (viewGroup != null) {
                    viewGroup.addView(view);
                }
                dVar.j(true);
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
        listZ = p042bi.v.Z(p042bi.o.v(color1, color2, color3, colorInfo4 != null ? colorInfo4.getColor4() : null));
        list = listZ;
        interfaceC1721r0 = this.recipeCoverBitmapCreationJob;
        if (interfaceC1721r0 != null) {
        }
        p123fc.d dVar2 = new p123fc.d(this.context, null == true ? 1 : 0, 6, 0);
        dVar2.setIncomingColors(list);
        attributes = playlist.getAttributes();
        if (attributes != null) {
            name = attributes.getName();
        } else {
            name = null;
        }
        iA = n7.a.b.EXPRESSION_9.a();
        p277n7.a.C0776a c0776a2 = new p277n7.a.C0776a(name, iA, list, -1, null, null, null, dVar2, null, 880);
        if (savedCoverRecipe == null) {
            CoverArtworkRecipe coverArtworkRecipe2 = new CoverArtworkRecipe((String) null, Integer.valueOf(iA), new ColorInfo(list.get(0), list.get(1), list.get(2), list.get(3)), String.format("#%06X", Arrays.copyOf(new Object[]{16777215}, 1)), 1, (C5263g) null);
            this.callbacks.l(coverArtworkRecipe2);
            coverArtworkRecipe2.toString();
        }
        E2 e11 = (E2) androidx.databinding.g.d(LayoutInflater.from(this.context), R.layout.cover_expression_holder, null, false, androidx.databinding.g.f30585b);
        ComposeView composeView2 = e11.f69840b0;
        composeView2.setViewCompositionStrategy(i1.a.f67930a);
        composeView2.setContent(new H0.h(-944378457, new D(c0776a2), true));
        e11.f69840b0.setVisibility(0);
        e11.r0(-1);
        e11.setTitle(c0776a2.f65764a);
        e11.n();
        this.recipeCoverBitmapCreationJob = C1699g.c(E.a.g(this.callbacks.getViewLifecycleOwner()), null, null, new C(dVar2, e11, this, null), 3);
        view = e11.f30564d;
        view.setAlpha(0.0f);
        View root2 = this.callbacks.getRoot();
        if (root2 instanceof ViewGroup) {
        }
        if (viewGroup != null) {
            viewGroup.addView(view);
        }
        dVar2.j(true);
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
                PlaylistPageController.createPlaybackButtonClickListener$lambda$205(this.f66924a, passPlaylistParam, view);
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
                p297o7.E e10 = playlistPageController.playlistPageViewController;
                kotlin.jvm.internal.l.d(view);
                e10.J0(playlist, view, playlistPageController.arguments);
                return;
            }
            return;
        }
        p297o7.E e11 = playlistPageController.playlistPageViewController;
        kotlin.jvm.internal.l.d(view);
        Bundle bundle = playlistPageController.arguments;
        Playlist playlist2 = playlistPageController.playlist;
        if (!z10) {
            playlist2 = null;
        }
        e11.getClass();
        kotlin.jvm.internal.l.g(item, "item");
        if (view.getId() == R.id.button_play || view.getId() == R.id.button_play_uber || view.getId() == R.id.button_play_knockout) {
            p318p7.a aVar = new p318p7.a((MediaEntity[]) item.toArray(new MediaEntity[0]), bundle, playlist2);
            CollectionItemView itemAtIndex = aVar.getItemAtIndex(0);
            BaseActivity baseActivityK = e11.K();
            kotlin.jvm.internal.l.f(baseActivityK, "getContext(...)");
            com.apple.android.music.player.L0.y(aVar, itemAtIndex, false, true, baseActivityK, null, null, new android.util.Pair[0], null, 256);
            return;
        }
        if (view.getId() == R.id.button_shuffle || view.getId() == R.id.button_shuffle_uber || view.getId() == R.id.button_shuffle_knockout) {
            p318p7.a aVar2 = new p318p7.a((MediaEntity[]) item.toArray(new MediaEntity[0]), bundle, playlist2);
            CollectionItemView itemAtIndex2 = aVar2.getItemAtIndex(0);
            BaseActivity baseActivityK2 = e11.K();
            kotlin.jvm.internal.l.f(baseActivityK2, "getContext(...)");
            com.apple.android.music.player.L0.y(aVar2, itemAtIndex2, true, false, baseActivityK2, null, null, new android.util.Pair[0], null, 256);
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
        valueAnimatorOfFloat.addListener(new E(this, regularButtons, searchButtons, isExpand));
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createPlaybackButtonCrossFadeAnimation$lambda$209$lambda$208(boolean z10, View view, View view2, ValueAnimator animation) {
        kotlin.jvm.internal.l.g(animation, "animation");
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
        return getColorScheme().b();
    }

    private final f getArtworkColorScheme() {
        f artworkColorScheme = this.callbacks.j().get_artworkColorScheme();
        if (artworkColorScheme != null) {
            return artworkColorScheme;
        }
        int i10 = f.f65148k;
        return f.a.d();
    }

    public static /* synthetic */ Bitmap getBitmapFromLayoutWithComposeView$default(PlaylistPageController playlistPageController, ViewGroup viewGroup, int i10, int i11, Bitmap bitmap, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            bitmap = null;
        }
        return playlistPageController.getBitmapFromLayoutWithComposeView(viewGroup, i10, i11, bitmap);
    }

    private final f getColorScheme() {
        f colorScheme = this.callbacks.j().getColorScheme();
        if (colorScheme != null) {
            return colorScheme;
        }
        int i10 = f.f65148k;
        return f.a.d();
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
                    return ((Number) p042bi.v.a0(set)).intValue();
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
        if (p080dc.d.a().g(this.context) && isMotionEnabled) {
            Playlist playlist = this.playlist;
            boolean z10 = playlist instanceof LibraryPlaylist;
            if (z10 && (artworkTokenFlavor == ArtworkVariantType.PORTRAIT_MOTION || artworkTokenFlavor == ArtworkVariantType.MOTION)) {
                String strQ = N.q((playlist == null || (persistentId = playlist.getPersistentId()) == null) ? 0L : persistentId.longValue(), libraryArtworkToken, artworkTokenFlavor);
                if (strQ != null) {
                    return p179i7.j.INSTANCE.q(strQ);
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
        if (kotlin.jvm.internal.l.c(numValueOf, trackCount) && !this.isUserPlaylistAndEditable) {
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
            C0993k.e();
            return -1;
        }
        Set<Integer> indexesMapForItem = getIndexesMapForItem(item);
        Set<Integer> set = indexesMapForItem;
        return (set == null || set.isEmpty()) ? getItemIndexWithFormerIds(item) : ((Number) p042bi.v.a0(indexesMapForItem)).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<p020ai.u<String, String, String>> getProfileImageAttributes(Relationship collabRelationship) {
        MediaEntity mediaEntity;
        MediaEntity mediaEntity2;
        p020ai.t tVarB = p020ai.l.b(new C1031p(6));
        if (collabRelationship != null) {
            MediaEntity[] entities = collabRelationship.getEntities();
            if (entities == null || entities.length != 1) {
                MediaEntity[] entities2 = collabRelationship.getEntities();
                if (entities2 != null && entities2.length != 0) {
                    Iterator it = p042bi.n.r0(entities2).iterator();
                    loop0: while (true) {
                        mediaEntity = null;
                        while (true) {
                            p042bi.C c10 = (p042bi.C) it;
                            if (!c10.f36212a.hasNext()) {
                                break loop0;
                            }
                            p042bi.A a10 = (p042bi.A) c10.next();
                            int i10 = a10.f36208a;
                            MediaEntity mediaEntity3 = (MediaEntity) a10.f36209b;
                            if (i10 > 2) {
                                break loop0;
                            }
                            if (i10 == 0) {
                                mediaEntity3.getTitle();
                                MediaEntity[] entities3 = collabRelationship.getEntities();
                                if (entities3 != null) {
                                    mediaEntity = (MediaEntity) p042bi.n.W(0, entities3);
                                }
                            } else {
                                mediaEntity3.getTitle();
                                getProfileImageAttributes$lambda$71(tVarB).add(new p020ai.u<>(mediaEntity3.getTitle(), mediaEntity3.getImageUrl(), mediaEntity3.getArtworkBGColor()));
                            }
                        }
                    }
                } else {
                    mediaEntity = null;
                }
                if (mediaEntity != null) {
                    mediaEntity.getTitle();
                    getProfileImageAttributes$lambda$71(tVarB).add(getProfileImageAttributes$lambda$71(tVarB).size(), new p020ai.u<>(mediaEntity.getTitle(), mediaEntity.getImageUrl(), mediaEntity.getArtworkBGColor()));
                }
            } else {
                MediaEntity[] entities4 = collabRelationship.getEntities();
                if (entities4 != null && (mediaEntity2 = (MediaEntity) p042bi.n.W(0, entities4)) != null) {
                    getProfileImageAttributes$lambda$71(tVarB).add(new p020ai.u<>(mediaEntity2.getTitle(), mediaEntity2.getImageUrl(), mediaEntity2.getArtworkBGColor()));
                }
            }
        }
        if (tVarB.isInitialized()) {
            return getProfileImageAttributes$lambda$71(tVarB);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getProfileImageAttributes$lambda$70() {
        return new ArrayList();
    }

    private static final List<p020ai.u<String, String, String>> getProfileImageAttributes$lambda$71(p020ai.k<? extends List<p020ai.u<String, String, String>>> kVar) {
        return kVar.getValue();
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
                            if (kotlin.jvm.internal.l.c(meta3 != null ? meta3.getRole() : null, "Host")) {
                                String title2 = mediaEntity2.getTitle();
                                Resources resources = this.context.getResources();
                                MediaEntity[] entities3 = relationship.getEntities();
                                kotlin.jvm.internal.l.d(entities3);
                                int length = entities3.length - 1;
                                MediaEntity[] entities4 = relationship.getEntities();
                                kotlin.jvm.internal.l.d(entities4);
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
            return C4153i.j();
        }
        Playlist playlist4 = this.playlist;
        if (playlist4 == null || (attributes = playlist4.getAttributes()) == null) {
            return null;
        }
        return attributes.getCuratorName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlePlaylistActionButtonClick() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 != null) {
            if (((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
                Playlist playlist = this.playlist;
                if (playlist != null) {
                    LibraryAttributes libraryAttributes = playlist.getLibraryAttributes();
                    if (libraryAttributes != null && libraryAttributes.getActionButtonState() == 2) {
                        this.callbacks.m();
                        return;
                    }
                    com.apple.android.music.download.controller.a.f43025a.getClass();
                    boolean zO = com.apple.android.music.download.controller.a.o(playlist);
                    if (playlist.isFavoritePlaylist() && zO) {
                        p089e.i iVar = this.context;
                        if (C3427s.g(iVar instanceof BaseActivity ? (BaseActivity) iVar : null, playlist, this.callbacks.j().getLaunchMode() == 1, false)) {
                            return;
                        }
                    }
                    p297o7.E e10 = this.playlistPageViewController;
                    Bundle bundle = new Bundle();
                    bundle.putInt("launch_mode", this.callbacks.j().getLaunchMode());
                    Unit unit = Unit.f62964a;
                    e10.I0(playlist, bundle);
                    if (!zO) {
                        this.callbacks.c(playlist);
                    }
                    this.callbacks.e(playlist);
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
        String strQ = N.q(persistentId != null ? persistentId.longValue() : 0L, artworkToken, variant);
        if (strQ != null) {
            try {
                if (p179i7.j.INSTANCE.q(strQ) != null) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    private final boolean isDarkArtwork() {
        return getColorScheme().d();
    }

    private final Boolean isDirectlyRelatedContentSection(String key) {
        return this.callbacks.j().isDirectlyRelatedContent(key);
    }

    private final boolean isEmptyFavoritePlaylist(List<? extends AbstractC3245w<?>> models) {
        Playlist playlist = this.playlist;
        return playlist != null && playlist.isFavoritePlaylist() && !this.isInSearchMode && models.isEmpty();
    }

    private final boolean isEmptyItem(List<? extends AbstractC3245w<?>> models) {
        return ((AbstractC3245w) p042bi.v.e0(0, models)) instanceof p337q7.i;
    }

    private final boolean isItemAvailable(MediaEntity item) {
        Integer endPointType;
        item.isAvailable();
        Boolean bool = this.playlistPresenter.f38573d;
        LibraryAttributes libraryAttributes = item.getLibraryAttributes();
        ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
        if (itemLibraryAttributes != null) {
            itemLibraryAttributes.getEndPointType();
        }
        if (!kotlin.jvm.internal.l.c(this.playlistPresenter.f38573d, Boolean.TRUE)) {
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
        return (playlist == null || !playlist.canRemoveItems() || this.isInSearchMode || this.playlistPresenter.f38571b) ? false : true;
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
        MediaEntity mediaEntity2 = (meta == null || (associations = meta.getAssociations()) == null || (association = associations.get("collaborators")) == null || (entities = association.getEntities()) == null) ? null : (MediaEntity) p042bi.n.W(0, entities);
        return (mediaEntity2 == null || (id2 = mediaEntity2.getId()) == null || id2.length() <= 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onDragOverScroll$lambda$149$lambda$148$lambda$147(M3 m10, int i10) {
        ConstraintLayout collectionPageHeader = m10.f70491g0;
        kotlin.jvm.internal.l.f(collectionPageHeader, "collectionPageHeader");
        ViewGroup.LayoutParams layoutParams = collectionPageHeader.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        int i11 = layoutParams.height;
        ConstraintLayout constraintLayout = m10.f70491g0;
        if (i11 < 0) {
            Object tag = constraintLayout.getTag(R.id.original_height);
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            layoutParams.height = num != null ? num.intValue() : layoutParams.height;
        }
        layoutParams.height = Math.abs(i10) + layoutParams.height;
        collectionPageHeader.setLayoutParams(layoutParams);
        View[] viewArr = {m10.f70490f0, m10.f70486b0, m10.f70484Z, m10.f70499o0.f30564d, m10.f70498n0.f30564d, m10.f70488d0};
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
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            postError();
        } else if (item != null) {
            this.playlistPageViewController.K0(item, this.arguments);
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
        if ((str == null || !(!Gj.w.E(str, COVER_ARTWORK_TOKEN_START, false))) && ((artworkToken == null || !isArtworkCached(playlist, artworkToken, artworkTokenFlavor)) && version != null && colorInfo == null)) {
            if (!version.equals("0.0")) {
                version.equals("0.1");
            }
            z10 = false;
        } else {
            z10 = true;
        }
        InterfaceC1721r0 interfaceC1721r0 = this.recipeCoverBitmapCreationJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.isActive();
        }
        Objects.toString(interfaceC1721r0);
        if (z10) {
            InterfaceC1721r0 interfaceC1721r1 = this.recipeCoverBitmapCreationJob;
            if ((interfaceC1721r1 == null || !interfaceC1721r1.isActive()) && (collectionItemView = playlist.toCollectionItemView(null, false)) != null) {
                N.INSTANCE.x(new DelegatingCollectionItemView(collectionItemView, this.headerLiveImageUrls, true), artworkTokenFlavor);
            }
        }
    }

    private final void postError() {
        if (A.b.g()) {
            Qb.a.f15781a.getClass();
            if (Qb.a.j()) {
                this.callbacks.j().postError(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_ML_NOT_READY));
                return;
            }
        }
        this.callbacks.j().postError(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_SHOW_UPSELL));
    }

    private final void putBackSwipedItem(int position) {
        int i10 = getAdapter().l;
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

    private final boolean shouldAddNoResultsModel(List<? extends AbstractC3245w<?>> models) {
        return this.playlist != null && this.isInSearchMode && models.size() == 1 && isEmptyItem(models);
    }

    private final boolean shouldShowTrackPosition() {
        Attributes attributes;
        Attributes attributes2;
        Playlist playlist = this.playlist;
        if ((playlist == null || (attributes2 = playlist.getAttributes()) == null) ? false : kotlin.jvm.internal.l.c(attributes2.getIsChart(), Boolean.TRUE)) {
            return true;
        }
        Playlist playlist2 = this.playlist;
        return kotlin.jvm.internal.l.c((playlist2 == null || (attributes = playlist2.getAttributes()) == null) ? null : attributes.getPlaylistType(), Link.FEATURE_REPLAY);
    }

    private final void showEmptyFavoritePlaylistMessage() {
        Z z10 = new Z();
        z10.p("favorite_playlist_with_no_items");
        String string = this.context.getString(R.string.empty_favorite_playlist_title_msg);
        z10.t();
        z10.f38263x = string;
        String string2 = this.context.getString(R.string.empty_favorite_playlist_description_msg);
        z10.t();
        z10.f38264y = string2;
        A6.e eVar = new A6.e(this, 4);
        z10.t();
        z10.f38262k = eVar;
        A6.f fVar = new A6.f(4);
        z10.t();
        z10.l = fVar;
        add(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEmptyFavoritePlaylistMessage$lambda$97$lambda$94(PlaylistPageController playlistPageController, Z z10, AbstractC3235l.a aVar, int i10) {
        View view;
        ViewDataBinding viewDataBinding = aVar.f37500a;
        X3 x10 = viewDataBinding instanceof X3 ? (X3) viewDataBinding : null;
        if (x10 == null || (view = x10.f30564d) == null) {
            return;
        }
        ViewTreeObserverOnPreDrawListenerC6775t.a(view, new F(playlistPageController, view));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEmptyFavoritePlaylistMessage$lambda$97$lambda$96(Z z10, AbstractC3235l.a aVar) {
        View view;
        ViewDataBinding viewDataBinding = aVar.f37500a;
        X3 x10 = viewDataBinding instanceof X3 ? (X3) viewDataBinding : null;
        if (x10 == null || (view = x10.f30564d) == null) {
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
        return !(next == null || Gj.A.Q(next));
    }

    private final void startCatalogHeaderMotionIfNeeded(TextureView videoTexture, String videoAssetUrl, String playlistName) {
        TextureView.SurfaceTextureListener surfaceTextureListener = videoTexture.getSurfaceTextureListener();
        Y7.d dVar = surfaceTextureListener instanceof Y7.d ? (Y7.d) surfaceTextureListener : null;
        boolean zC = dVar != null ? true ^ kotlin.jvm.internal.l.c(dVar.f26792a, videoAssetUrl) : true;
        if (videoAssetUrl == null || !zC) {
            return;
        }
        createAndAssignMotionManager(videoTexture, videoAssetUrl, playlistName);
        restartMotion();
    }

    @Override // com.airbnb.epoxy.paging.PagedListEpoxyController
    public void addModels(List<? extends AbstractC3245w<?>> models) throws Throwable {
        kotlin.jvm.internal.l.g(models, "models");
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
            D0 d10 = new D0();
            d10.p("add_music");
            Boolean boolValueOf = Boolean.valueOf(isDarkArtwork());
            d10.t();
            d10.f37944x = boolValueOf;
            Integer numValueOf = Integer.valueOf(getArtworkBGColor());
            d10.t();
            d10.f37945y = numValueOf;
            String string = this.context.getResources().getString(R.string.playlist_edit_add_music);
            d10.t();
            d10.f37943k = string;
            A6.g gVar = new A6.g(this, 8);
            d10.t();
            d10.l = new q0(gVar);
            add(d10);
        }
        Playlist playlist2 = this.playlist;
        if (playlist2 != null && !this.isInSearchMode) {
            boolean z10 = !this.playlistPresenter.o(playlist2);
            Playlist playlist3 = this.playlist;
            kotlin.jvm.internal.l.d(playlist3);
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
        AbstractC3243u abstractC3243u;
        AbstractC3243u abstractC3243u2;
        boolean z10 = this.mPendingRestorePropertiesHeader != null;
        Animator animatorAnimateUberHeader = null;
        if (isExpand == this.isHeaderExpandRequested && !z10) {
            return null;
        }
        this.isHeaderExpandRequested = isExpand;
        if (!isExpand) {
            this.isHeaderExpanded = isExpand;
        }
        kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
        this.mPendingRestorePropertiesHeader = null;
        AbstractC3245w abstractC3245wH = getAdapter().l > 0 ? getAdapter().H() : null;
        if (abstractC3245wH instanceof K) {
            f10.f62969a = this.callbacks.h();
            if (headerBinding == null) {
                com.airbnb.epoxy.J jB = getAdapter().f37487f.f37491a.b(abstractC3245wH.f37592a);
                if (jB != null) {
                    jB.s();
                    abstractC3243u2 = jB.w;
                } else {
                    abstractC3243u2 = null;
                }
                AbstractC3235l.a aVar = abstractC3243u2 instanceof AbstractC3235l.a ? (AbstractC3235l.a) abstractC3243u2 : null;
                headerBinding = aVar != null ? aVar.f37500a : null;
            }
            J3 j10 = headerBinding instanceof J3 ? (J3) headerBinding : null;
            if (j10 != null) {
                animatorAnimateUberHeader = animateNonUberHeader(isExpand, j10, animDuration);
            } else {
                this.mPendingRestorePropertiesHeader = new Pair<>(Long.valueOf(((K) abstractC3245wH).f37592a), Boolean.valueOf(isExpand));
            }
        } else if (abstractC3245wH instanceof com.apple.android.music.L) {
            f10.f62969a = this.callbacks.i();
            if (headerBinding == null) {
                com.airbnb.epoxy.J jB2 = getAdapter().f37487f.f37491a.b(abstractC3245wH.f37592a);
                if (jB2 != null) {
                    jB2.s();
                    abstractC3243u = jB2.w;
                } else {
                    abstractC3243u = null;
                }
                AbstractC3235l.a aVar2 = abstractC3243u instanceof AbstractC3235l.a ? (AbstractC3235l.a) abstractC3243u : null;
                headerBinding = aVar2 != null ? aVar2.f37500a : null;
            }
            M3 m10 = headerBinding instanceof M3 ? (M3) headerBinding : null;
            if (m10 != null) {
                animatorAnimateUberHeader = animateUberHeader(isExpand, m10, animDuration);
            } else {
                this.mPendingRestorePropertiesHeader = new Pair<>(Long.valueOf(((com.apple.android.music.L) abstractC3245wH).f37592a), Boolean.valueOf(isExpand));
            }
        } else {
            Objects.toString(abstractC3245wH);
        }
        if (animatorAnimateUberHeader == null) {
            this.isHeaderExpanded = isExpand;
            this.isHeaderAnimating = false;
            animateHeader$lambda$159(f10, z10, this, isExpand);
            return animatorAnimateUberHeader;
        }
        if (animatorAnimateUberHeader.isStarted()) {
            animatorAnimateUberHeader.addListener(new q(isExpand));
            animateHeader$lambda$159(f10, z10, this, isExpand);
            return animatorAnimateUberHeader;
        }
        this.isHeaderExpanded = isExpand;
        this.isHeaderAnimating = false;
        animateHeader$lambda$159(f10, z10, this, isExpand);
        return animatorAnimateUberHeader;
    }

    public final void clearCachedHeader() {
        this.cachedHeader = null;
    }

    public final Bitmap getBitmapFromLayoutWithComposeView(ViewGroup view, int width, int height, Bitmap composeBitmap) {
        kotlin.jvm.internal.l.g(view, "view");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        kotlin.jvm.internal.l.f(bitmapCreateBitmap, "createBitmap(...)");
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
                com.apple.android.music.utils.i1 i1Var = com.apple.android.music.utils.i1.f51301b;
                kotlin.jvm.internal.l.d(childAt);
                i1Var.getClass();
                Bitmap bitmapV = com.apple.android.music.utils.i1.v(childAt, width, height);
                canvas.drawBitmap(bitmapV, 0.0f, 0.0f, (Paint) null);
                bitmapV.recycle();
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

    public final b getPlaylistPresenter() {
        return this.playlistPresenter;
    }

    public final int getSoftKeyboardVisibleHeight() {
        return this.softKeyboardVisibleHeight;
    }

    public final List<MediaEntity> getSuggestedItems$app_fuseRelease() {
        return this.suggestedItems;
    }

    @Override // p054c8.j
    public boolean isBuildingModelsInProgress() {
        return super.isBuildingModels();
    }

    /* JADX INFO: renamed from: isHeaderAnimating, reason: from getter */
    public final boolean getIsHeaderAnimating() {
        return this.isHeaderAnimating;
    }

    public final boolean isHeaderBound() {
        if (getAdapter().l <= 0) {
            return false;
        }
        AbstractC3245w abstractC3245wH = getAdapter().H();
        AbstractC3245w abstractC3245w = abstractC3245wH instanceof K ? (K) abstractC3245wH : null;
        if (abstractC3245w == null) {
            AbstractC3245w abstractC3245wH2 = getAdapter().H();
            abstractC3245w = abstractC3245wH2 instanceof com.apple.android.music.L ? (com.apple.android.music.L) abstractC3245wH2 : null;
        }
        return (abstractC3245w == null || getAdapter().f37487f.f37491a.b(abstractC3245w.f37592a) == null) ? false : true;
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

    @Override // Ha.a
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

    @Override // Ha.a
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
            this.playlistPageViewController.X(item);
        } else {
            postError();
        }
        putBackSwipedItem(position);
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        this.mVisibilityTracker.a(recyclerView);
        RecyclerView.n layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.f33095b0 = true;
        }
    }

    @Override // Ha.a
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
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            postError();
        } else if (item != null) {
            Playlist playlist = this.playlist;
            boolean z10 = false;
            if (playlist == null || !playlist.canRemoveItems() || i10 < 0) {
                Playlist playlist2 = this.playlist;
                if (playlist2 == null || !playlist2.isFavoritePlaylist()) {
                    p089e.i iVar = this.context;
                    if (!C3427s.g(iVar instanceof BaseActivity ? (BaseActivity) iVar : null, item, this.callbacks.j().getLaunchMode() == 1, true)) {
                        p297o7.E e10 = this.playlistPageViewController;
                        Playlist playlist3 = this.playlist;
                        e10.Y(item, playlist3 != null ? playlist3.getId() : null, false);
                    }
                } else {
                    p297o7.E e11 = this.playlistPageViewController;
                    Playlist playlist4 = this.playlist;
                    e11.Y(item, playlist4 != null ? playlist4.getId() : null, true);
                }
            } else {
                Playlist playlist5 = this.playlist;
                LibraryAttributes libraryAttributes = playlist5 != null ? playlist5.getLibraryAttributes() : null;
                kotlin.jvm.internal.l.e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                ((PlaylistLibraryAttributes) libraryAttributes).getCanRemoveItems();
                Playlist playlist6 = this.playlist;
                if (playlist6 == null || (persistentId = playlist6.getPersistentId()) == null) {
                    p297o7.E e12 = this.playlistPageViewController;
                    Playlist playlist7 = this.playlist;
                    e12.Y(item, playlist7 != null ? playlist7.getId() : null, false);
                } else {
                    long jLongValue = persistentId.longValue();
                    p297o7.E e13 = this.playlistPageViewController;
                    Playlist playlist8 = this.playlist;
                    String id2 = playlist8 != null ? playlist8.getId() : null;
                    kotlin.jvm.internal.l.d(id2);
                    e13.getClass();
                    if (item.getLibraryAttributes() != null && item.getLibraryAttributes().getIsDownloaded()) {
                        z10 = true;
                    }
                    if (e13.K() != null) {
                        if (z10 && MediaTransferService.f49220f == MediaTransferService.b.ONGOING) {
                            BaseActivity baseActivityK = e13.K();
                            C3368b.c cVar = new C3368b.c();
                            cVar.f40223a = e13.K().getResources().getString(R.string.move_offline_assets_while_removing_alert_title);
                            cVar.f40224b = MediaTransferService.f49219e == com.apple.android.music.download.g.SDCARD ? e13.K().getResources().getString(R.string.move_offline_assets_to_sdcard_while_removing_alert_message) : e13.K().getResources().getString(R.string.move_offline_assets_to_device_while_removing_alert_message);
                            baseActivityK.l0(cVar);
                        } else if (z10) {
                            BaseActivity baseActivityK2 = e13.K();
                            ArrayList<C3368b.d> arrayList = new ArrayList<>(2);
                            C3368b.e eVar = C3368b.e.VERTICAL;
                            String string = baseActivityK2.getString(R.string.delete_confirmation_dialog_message_downloaded_removed_from_playlist);
                            arrayList.add(new C3368b.d(baseActivityK2.getString(R.string.remove_from_this_playlist), new ViewOnClickListenerC3412d(id2, jLongValue, item, i10)));
                            C3368b.c cVarD = I6.P.d(arrayList, new C3368b.d(baseActivityK2.getString(R.string.cancel), null));
                            cVarD.f40224b = string;
                            cVarD.f40225c = arrayList;
                            cVarD.f40226d = true;
                            if (eVar != null) {
                                cVarD.f40228f = eVar;
                            }
                            baseActivityK2.l0(cVarD);
                        }
                    }
                }
            }
        }
        putBackSwipedItem(position);
    }

    @Override // com.airbnb.epoxy.r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        this.mVisibilityTracker.c(recyclerView);
    }

    @Override // Ha.a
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
        AbstractC3243u abstractC3243u;
        if (dy >= 0 || !this.isHeaderExpanded || getAdapter().l <= 0) {
            return;
        }
        AbstractC3245w abstractC3245wH = getAdapter().H();
        com.apple.android.music.L l10 = abstractC3245wH instanceof com.apple.android.music.L ? (com.apple.android.music.L) abstractC3245wH : null;
        if (l10 != null) {
            com.airbnb.epoxy.J jB = getAdapter().f37487f.f37491a.b(l10.f37592a);
            if (jB != null) {
                jB.s();
                abstractC3243u = jB.w;
            } else {
                abstractC3243u = null;
            }
            AbstractC3235l.a aVar = abstractC3243u instanceof AbstractC3235l.a ? (AbstractC3235l.a) abstractC3243u : null;
            ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
            final M3 m10 = viewDataBinding instanceof M3 ? (M3) viewDataBinding : null;
            if (m10 != null) {
                m10.f70491g0.post(new Runnable() { // from class: o7.O
                    @Override // java.lang.Runnable
                    public final void run() {
                        PlaylistPageController.onDragOverScroll$lambda$149$lambda$148$lambda$147(m10, dy);
                    }
                });
            }
        }
    }

    public final void onDragOverScrollEnded() {
        AbstractC3243u abstractC3243u;
        int iIntValue;
        int i10;
        long jC;
        if (getAdapter().l > 0) {
            AbstractC3245w abstractC3245wH = getAdapter().H();
            com.apple.android.music.L l10 = abstractC3245wH instanceof com.apple.android.music.L ? (com.apple.android.music.L) abstractC3245wH : null;
            if (l10 != null) {
                com.airbnb.epoxy.J jB = getAdapter().f37487f.f37491a.b(l10.f37592a);
                if (jB != null) {
                    jB.s();
                    abstractC3243u = jB.w;
                } else {
                    abstractC3243u = null;
                }
                AbstractC3235l.a aVar = abstractC3243u instanceof AbstractC3235l.a ? (AbstractC3235l.a) abstractC3243u : null;
                ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
                M3 m10 = viewDataBinding instanceof M3 ? (M3) viewDataBinding : null;
                if (m10 != null) {
                    ConstraintLayout constraintLayout = m10.f70491g0;
                    Object tag = constraintLayout.getTag(R.id.original_height);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    if (num == null || constraintLayout.getHeight() <= (iIntValue = num.intValue())) {
                        return;
                    }
                    ArrayList arrayListV = p042bi.o.v(ObjectAnimator.ofInt(constraintLayout, HEIGHT_PROPERTY, constraintLayout.getHeight(), iIntValue));
                    View[] viewArr = {m10.f70490f0, m10.f70486b0, m10.f70484Z, m10.f70498n0.f30564d, m10.f70488d0, m10.f70499o0.f30564d};
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < 6) {
                        View view = viewArr[i11];
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
                        kotlin.jvm.internal.l.d(view);
                        if (view.getVisibility() == 0) {
                            i10 = i12 + 1;
                            jC = p347qi.a.c((1 - (i12 / 10.0f)) * STAGGERED_OVERSCROLL_END_ANIM_START_DELAY * i12);
                        } else {
                            i10 = i12;
                            jC = 0;
                        }
                        objectAnimatorOfFloat.setStartDelay(jC);
                        arrayListV.add(objectAnimatorOfFloat);
                        i11++;
                        i12 = i10;
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(arrayListV);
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
            String id2 = (relationships == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null || (mediaEntity = (MediaEntity) p042bi.n.S(entities)) == null) ? null : mediaEntity.getId();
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
            com.apple.android.music.metrics.b.v(this.context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.ACTION_SHEET, playlistCollection.getId(), null);
            this.playlistPageViewController.q(playlistCollection, new View(this.context), 0, bundle2);
        }
    }

    @Override // Ha.a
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
            this.playlistPageViewController.e0(item, playlist);
        }
        putBackSwipedItem(position);
    }

    public final void pauseMotion() {
        this.mMotionMgrRegistry.c();
    }

    public final void restartMotion() {
        this.mVisibilityTracker.b();
        this.mVisibilityTracker.d(true);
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
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(item, "item");
        kotlin.jvm.internal.l.g(shareTitle, "shareTitle");
        com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
        HashMap map = new HashMap();
        map.put("kind", com.apple.android.music.metrics.b.q(item));
        com.apple.android.music.metrics.b.t(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SHARE, item.getId(), null, null, map);
        this.playlistPageViewController.j0(context, item, shareTitle, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaylistPageController(p089e.i context, p297o7.A callbacks, InterfaceC3259b addMusicCallback, b playlistPresenter, FloatingElementsViewModel floatingElementsViewModel, Bundle bundle) {
        super(null, null, PAGE_LIST_PLAYLIST_ITEM_DIFF_CALLBACK, 3, null);
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(callbacks, "callbacks");
        kotlin.jvm.internal.l.g(addMusicCallback, "addMusicCallback");
        kotlin.jvm.internal.l.g(playlistPresenter, "playlistPresenter");
        kotlin.jvm.internal.l.g(floatingElementsViewModel, "floatingElementsViewModel");
        this.context = context;
        this.callbacks = callbacks;
        this.addMusicCallback = addMusicCallback;
        this.playlistPresenter = playlistPresenter;
        this.floatingElementsViewModel = floatingElementsViewModel;
        this.arguments = bundle;
        this.STANDARD_SWOOSH_ITEMS_COLUMN_COUNT = context.getResources().getInteger(R.integer.grid_b_column_count);
        this.PROFILE_SWOOSH_ITEMS_COLUMN_COUNT = context.getResources().getInteger(R.integer.grid_c_column_count);
        this.contributors = "contributors";
        this.playlistPageViewController = new p297o7.E(context);
        this.isHeaderExpanded = true;
        this.isHeaderExpandRequested = true;
        this.headerLiveImageUrls = new MutableLiveData<>();
        this.mVisibilityTracker = new M();
        this.mMotionMgrRegistry = new Y7.b();
        this.endSpacing = context.getResources().getDimensionPixelSize(R.dimen.endMargin);
        this.itemSpacing = context.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_item_spacing_gutter);
        this.peek = context.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_peek);
        setDebugLoggingEnabled(true);
        callbacks.getViewLifecycleOwner().getLifecycle().a(new C3258a());
    }

    @Override // com.airbnb.epoxy.paging.PagedListEpoxyController
    public AbstractC3245w<?> buildItemModel(int currentPosition, MediaEntity item) {
        if (item == null || kotlin.jvm.internal.l.c(item.getId(), MEDIA_ENTITY_EMPTY_ID)) {
            p337q7.i iVar = new p337q7.i();
            iVar.r(Integer.valueOf(currentPosition));
            return iVar;
        }
        if (item.getAttributes() != null) {
            return addTrackModel(item, currentPosition);
        }
        item.getId();
        p337q7.i iVar2 = new p337q7.i();
        iVar2.r(Integer.valueOf(currentPosition));
        return iVar2;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f38536b;

        public q(boolean z10) {
            this.f38536b = z10;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            boolean z10 = this.f38536b;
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class t implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J3 f38545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ObjectAnimator f38546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ValueAnimator f38547c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ObjectAnimator f38548d;

        public t(J3 j10, ObjectAnimator objectAnimator, ValueAnimator valueAnimator, ObjectAnimator objectAnimator2) {
            this.f38545a = j10;
            this.f38546b = objectAnimator;
            this.f38547c = valueAnimator;
            this.f38548d = objectAnimator2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            J3 j10 = this.f38545a;
            j10.f70232i0.post(new s(j10, this.f38546b, this.f38547c, this.f38548d));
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class x implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ M3 f38560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ObjectAnimator f38561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ObjectAnimator f38562c;

        public x(M3 m10, ObjectAnimator objectAnimator, ObjectAnimator objectAnimator2) {
            this.f38560a = m10;
            this.f38561b = objectAnimator;
            this.f38562c = objectAnimator2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            M3 m10 = this.f38560a;
            m10.f70491g0.post(new w(m10, this.f38561b, this.f38562c));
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
