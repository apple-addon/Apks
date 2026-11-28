package com.apple.android.music.listennow;

import C3.RunnableC0986d;
import C3.RunnableC0987e;
import F7.C1130i;
import Gj.C1149a;
import I.I0;
import I.J0;
import I6.C1323t;
import J4.RunnableC1473v;
import J4.RunnableC1478w;
import J4.T0;
import K.C0;
import K.C1523a0;
import Nj.C1699g;
import O4.C1813x;
import X8.ViewOnClickListenerC2725i;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Property;
import android.util.TypedValue;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.OvershootInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.C3238o;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.q0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.B1;
import com.apple.android.music.C3610j0;
import com.apple.android.music.C4193x0;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.G0;
import com.apple.android.music.K1;
import com.apple.android.music.M0;
import com.apple.android.music.N0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.D0;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.S0;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import com.apple.android.music.common.recyclerview.Typed6EpoxyController;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.ComponentRenderEvent;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.Link;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.AirTime;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Description;
import com.apple.android.music.mediaapi.models.internals.Display;
import com.apple.android.music.mediaapi.models.internals.EditorialCard;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.Gradient;
import com.apple.android.music.mediaapi.models.internals.InflectionPoints;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.f1;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.player2.A0;
import com.apple.android.music.r1;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.C4175t0;
import com.apple.android.music.utils.V0;
import com.apple.android.music.utils.X0;
import com.apple.android.music.v1;
import com.apple.android.music.w1;
import com.apple.android.music.y1;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.gms.internal.measurement.C4609h0;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import p033b9.C3090d;
import p202ja.C5107c;
import p202ja.C5138s;
import p202ja.C5140t;
import p338q8.AbstractC5801a2;
import p338q8.AbstractC5814af;
import p338q8.AbstractC5908g7;
import p338q8.AbstractC6100re;
import p338q8.AbstractC6233zb;
import p338q8.Bb;
import p338q8.D3;
import p338q8.Me;
import p338q8.Oe;
import p338q8.S8;
import p338q8.Se;
import p338q8.Tf;
import p338q8.W2;
import p468x2.ViewTreeObserverOnPreDrawListenerC6775t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008a\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0002ó\u0001\b\u0007\u0018\u0000 \u0082\u00022d\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012&\u0012$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001:\u0006\u0083\u0002\u0084\u0002\u0085\u0002B5\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u0019J\u001b\u0010\u001e\u001a\u00020\u00102\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b$\u0010#J}\u0010+\u001a\u00020\u00102\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010&\u001a\u0004\u0018\u00010\u00042(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u00052\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\b\u0010)\u001a\u0004\u0018\u00010\t2\b\u0010*\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0010¢\u0006\u0004\b-\u0010\u0019J7\u00105\u001a\u0004\u0018\u0001042\u0006\u0010.\u001a\u00020\u00032\u0006\u00100\u001a\u00020/2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u00103\u001a\u000202H\u0002¢\u0006\u0004\b5\u00106Jw\u0010;\u001a\u0002022\u0006\u0010.\u001a\u00020\u00032(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u00052\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0006\u00109\u001a\u0002022\u0006\u0010:\u001a\u000202H\u0002¢\u0006\u0004\b;\u0010<Jc\u0010?\u001a\u0002022\u0006\u0010.\u001a\u00020\u00032(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u00052\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0006\u00109\u001a\u0002022\b\u0010>\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\b?\u0010@J\u0093\u0001\u0010?\u001a\u0002022\u0006\u0010.\u001a\u00020\u00032(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u00052\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0006\u00109\u001a\u00020228\u0010E\u001a4\u0012\u0004\u0012\u00020B\u0012$\u0012\"\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060C\u0018\u00010\u0002\u0012\u0004\u0012\u00020D0AH\u0002¢\u0006\u0004\b?\u0010FJ'\u0010J\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010I\u0018\u00010H2\u0006\u0010G\u001a\u00020BH\u0002¢\u0006\u0004\bJ\u0010KJ\u001f\u0010M\u001a\u0002072\u0006\u0010L\u001a\u00020B2\u0006\u0010G\u001a\u00020BH\u0002¢\u0006\u0004\bM\u0010NJo\u0010O\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u00052\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0006\u0010:\u001a\u000202H\u0002¢\u0006\u0004\bO\u0010PJ'\u0010Q\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\bQ\u0010RJ'\u0010S\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\bS\u0010RJ'\u0010T\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\bT\u0010RJ1\u0010U\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/2\b\u0010>\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\bU\u0010VJ\u0019\u0010X\u001a\u0004\u0018\u00010W2\u0006\u0010L\u001a\u00020\u0003H\u0002¢\u0006\u0004\bX\u0010YJ1\u0010\\\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u0010Z\u001a\u0002022\u0006\u00108\u001a\u0002072\b\u0010[\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u0010H\u0002¢\u0006\u0004\b^\u0010\u0019J!\u0010a\u001a\u00020/2\u0006\u0010_\u001a\u00020\u000b2\b\u0010`\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020\u0010H\u0002¢\u0006\u0004\bc\u0010\u0019J;\u0010e\u001a\u0010\u0012\u0004\u0012\u000202\u0012\u0006\u0012\u0004\u0018\u00010\u00060d2\u0006\u0010G\u001a\u00020B2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005H\u0002¢\u0006\u0004\be\u0010fJ\u001d\u0010i\u001a\u00020\u00102\f\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00060gH\u0002¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020\u0010H\u0002¢\u0006\u0004\bk\u0010\u0019JB\u0010s\u001a\u00020\u0010\"\u000e\b\u0000\u0010m\u0018\u0001*\u0006\u0012\u0002\b\u00030l\"\b\b\u0001\u0010o*\u00020n2\u0006\u0010p\u001a\u00028\u00002\u0006\u0010q\u001a\u00028\u00002\u0006\u0010r\u001a\u00028\u0001H\u0082\b¢\u0006\u0004\bs\u0010tJ\u001f\u0010x\u001a\u00020\u00102\u0006\u0010v\u001a\u00020u2\u0006\u0010w\u001a\u00020uH\u0002¢\u0006\u0004\bx\u0010yJ'\u0010~\u001a\u00020\u00102\u0006\u0010{\u001a\u00020z2\u0006\u0010|\u001a\u00020\u00062\u0006\u0010}\u001a\u00020\u0006H\u0002¢\u0006\u0004\b~\u0010\u007fJ\u001b\u0010\u0081\u0001\u001a\u00020\u00102\u0007\u0010\u0080\u0001\u001a\u00020uH\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001JI\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00012\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00062\b\u0010\u0085\u0001\u001a\u00030\u0084\u00012\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010\u0088\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J(\u0010\u008d\u0001\u001a\u00020\u00102\b\u0010\u0085\u0001\u001a\u00030\u0084\u00012\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J=\u0010\u0091\u0001\u001a\u0002022\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00062\b\u0010\u0085\u0001\u001a\u00030\u0084\u00012\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J,\u0010\u0093\u0001\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u00108\u001a\u0002072\b\u0010[\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u0016\u0010\u0095\u0001\u001a\u000202*\u00020\u0003H\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0019\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0006*\u00030\u0097\u0001H\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0019\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0006*\u00030\u0097\u0001H\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u0099\u0001J\u0019\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0006*\u00030\u0097\u0001H\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u0099\u0001J\u0018\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u0006*\u00020BH\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0019\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0006*\u00030\u0097\u0001H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u0099\u0001J\u0018\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0006*\u00020BH\u0002¢\u0006\u0006\b\u009f\u0001\u0010\u009d\u0001J\u008e\u0001\u0010©\u0001\u001a\u00020\u0010*\u00030 \u00012\u0015\u0010£\u0001\u001a\u0010\u0012\u0005\u0012\u00030¢\u0001\u0012\u0004\u0012\u00020\u00100¡\u00012\u0017\b\u0004\u0010¥\u0001\u001a\u0010\u0012\u0005\u0012\u00030¤\u0001\u0012\u0004\u0012\u00020\u00100¡\u00012\u0017\b\u0004\u0010¦\u0001\u001a\u0010\u0012\u0005\u0012\u00030¤\u0001\u0012\u0004\u0012\u00020\u00100¡\u00012+\b\u0004\u0010¨\u0001\u001a$\u0012\b\u0012\u0006\u0012\u0002\b\u00030l\u0012\u0005\u0012\u00030¤\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030l\u0012\u0004\u0012\u00020\u00100§\u0001H\u0082\b¢\u0006\u0006\b©\u0001\u0010ª\u0001R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010«\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010¬\u0001R\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010\u00ad\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010®\u0001R\u0017\u0010¯\u0001\u001a\u0002078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0017\u0010±\u0001\u001a\u0002078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010°\u0001R\u0017\u0010²\u0001\u001a\u0002078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010°\u0001R\u0017\u0010³\u0001\u001a\u0002078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010°\u0001R\u0017\u0010´\u0001\u001a\u0002078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0001\u0010°\u0001R8\u0010·\u0001\u001a\u0005\u0018\u00010µ\u00012\n\u0010¶\u0001\u001a\u0005\u0018\u00010µ\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R\u001b\u0010½\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\u0018\u0010À\u0001\u001a\u00030¿\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R&\u0010Ã\u0001\u001a\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u0002070Â\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u001d\u0010Å\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060g8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u0019\u0010Ç\u0001\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R3\u0010Í\u0001\u001a\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060g\u0012\u0004\u0012\u00020\u00100¡\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001RG\u0010Ô\u0001\u001a)\u0012\u0005\u0012\u00030Î\u0001\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030Ï\u0001\u0012\u0005\u0012\u00030Ð\u00010C\u0012\u0004\u0012\u00020\u00100A8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÑ\u0001\u0010Ê\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001RO\u0010×\u0001\u001a:\u00125\u00123\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030Ï\u0001\u0012\u0005\u0012\u00030Ð\u0001 Ö\u0001*\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030Ï\u0001\u0012\u0005\u0012\u00030Ð\u0001\u0018\u00010C0C0Õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001RB\u0010Þ\u0001\u001a$\u0012\u001f\u0012\u001d\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030Ï\u0001\u0012\u0005\u0012\u00030Ð\u00010C0Ú\u00010Ù\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÛ\u0001\u0010Ê\u0001\u001a\u0006\bÜ\u0001\u0010Ý\u0001R&\u0010â\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060g8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bß\u0001\u0010Ê\u0001\u001a\u0006\bà\u0001\u0010á\u0001R!\u0010ç\u0001\u001a\u00030ã\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bä\u0001\u0010Ê\u0001\u001a\u0006\bå\u0001\u0010æ\u0001R&\u0010ê\u0001\u001a\b\u0012\u0004\u0012\u00020 0g8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bè\u0001\u0010Ê\u0001\u001a\u0006\bé\u0001\u0010á\u0001R!\u0010ï\u0001\u001a\u00030ë\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bì\u0001\u0010Ê\u0001\u001a\u0006\bí\u0001\u0010î\u0001R&\u0010ò\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060g8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bð\u0001\u0010Ê\u0001\u001a\u0006\bñ\u0001\u0010á\u0001R\u0018\u0010ô\u0001\u001a\u00030ó\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R\u001c\u0010÷\u0001\u001a\u0005\u0018\u00010ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R\u0018\u0010ú\u0001\u001a\u00030ù\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u0018\u0010ý\u0001\u001a\u00030ü\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001R\u0018\u0010\u0080\u0002\u001a\u00030ÿ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0081\u0002¨\u0006\u0086\u0002"}, d2 = {"Lcom/apple/android/music/listennow/ListenNowEpoxyController;", "Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;", "", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;", "Lcom/apple/android/music/model/BaseCollectionItemView;", "Lcom/apple/android/music/listennow/b;", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/listennow/ListenNowViewModel;", "mViewModel", "Lkotlin/Function0;", "", "onShowLocationPicker", "LXa/b;", "mSocialBadging", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowViewModel;Loi/a;LXa/b;Landroidx/lifecycle/C;)V", "pauseMotion", "()V", "restartMotion", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "exception", "onExceptionSwallowed", "(Ljava/lang/RuntimeException;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "recommendations", "userProfile", "badgingMap", "idToInflectionPtsMap", "upsellBanner", "config", "buildModels", "(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/SocialProfile;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/model/BaseCollectionItemView;Lcom/apple/android/music/listennow/b;)V", "onListenNowTabShown", "reco", "Lcom/apple/android/music/common/S0;", "viewCtrl", "headerTitle", "", "includeBottomMargin", "LN8/c$b;", "addSectionHeader", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/S0;Ljava/lang/String;Z)LN8/c$b;", "", "index", "isMediaLibReady", "isMotionEnabled", "buildPowerSwoosh", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZZ)Z", "Lj8/B;", "concertLocationSnapshot", "buildStandardSwoosh", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZLj8/B;)Z", "Lkotlin/Function2;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lai/u;", "Lcom/airbnb/epoxy/l;", "modelCollector", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZLoi/p;)Z", "entity", "Landroidx/lifecycle/K;", "", "createMLArtworkObserver", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Landroidx/lifecycle/K;", "recommendation", "getInstanceCount", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "buildSuperHero", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Ljava/util/Map;ILcom/apple/android/music/common/S0;Z)V", "buildRecommendedFriendsSwoosh", "(Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/common/S0;)V", "buildFriendsUpsell", "buildCircleCoverShelf", "buildInContentConcertTooltip", "(Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/common/S0;Lj8/B;)V", "Lcom/apple/android/music/listennow/ListenNowEpoxyController$c;", "getConcertTooltipConfig", "(Lcom/apple/android/music/mediaapi/models/Recommendation;)Lcom/apple/android/music/listennow/ListenNowEpoxyController$c;", "hasLocationSet", "seeAllImpression", "buildConcertTooltip", "(Lcom/apple/android/music/mediaapi/models/Recommendation;ZILN8/c$b;)V", "handleTooltipDismiss", "ctx", "parent", "getViewController", "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;", "listenToMediaLibraryState", "Lkotlin/Pair;", "checkForLiveEvent", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)Lkotlin/Pair;", "", "ids", "lookupInflectionPoints", "(Ljava/util/Set;)V", "refreshInflectionPoints", "Lcom/airbnb/epoxy/w;", "T", "Landroidx/databinding/ViewDataBinding;", "S", "currentModel", "previouslyBoundModel", "binding", "checkToAnimateLiveBadging", "(Lcom/airbnb/epoxy/w;Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V", "Landroid/view/View;", "appearingView", "hiddenView", "animateLiveBadgingTransition", "(Landroid/view/View;Landroid/view/View;)V", "Landroid/widget/TextView;", "updateView", "previousValue", "currentValue", "animateLiveBadgingUpdate", "(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V", "expiredView", "animateLiveBadgingExpiration", "(Landroid/view/View;)V", "videoAssetUrl", "Landroid/view/TextureView;", "videoTexture", "cardTitle", "entityId", "eventLocationType", "Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;", "prepareVideoForCard", "(Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;", "compEvent", "cleanupVideoForCard", "(Landroid/view/TextureView;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;)V", "currentVideoAssetUrl", "previousVideoAssetUrl", "cardNeedsVideoPreparation", "(Ljava/lang/String;Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;)Z", "logRecommendationImpression", "(Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;)V", "hasExplanations", "(Lcom/apple/android/music/mediaapi/models/Recommendation;)Z", "Lcom/apple/android/music/mediaapi/models/Playlist;", "getChinTitle", "(Lcom/apple/android/music/mediaapi/models/Playlist;)Ljava/lang/String;", "getChinSubtitle", "getChinDescription", "getPowerSwooshSubtitle", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "getChinAccessibilitySubtitle", "getMetricsKind", "Lcom/airbnb/epoxy/X;", "Lkotlin/Function1;", "", "modelInitializer", "Lcom/airbnb/epoxy/l$a;", "handleViewAttached", "handleViewDetached", "Lkotlin/Function3;", "handleBind", "superHeroContainerA", "(Lcom/airbnb/epoxy/X;Loi/l;Loi/l;Loi/l;Loi/q;)V", "Landroid/content/Context;", "Lcom/apple/android/music/listennow/ListenNowViewModel;", "Loi/a;", "LXa/b;", "POWER_SWOOSH_ITEMS_ON_SCREEN", "I", "STANDARD_SWOOSH_ITEMS_ON_SCREEN", "endSpacing", "itemSpacing", "peek", "LN8/d;", "logger", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "mViewLifecycleOwner", "Landroidx/lifecycle/C;", "Lq8/W2;", "mBindingComp", "Lq8/W2;", "", "duplicateIds", "Ljava/util/Map;", "mInflectionPtsLookupIds", "Ljava/util/Set;", "mInflectionPtRefreshRequested", "Z", "debouncedLookupInflectionPoints$delegate", "Lai/k;", "getDebouncedLookupInflectionPoints", "()Loi/l;", "debouncedLookupInflectionPoints", "", "Lcom/apple/android/music/listennow/ListenNowEpoxyController$d;", "Ljava/util/Date;", "countDownToLiveEvent$delegate", "getCountDownToLiveEvent", "()Loi/p;", "countDownToLiveEvent", "Ljava/util/TreeSet;", "kotlin.jvm.PlatformType", "mUpcomingLiveEvents", "Ljava/util/TreeSet;", "Landroidx/lifecycle/MutableLiveData;", "Ljava/util/NavigableSet;", "mUpcomingEventsLiveData$delegate", "getMUpcomingEventsLiveData", "()Landroidx/lifecycle/MutableLiveData;", "mUpcomingEventsLiveData", "mRecommendationsToRefresh$delegate", "getMRecommendationsToRefresh", "()Ljava/util/Set;", "mRecommendationsToRefresh", "LAh/a;", "mCompDisposable$delegate", "getMCompDisposable", "()LAh/a;", "mCompDisposable", "mImpressionRecyclerViews$delegate", "getMImpressionRecyclerViews", "mImpressionRecyclerViews", "LXa/c;", "mSocialHelper$delegate", "getMSocialHelper", "()LXa/c;", "mSocialHelper", "mRemovedRecommendedFriendIds$delegate", "getMRemovedRecommendedFriendIds", "mRemovedRecommendedFriendIds", "com/apple/android/music/listennow/ListenNowEpoxyController$f0", "mRecyclerViewAttachStateChangeListener", "Lcom/apple/android/music/listennow/ListenNowEpoxyController$f0;", "Lcom/airbnb/epoxy/c0;", "mModelBuildLstnr", "Lcom/airbnb/epoxy/c0;", "LY7/b;", "mMotionMgrRegistry", "LY7/b;", "Lc8/c;", "mEpoxyVisRegistry", "Lc8/c;", "Lcom/airbnb/epoxy/M;", "mParentVisibilityTracker", "Lcom/airbnb/epoxy/M;", "Companion", "b", "c", "d", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListenNowEpoxyController extends Typed6EpoxyController<List<? extends Recommendation>, SocialProfile, Map<String, ? extends List<? extends C4175t0<? extends String, SocialProfile>>>, Map<String, ? extends InflectionPoints>, BaseCollectionItemView, C3752b> {
    public static final int $stable = 8;
    public static final int MAX_TEXT_DISPLAY_LENGTH = 200;
    public static final float MOTION_START_HEIGHT_PERCENT = 99.0f;
    public static final float MOTION_START_WIDTH_PERCENT = 60.0f;
    private static final int PARTIAL_IMPRESSION_THRESHOLD = 20;
    private static final String TAG = "ListenNowEpoxyController";
    public static final float TOP_PICKS_EXPLICIT_BADGE_ALPHA = 0.5f;
    private final int POWER_SWOOSH_ITEMS_ON_SCREEN;
    private final int STANDARD_SWOOSH_ITEMS_ON_SCREEN;

    /* JADX INFO: renamed from: countDownToLiveEvent$delegate, reason: from kotlin metadata */
    private final p020ai.k countDownToLiveEvent;

    /* JADX INFO: renamed from: debouncedLookupInflectionPoints$delegate, reason: from kotlin metadata */
    private final p020ai.k debouncedLookupInflectionPoints;
    private final Map<String, Integer> duplicateIds;
    private final int endSpacing;
    private N8.d impressionLogger;
    private final int itemSpacing;
    private final W2 mBindingComp;

    /* JADX INFO: renamed from: mCompDisposable$delegate, reason: from kotlin metadata */
    private final p020ai.k mCompDisposable;
    private final Context mCtx;
    private final p054c8.c mEpoxyVisRegistry;

    /* JADX INFO: renamed from: mImpressionRecyclerViews$delegate, reason: from kotlin metadata */
    private final p020ai.k mImpressionRecyclerViews;
    private boolean mInflectionPtRefreshRequested;
    private final Set<String> mInflectionPtsLookupIds;
    private com.airbnb.epoxy.c0 mModelBuildLstnr;
    private final Y7.b mMotionMgrRegistry;
    private final com.airbnb.epoxy.M mParentVisibilityTracker;

    /* JADX INFO: renamed from: mRecommendationsToRefresh$delegate, reason: from kotlin metadata */
    private final p020ai.k mRecommendationsToRefresh;
    private final f0 mRecyclerViewAttachStateChangeListener;

    /* JADX INFO: renamed from: mRemovedRecommendedFriendIds$delegate, reason: from kotlin metadata */
    private final p020ai.k mRemovedRecommendedFriendIds;
    private final Xa.b mSocialBadging;

    /* JADX INFO: renamed from: mSocialHelper$delegate, reason: from kotlin metadata */
    private final p020ai.k mSocialHelper;

    /* JADX INFO: renamed from: mUpcomingEventsLiveData$delegate, reason: from kotlin metadata */
    private final p020ai.k mUpcomingEventsLiveData;
    private final TreeSet<p020ai.u<String, EnumC3728d, Date>> mUpcomingLiveEvents;
    private androidx.lifecycle.C mViewLifecycleOwner;
    private final ListenNowViewModel mViewModel;
    private final p308oi.a<Unit> onShowLocationPicker;
    private final int peek;

    /* JADX INFO: compiled from: MusicApp */
    public static final class A implements com.airbnb.epoxy.i0<M0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f44867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Recommendation f44868c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f44869d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ EditorialVideo f44870e;

        public A(MediaEntity mediaEntity, Recommendation recommendation, String str, EditorialVideo editorialVideo) {
            this.f44867b = mediaEntity;
            this.f44868c = recommendation;
            this.f44869d = str;
            this.f44870e = editorialVideo;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            N8.d impressionLogger;
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            AbstractC6233zb abstractC6233zb = viewDataBinding instanceof AbstractC6233zb ? (AbstractC6233zb) viewDataBinding : null;
            if (abstractC6233zb != null) {
                CustomTextView explanation = abstractC6233zb.f74059a0;
                if (i10 == 0) {
                    kotlin.jvm.internal.l.f(explanation, "explanation");
                    if (explanation.getVisibility() == 0) {
                        PorterDuff.Mode mode = PorterDuff.Mode.ADD;
                        f1.k(explanation);
                        return;
                    }
                    return;
                }
                if (i10 == 1) {
                    kotlin.jvm.internal.l.f(explanation, "explanation");
                    if (explanation.getVisibility() == 0) {
                        f1.e(explanation);
                        return;
                    }
                    return;
                }
                ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
                MediaEntity mediaEntity = this.f44867b;
                Recommendation recommendation = this.f44868c;
                if (i10 != 5) {
                    if (i10 == 6 && (impressionLogger = listenNowEpoxyController.getImpressionLogger()) != null) {
                        impressionLogger.i(mediaEntity, recommendation.getId());
                        return;
                    }
                    return;
                }
                listenNowEpoxyController.mSocialBadging.a(mediaEntity);
                N8.d impressionLogger2 = listenNowEpoxyController.getImpressionLogger();
                N8.c cVarD = impressionLogger2 != null ? impressionLogger2.d(mediaEntity, recommendation.getId()) : null;
                if (cVarD != null) {
                    cVarD.a();
                    return;
                }
                Object tag = abstractC6233zb.f30564d.getTag(com.apple.android.music.R.id.metrics_position_index);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, abstractC6233zb.f30564d, num != null ? num.intValue() : -1, "PosterItem", recommendation.getId(), null, 96);
                bVarC.f13242j = mediaEntity.getExplanation();
                bVarC.f13243k = this.f44869d;
                EditorialVideo editorialVideo = this.f44870e;
                bVarC.l = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                N8.d impressionLogger3 = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger3 != null) {
                    impressionLogger3.k(bVarC.a(), recommendation.getId());
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class B extends N0 {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<ComponentRenderEvent> f44871f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f44872g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public final /* synthetic */ String f44873h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public final /* synthetic */ String f44874i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f44875j0;

        public B(kotlin.jvm.internal.F<ComponentRenderEvent> f10, ListenNowEpoxyController listenNowEpoxyController, String str, String str2, MediaEntity mediaEntity) {
            this.f44871f0 = f10;
            this.f44872g0 = listenNowEpoxyController;
            this.f44873h0 = str;
            this.f44874i0 = str2;
            this.f44875j0 = mediaEntity;
        }

        /* JADX WARN: Type inference failed for: r8v4, types: [T, com.apple.android.music.figarometrics.events.ComponentRenderEvent] */
        @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final void h(AbstractC3235l.a holder, AbstractC3245w<?> abstractC3245w) {
            String str;
            String str2;
            String str3;
            kotlin.jvm.internal.l.g(holder, "holder");
            super.h(holder, abstractC3245w);
            ViewDataBinding viewDataBinding = holder.f37500a;
            kotlin.jvm.internal.l.d(viewDataBinding);
            ListenNowEpoxyController listenNowEpoxyController = this.f44872g0;
            if ((abstractC3245w instanceof N0) && (viewDataBinding instanceof Bb)) {
                N0 n10 = (N0) abstractC3245w;
                String str4 = n10.f38122d0;
                if (str4 != null && str4.length() > 0 && this.f38120b0.booleanValue()) {
                    Bb bb2 = (Bb) viewDataBinding;
                    D3 d10 = bb2.f69642k0;
                    d10.f69756X.setText(n10.f38122d0);
                    View liveBadge = bb2.f69638g0;
                    kotlin.jvm.internal.l.f(liveBadge, "liveBadge");
                    CustomTextView upcomingText = d10.f69756X;
                    kotlin.jvm.internal.l.f(upcomingText, "upcomingText");
                    listenNowEpoxyController.animateLiveBadgingTransition(liveBadge, upcomingText);
                } else if (n10.f38120b0.booleanValue() && (str3 = this.f38122d0) != null && str3.length() > 0) {
                    Bb bb3 = (Bb) viewDataBinding;
                    CustomTextView upcomingText2 = bb3.f69642k0.f69756X;
                    kotlin.jvm.internal.l.f(upcomingText2, "upcomingText");
                    View liveBadge2 = bb3.f69638g0;
                    kotlin.jvm.internal.l.f(liveBadge2, "liveBadge");
                    listenNowEpoxyController.animateLiveBadgingTransition(upcomingText2, liveBadge2);
                } else if (!n10.f38120b0.booleanValue() || this.f38120b0.booleanValue()) {
                    String str5 = n10.f38122d0;
                    if (str5 == null || str5.length() <= 0 || !((str2 = this.f38122d0) == null || str2.length() == 0)) {
                        String str6 = n10.f38122d0;
                        if (str6 != null && (str = this.f38122d0) != null && !str6.equals(str)) {
                            CustomTextView upcomingText3 = ((Bb) viewDataBinding).f69642k0.f69756X;
                            kotlin.jvm.internal.l.f(upcomingText3, "upcomingText");
                            String str7 = n10.f38122d0;
                            kotlin.jvm.internal.l.f(str7, "upcomingTime(...)");
                            String str8 = this.f38122d0;
                            kotlin.jvm.internal.l.f(str8, "upcomingTime(...)");
                            listenNowEpoxyController.animateLiveBadgingUpdate(upcomingText3, str7, str8);
                        }
                    } else {
                        D3 d11 = ((Bb) viewDataBinding).f69642k0;
                        d11.f69756X.setText(n10.f38122d0);
                        CustomTextView upcomingText4 = d11.f69756X;
                        kotlin.jvm.internal.l.f(upcomingText4, "upcomingText");
                        listenNowEpoxyController.animateLiveBadgingExpiration(upcomingText4);
                    }
                } else {
                    View liveBadge3 = ((Bb) viewDataBinding).f69638g0;
                    kotlin.jvm.internal.l.f(liveBadge3, "liveBadge");
                    listenNowEpoxyController.animateLiveBadgingExpiration(liveBadge3);
                }
            } else {
                String unused = ListenNowEpoxyController.TAG;
                kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
                h3.b(B.class).i();
                h3.b(abstractC3245w.getClass()).i();
                h3.b(viewDataBinding.getClass()).i();
                new Throwable().fillInStackTrace();
            }
            if ((abstractC3245w instanceof N0) && (viewDataBinding instanceof Bb)) {
                String str9 = this.f38110M;
                String str10 = ((N0) abstractC3245w).f38110M;
                TextureView videoTexture = ((Bb) viewDataBinding).f69643l0;
                kotlin.jvm.internal.l.f(videoTexture, "videoTexture");
                String str11 = this.f44874i0;
                String str12 = this.f44873h0;
                if (listenNowEpoxyController.cardNeedsVideoPreparation(str9, str10, videoTexture, str12 == null ? str11 : str12)) {
                    String unused2 = ListenNowEpoxyController.TAG;
                    String str13 = this.f38110M;
                    if (str12 == null) {
                        str12 = str11;
                    }
                    this.f44871f0.f62969a = listenNowEpoxyController.prepareVideoForCard(str13, videoTexture, str12, this.f44875j0.getId(), "PosterItem");
                }
            }
        }

        /* JADX WARN: Type inference failed for: r7v7, types: [T, com.apple.android.music.figarometrics.events.ComponentRenderEvent] */
        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public final void u(AbstractC3235l.a vh2) {
            kotlin.jvm.internal.l.g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f37500a;
            Bb bb2 = viewDataBinding instanceof Bb ? (Bb) viewDataBinding : null;
            if (bb2 != null) {
                String str = bb2.f69647p0;
                TextureView videoTexture = bb2.f69643l0;
                kotlin.jvm.internal.l.f(videoTexture, "videoTexture");
                String str2 = this.f44873h0;
                if (str2 == null) {
                    str2 = this.f44874i0;
                }
                this.f44871f0.f62969a = this.f44872g0.prepareVideoForCard(str, videoTexture, str2, this.f44875j0.getId(), "PosterItem");
            }
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public final void v(AbstractC3235l.a vh2) {
            kotlin.jvm.internal.l.g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f37500a;
            Bb bb2 = viewDataBinding instanceof Bb ? (Bb) viewDataBinding : null;
            if (bb2 != null) {
                TextureView videoTexture = bb2.f69643l0;
                kotlin.jvm.internal.l.f(videoTexture, "videoTexture");
                this.f44872g0.cleanupVideoForCard(videoTexture, this.f44871f0.f62969a);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class C implements com.airbnb.epoxy.b0<N0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f44876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f44877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f44878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f44879d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Recommendation f44880e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ EditorialCard f44881f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ String f44882g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f44883h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ EditorialVideo f44884j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ boolean f44885k;
        public final /* synthetic */ S0 l;

        public C(MediaEntity mediaEntity, ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation, EditorialCard editorialCard, String str, String str2, EditorialVideo editorialVideo, boolean z10, S0 s10) {
            this.f44878c = mediaEntity;
            this.f44879d = listenNowEpoxyController;
            this.f44880e = recommendation;
            this.f44881f = editorialCard;
            this.f44882g = str;
            this.f44883h = str2;
            this.f44884j = editorialVideo;
            this.f44885k = z10;
            this.l = s10;
        }

        public final void a(Bb bb2) {
            int i10;
            Integer num = this.f44876a;
            if (num != null) {
                if (TextUtils.isEmpty(bb2.f69650s0)) {
                    i10 = 3;
                } else {
                    i10 = num.intValue() == 1 ? 2 : 1;
                }
                bb2.f69640i0.setMaxLines(i10);
            }
            Integer num2 = this.f44877b;
            if (num != null && num2 != null) {
                int iIntValue = num2.intValue() + num.intValue();
                CustomTextView customTextView = bb2.f69631Z;
                if (iIntValue == 1) {
                    customTextView.setMaxLines(2);
                } else if (iIntValue != 2) {
                    customTextView.setVisibility(8);
                } else {
                    customTextView.setMaxLines(1);
                }
            }
            this.f44876a = null;
            this.f44877b = null;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, final int i10) {
            final N0 n10 = (N0) abstractC3245w;
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Bb bb2 = viewDataBinding instanceof Bb ? (Bb) viewDataBinding : null;
            if (bb2 != null) {
                bb2.f69641j0.post(new RunnableC0986d(this, 2, bb2));
                RunnableC0987e runnableC0987e = new RunnableC0987e(this, 4, bb2);
                CustomTextView customTextView = bb2.f69640i0;
                customTextView.post(runnableC0987e);
                final MediaEntity mediaEntity = this.f44878c;
                boolean z10 = mediaEntity instanceof Playlist;
                final ListenNowEpoxyController listenNowEpoxyController = this.f44879d;
                customTextView.setContentDescription(z10 ? listenNowEpoxyController.getChinAccessibilitySubtitle((Playlist) mediaEntity) : mediaEntity.getSubtitle());
                final Bundle bundle = new Bundle();
                bundle.putSerializable("KEY_ARTWORK_FLAVOR", Artwork.EditorialFlavor.SUPER_HERO_TALL);
                bundle.putBoolean("KEY_IS_LIVE_NOW", this.f44885k);
                final S0 s10 = this.l;
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.listennow.u
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        view.setTag(R.id.metrics_target_type, ClickEvent.ClickTargetType.powerSwooshItem);
                        N0 n11 = n10;
                        view.setTag(R.id.metrics_location_heading, n11 != null ? n11.f38126y : null);
                        view.setTag(R.id.metrics_location_description, n11 != null ? n11.f38111Q : null);
                        ListenNowEpoxyController listenNowEpoxyController2 = listenNowEpoxyController;
                        MediaEntity mediaEntity2 = mediaEntity;
                        view.setTag(R.id.metrics_kind, listenNowEpoxyController2.getMetricsKind(mediaEntity2));
                        s10.j(mediaEntity2, view, i10, bundle);
                    }
                };
                ConstraintLayout constraintLayout = bb2.f69630Y;
                constraintLayout.setOnClickListener(onClickListener);
                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.listennow.v
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        kotlin.jvm.internal.l.d(view);
                        return s10.q(mediaEntity, view, i10, bundle);
                    }
                });
                Recommendation recommendation = this.f44880e;
                N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, bb2.f30564d, i10, "PosterItem", recommendation.getId(), null, 96);
                String explanation = mediaEntity.getExplanation();
                if (explanation == null) {
                    EditorialCard editorialCard = this.f44881f;
                    explanation = editorialCard != null ? editorialCard.getExplanation() : null;
                }
                bVarC.f13242j = explanation;
                String str = this.f44882g;
                if (str == null) {
                    str = this.f44883h;
                }
                bVarC.f13243k = str;
                EditorialVideo editorialVideo = this.f44884j;
                bVarC.l = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                N8.d impressionLogger = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.k(bVarC.a(), recommendation.getId());
                }
                bb2.f30564d.setTag(com.apple.android.music.R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class D implements com.airbnb.epoxy.h0<N0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f44886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Recommendation f44887b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ EditorialCard f44888c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f44889d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f44890e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f44891f;

        public D(MediaEntity mediaEntity, Recommendation recommendation, EditorialCard editorialCard, String str, String str2, ListenNowEpoxyController listenNowEpoxyController) {
            this.f44886a = mediaEntity;
            this.f44887b = recommendation;
            this.f44888c = editorialCard;
            this.f44889d = str;
            this.f44890e = str2;
            this.f44891f = listenNowEpoxyController;
        }

        @Override // com.airbnb.epoxy.h0
        public final void a(AbstractC3235l abstractC3235l, AbstractC3235l.a aVar, float f10, float f11, int i10, int i11) {
            String explanation = null;
            ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
            Bb bb2 = viewDataBinding instanceof Bb ? (Bb) viewDataBinding : null;
            if (bb2 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = bb2.f69643l0.getSurfaceTextureListener();
                if (bb2.f69647p0 == null || !(surfaceTextureListener instanceof Y7.d)) {
                    return;
                }
                if (f11 == 100.0f || f11 == 0.0f) {
                    String unused = ListenNowEpoxyController.TAG;
                    ((Y7.d) surfaceTextureListener).c();
                }
                MediaEntity mediaEntity = this.f44886a;
                Recommendation recommendation = this.f44887b;
                ListenNowEpoxyController listenNowEpoxyController = this.f44891f;
                EditorialCard editorialCard = this.f44888c;
                String str = this.f44889d;
                String str2 = this.f44890e;
                if (f11 >= 60.0f && f10 >= 99.0f) {
                    Y7.d dVar = (Y7.d) surfaceTextureListener;
                    if (!dVar.c()) {
                        dVar.b();
                        N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, bb2.f30564d, -1, "PosterItem", recommendation.getId(), null, 96);
                        String explanation2 = mediaEntity.getExplanation();
                        if (explanation2 != null) {
                            explanation = explanation2;
                        } else if (editorialCard != null) {
                            explanation = editorialCard.getExplanation();
                        }
                        bVarC.f13242j = explanation;
                        if (str == null) {
                            str = str2;
                        }
                        bVarC.f13243k = str;
                        bVarC.l = true;
                        bVarC.f13244m = true;
                        N8.d impressionLogger = listenNowEpoxyController.getImpressionLogger();
                        if (impressionLogger != null) {
                            impressionLogger.k(bVarC.a(), recommendation.getId());
                            return;
                        }
                        return;
                    }
                }
                if (f11 < 60.0f || f10 < 99.0f) {
                    Y7.d dVar2 = (Y7.d) surfaceTextureListener;
                    if (dVar2.c()) {
                        dVar2.a();
                        N8.c.b bVarC2 = com.apple.android.music.metrics.c.c(mediaEntity, bb2.f30564d, -1, "PosterItem", recommendation.getId(), null, 96);
                        String explanation3 = mediaEntity.getExplanation();
                        if (explanation3 != null) {
                            explanation = explanation3;
                        } else if (editorialCard != null) {
                            explanation = editorialCard.getExplanation();
                        }
                        bVarC2.f13242j = explanation;
                        if (str == null) {
                            str = str2;
                        }
                        bVarC2.f13243k = str;
                        bVarC2.l = true;
                        bVarC2.f13244m = false;
                        N8.d impressionLogger2 = listenNowEpoxyController.getImpressionLogger();
                        if (impressionLogger2 != null) {
                            impressionLogger2.k(bVarC2.a(), recommendation.getId());
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class E implements com.airbnb.epoxy.i0<N0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f44893b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Recommendation f44894c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ EditorialCard f44895d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f44896e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f44897f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ EditorialVideo f44898g;

        public E(MediaEntity mediaEntity, Recommendation recommendation, EditorialCard editorialCard, String str, String str2, EditorialVideo editorialVideo) {
            this.f44893b = mediaEntity;
            this.f44894c = recommendation;
            this.f44895d = editorialCard;
            this.f44896e = str;
            this.f44897f = str2;
            this.f44898g = editorialVideo;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            N8.d impressionLogger;
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Bb bb2 = viewDataBinding instanceof Bb ? (Bb) viewDataBinding : null;
            if (bb2 != null) {
                CustomTextView explanation = bb2.f69634c0;
                if (i10 == 0) {
                    kotlin.jvm.internal.l.f(explanation, "explanation");
                    if (explanation.getVisibility() == 0) {
                        PorterDuff.Mode mode = PorterDuff.Mode.ADD;
                        f1.k(explanation);
                        return;
                    }
                    return;
                }
                if (i10 == 1) {
                    kotlin.jvm.internal.l.f(explanation, "explanation");
                    if (explanation.getVisibility() == 0) {
                        f1.e(explanation);
                        return;
                    }
                    return;
                }
                ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
                MediaEntity mediaEntity = this.f44893b;
                Recommendation recommendation = this.f44894c;
                if (i10 != 5) {
                    if (i10 == 6 && (impressionLogger = listenNowEpoxyController.getImpressionLogger()) != null) {
                        impressionLogger.i(mediaEntity, recommendation.getId());
                        return;
                    }
                    return;
                }
                listenNowEpoxyController.mSocialBadging.a(mediaEntity);
                N8.d impressionLogger2 = listenNowEpoxyController.getImpressionLogger();
                N8.c cVarD = impressionLogger2 != null ? impressionLogger2.d(mediaEntity, recommendation.getId()) : null;
                if (cVarD != null) {
                    cVarD.a();
                    return;
                }
                Object tag = bb2.f30564d.getTag(com.apple.android.music.R.id.metrics_position_index);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, bb2.f30564d, num != null ? num.intValue() : -1, "PosterItem", recommendation.getId(), null, 96);
                String explanation2 = mediaEntity.getExplanation();
                if (explanation2 == null) {
                    EditorialCard editorialCard = this.f44895d;
                    explanation2 = editorialCard != null ? editorialCard.getExplanation() : null;
                }
                bVarC.f13242j = explanation2;
                String str = this.f44896e;
                if (str == null) {
                    str = this.f44897f;
                }
                bVarC.f13243k = str;
                EditorialVideo editorialVideo = this.f44898g;
                bVarC.l = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                N8.d impressionLogger3 = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger3 != null) {
                    impressionLogger3.k(bVarC.a(), recommendation.getId());
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class F extends p054c8.a {
        public F() {
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            N8.d impressionLogger = listenNowEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.a(view);
            } else {
                listenNowEpoxyController.getMImpressionRecyclerViews().add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            N8.d impressionLogger = listenNowEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m(view);
            } else {
                listenNowEpoxyController.getMImpressionRecyclerViews().remove(view);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class G implements R0.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Recommendation f44901b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements com.airbnb.epoxy.c0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ListenNowEpoxyController f44902a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Recommendation f44903b;

            public a(ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation) {
                this.f44902a = listenNowEpoxyController;
                this.f44903b = recommendation;
            }

            @Override // com.airbnb.epoxy.c0
            public final void a(C3238o result) {
                kotlin.jvm.internal.l.g(result, "result");
                ListenNowEpoxyController listenNowEpoxyController = this.f44902a;
                listenNowEpoxyController.removeModelBuildListener(this);
                String id2 = this.f44903b.getId();
                if (id2 != null) {
                    String unused = ListenNowEpoxyController.TAG;
                    listenNowEpoxyController.getMRecommendationsToRefresh().add(id2);
                }
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements com.airbnb.epoxy.c0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ListenNowEpoxyController f44904a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Recommendation f44905b;

            public b(ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation) {
                this.f44904a = listenNowEpoxyController;
                this.f44905b = recommendation;
            }

            @Override // com.airbnb.epoxy.c0
            public final void a(C3238o result) {
                kotlin.jvm.internal.l.g(result, "result");
                ListenNowEpoxyController listenNowEpoxyController = this.f44904a;
                listenNowEpoxyController.removeModelBuildListener(this);
                String id2 = this.f44905b.getId();
                if (id2 != null) {
                    String unused = ListenNowEpoxyController.TAG;
                    listenNowEpoxyController.getMRecommendationsToRefresh().add(id2);
                }
            }
        }

        public G(Recommendation recommendation) {
            this.f44901b = recommendation;
        }

        @Override // com.apple.android.music.common.R0.a
        public final PlayerMainFragment.l c() {
            return null;
        }

        @Override // com.apple.android.music.common.R0.a
        public final void k(int i10, CollectionItemView collectionItemView) {
            Relationship relationship;
            MediaEntity[] entities;
            String id2;
            Integer numValueOf = collectionItemView != null ? Integer.valueOf(collectionItemView.getContentType()) : null;
            if (numValueOf == null || numValueOf.intValue() != 37) {
                String unused = ListenNowEpoxyController.TAG;
                new Throwable().fillInStackTrace();
                return;
            }
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            Xa.c mSocialHelper = listenNowEpoxyController.getMSocialHelper();
            String id3 = collectionItemView.getId();
            mSocialHelper.getClass();
            Mh.a aVarF = Xa.c.f(id3, "removeRecommendedFriend");
            A.b bVar = new A.b();
            ListenNowEpoxyController.TAG.getClass();
            aVarF.j(bVar, new D0().a());
            Recommendation recommendation = this.f44901b;
            Map<String, Relationship> relationships = recommendation.getRelationships();
            boolean z10 = false;
            if (relationships != null && (relationship = relationships.get("contents")) != null && (entities = relationship.getEntities()) != null) {
                int length = entities.length;
                while (i10 < length) {
                    MediaEntity mediaEntity = entities[i10];
                    SocialProfile socialProfile = mediaEntity instanceof SocialProfile ? (SocialProfile) mediaEntity : null;
                    if (socialProfile != null && (id2 = socialProfile.getId()) != null && id2.equals(collectionItemView.getId())) {
                        Set mRemovedRecommendedFriendIds = listenNowEpoxyController.getMRemovedRecommendedFriendIds();
                        String id4 = collectionItemView.getId();
                        kotlin.jvm.internal.l.f(id4, "getId(...)");
                        mRemovedRecommendedFriendIds.add(id4);
                        String unused2 = ListenNowEpoxyController.TAG;
                        socialProfile.getTitle();
                        socialProfile.getSubtitle();
                        listenNowEpoxyController.mViewModel.notifyRecommendationsUpdated();
                        listenNowEpoxyController.addModelBuildListener(new a(listenNowEpoxyController, recommendation));
                        z10 = true;
                    }
                    if (z10) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            if (z10) {
                return;
            }
            String unused3 = ListenNowEpoxyController.TAG;
            collectionItemView.getTitle();
            collectionItemView.getId();
            recommendation.getTitle();
            recommendation.getId();
            new Throwable().fillInStackTrace();
        }

        @Override // com.apple.android.music.common.R0.a
        public final void o(int i10, CollectionItemView collectionItemView) {
            Relationship relationship;
            MediaEntity[] entities;
            String id2;
            Integer numValueOf = collectionItemView != null ? Integer.valueOf(collectionItemView.getContentType()) : null;
            if (numValueOf == null || numValueOf.intValue() != 37) {
                String unused = ListenNowEpoxyController.TAG;
                new Throwable().fillInStackTrace();
                return;
            }
            Recommendation recommendation = this.f44901b;
            Map<String, Relationship> relationships = recommendation.getRelationships();
            boolean z10 = false;
            if (relationships != null && (relationship = relationships.get("contents")) != null && (entities = relationship.getEntities()) != null) {
                int length = entities.length;
                while (i10 < length) {
                    MediaEntity mediaEntity = entities[i10];
                    SocialProfile socialProfile = mediaEntity instanceof SocialProfile ? (SocialProfile) mediaEntity : null;
                    if (socialProfile != null && (id2 = socialProfile.getId()) != null && id2.equals(collectionItemView.getId())) {
                        socialProfile.setSocialProfileFollowStatus(collectionItemView.getSocialProfileFollowStatus());
                        String unused2 = ListenNowEpoxyController.TAG;
                        socialProfile.getTitle();
                        socialProfile.getSubtitle();
                        Objects.toString(socialProfile.getSocialProfileFollowStatus());
                        ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
                        listenNowEpoxyController.mViewModel.notifyRecommendationsUpdated();
                        listenNowEpoxyController.addModelBuildListener(new b(listenNowEpoxyController, recommendation));
                        z10 = true;
                    }
                    if (z10) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            if (z10) {
                return;
            }
            String unused3 = ListenNowEpoxyController.TAG;
            collectionItemView.getTitle();
            collectionItemView.getId();
            recommendation.getTitle();
            recommendation.getId();
            new Throwable().fillInStackTrace();
        }

        @Override // com.apple.android.music.common.R0.a
        public final boolean r() {
            return false;
        }

        @Override // com.apple.android.music.common.R0.a
        public final boolean v() {
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class H implements com.airbnb.epoxy.b0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Recommendation f44907b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f44908c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N8.c.b f44909d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f44910e;

        public H(Recommendation recommendation, int i10, N8.c.b bVar, p054c8.b bVar2) {
            this.f44907b = recommendation;
            this.f44908c = i10;
            this.f44909d = bVar;
            this.f44910e = bVar2;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                p054c8.b bVar = this.f44910e;
                bVar.c(absolutePeekCarousel2);
                bVar.a(absolutePeekCarousel2);
            }
            ListenNowEpoxyController.this.logRecommendationImpression(this.f44907b, this.f44908c, this.f44909d);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class I implements com.airbnb.epoxy.g0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f44911a;

        public I(p054c8.b bVar) {
            this.f44911a = bVar;
        }

        @Override // com.airbnb.epoxy.g0
        public final void d(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                this.f44911a.c(absolutePeekCarousel2);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class J implements com.airbnb.epoxy.i0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Recommendation f44913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f44914c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N8.c.b f44915d;

        public J(Recommendation recommendation, int i10, N8.c.b bVar) {
            this.f44913b = recommendation;
            this.f44914c = i10;
            this.f44915d = bVar;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            if (i10 == 0) {
                ListenNowEpoxyController.this.logRecommendationImpression(this.f44913b, this.f44914c, this.f44915d);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class K implements com.airbnb.epoxy.b0<B1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f44916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Recommendation f44917b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f44918c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ S0 f44919d;

        public K(MediaEntity mediaEntity, Recommendation recommendation, ListenNowEpoxyController listenNowEpoxyController, S0 s10) {
            this.f44916a = mediaEntity;
            this.f44917b = recommendation;
            this.f44918c = listenNowEpoxyController;
            this.f44919d = s10;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, final int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            final AbstractC5814af abstractC5814af = viewDataBinding instanceof AbstractC5814af ? (AbstractC5814af) viewDataBinding : null;
            if (abstractC5814af != null) {
                abstractC5814af.f71865e0.post(new Runnable() { // from class: com.apple.android.music.listennow.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC5814af abstractC5814af2 = abstractC5814af;
                        abstractC5814af2.f71864d0.setMaxLines(abstractC5814af2.f71865e0.getLineCount() <= 1 ? 2 : 1);
                    }
                });
                final S0 s10 = this.f44919d;
                final MediaEntity mediaEntity = this.f44916a;
                abstractC5814af.f71860Z.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.listennow.x
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        kotlin.jvm.internal.l.d(view);
                        s10.j(mediaEntity, view, i10, null);
                    }
                });
                abstractC5814af.f71861a0.setOnClickListener(new y(i10, 0, s10, mediaEntity));
                abstractC5814af.f71859Y.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.listennow.z
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        kotlin.jvm.internal.l.d(view);
                        s10.u(mediaEntity, view, i10);
                    }
                });
                abstractC5814af.f71858X.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.listennow.A
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        kotlin.jvm.internal.l.d(view);
                        s10.g(mediaEntity, view, i10);
                    }
                });
                Recommendation recommendation = this.f44917b;
                N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, abstractC5814af.f30564d, i10, "ShelfItem", recommendation.getId(), null, 96);
                N8.d impressionLogger = this.f44918c.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.k(bVarC.a(), recommendation.getId());
                }
                abstractC5814af.f30564d.setTag(com.apple.android.music.R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class L implements com.airbnb.epoxy.i0<B1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f44920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f44921b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Recommendation f44922c;

        public L(MediaEntity mediaEntity, ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation) {
            this.f44920a = mediaEntity;
            this.f44921b = listenNowEpoxyController;
            this.f44922c = recommendation;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            N8.d impressionLogger;
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            AbstractC5814af abstractC5814af = viewDataBinding instanceof AbstractC5814af ? (AbstractC5814af) viewDataBinding : null;
            if (abstractC5814af != null) {
                String unused = ListenNowEpoxyController.TAG;
                MediaEntity mediaEntity = this.f44920a;
                mediaEntity.getTitle();
                mediaEntity.getId();
                ListenNowEpoxyController listenNowEpoxyController = this.f44921b;
                Recommendation recommendation = this.f44922c;
                if (i10 != 5) {
                    if (i10 == 6 && (impressionLogger = listenNowEpoxyController.getImpressionLogger()) != null) {
                        impressionLogger.i(mediaEntity, recommendation.getId());
                        return;
                    }
                    return;
                }
                N8.d impressionLogger2 = listenNowEpoxyController.getImpressionLogger();
                N8.c cVarD = impressionLogger2 != null ? impressionLogger2.d(mediaEntity, recommendation.getId()) : null;
                if (cVarD != null) {
                    cVarD.a();
                    return;
                }
                Object tag = abstractC5814af.f30564d.getTag(com.apple.android.music.R.id.metrics_position_index);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, abstractC5814af.f30564d, num != null ? num.intValue() : -1, "ShelfItem", recommendation.getId(), null, 96);
                N8.d impressionLogger3 = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger3 != null) {
                    impressionLogger3.k(bVarC.a(), recommendation.getId());
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class M extends p054c8.a {
        public M() {
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            N8.d impressionLogger = listenNowEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.a(view);
            } else {
                listenNowEpoxyController.getMImpressionRecyclerViews().add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            N8.d impressionLogger = listenNowEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m(view);
            } else {
                listenNowEpoxyController.getMImpressionRecyclerViews().remove(view);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class N implements com.airbnb.epoxy.b0<y1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f44924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Recommendation f44925b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f44926c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ S0 f44927d;

        public N(MediaEntity mediaEntity, Recommendation recommendation, ListenNowEpoxyController listenNowEpoxyController, S0 s10) {
            this.f44924a = mediaEntity;
            this.f44925b = recommendation;
            this.f44926c = listenNowEpoxyController;
            this.f44927d = s10;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Se se2 = viewDataBinding instanceof Se ? (Se) viewDataBinding : null;
            if (se2 != null) {
                MediaEntity mediaEntity = this.f44924a;
                Recommendation recommendation = this.f44925b;
                S0 s10 = this.f44927d;
                ViewOnClickListenerC2725i viewOnClickListenerC2725i = new ViewOnClickListenerC2725i(s10, mediaEntity, i10, recommendation, 1);
                ConstraintLayout constraintLayout = se2.f71124b0;
                constraintLayout.setOnClickListener(viewOnClickListenerC2725i);
                constraintLayout.setOnLongClickListener(new com.apple.android.music.listennow.B(i10, 0, s10, mediaEntity));
                N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, se2.f30564d, i10, "ShelfItem", recommendation.getId(), null, 96);
                N8.d impressionLogger = this.f44926c.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.k(bVarC.a(), recommendation.getId());
                }
                se2.f30564d.setTag(com.apple.android.music.R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class O implements com.airbnb.epoxy.g0<y1, AbstractC3235l.a> {
        public O() {
        }

        @Override // com.airbnb.epoxy.g0
        public final void d(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Se se2 = viewDataBinding instanceof Se ? (Se) viewDataBinding : null;
            if (se2 != null) {
                se2.f71124b0.getLayoutParams().height = ListenNowEpoxyController.this.mCtx.getResources().getInteger(com.apple.android.music.R.integer.custom_wrap_content);
                se2.f71123a0.setVisibility(0);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class P implements com.airbnb.epoxy.i0<y1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f44929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f44930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Recommendation f44931c;

        public P(MediaEntity mediaEntity, ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation) {
            this.f44929a = mediaEntity;
            this.f44930b = listenNowEpoxyController;
            this.f44931c = recommendation;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            N8.d impressionLogger;
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Se se2 = viewDataBinding instanceof Se ? (Se) viewDataBinding : null;
            if (se2 != null) {
                String unused = ListenNowEpoxyController.TAG;
                MediaEntity mediaEntity = this.f44929a;
                mediaEntity.getTitle();
                mediaEntity.getId();
                ListenNowEpoxyController listenNowEpoxyController = this.f44930b;
                Recommendation recommendation = this.f44931c;
                if (i10 != 5) {
                    if (i10 == 6 && (impressionLogger = listenNowEpoxyController.getImpressionLogger()) != null) {
                        impressionLogger.i(mediaEntity, recommendation.getId());
                        return;
                    }
                    return;
                }
                listenNowEpoxyController.mSocialBadging.a(mediaEntity);
                N8.d impressionLogger2 = listenNowEpoxyController.getImpressionLogger();
                N8.c cVarD = impressionLogger2 != null ? impressionLogger2.d(mediaEntity, recommendation.getId()) : null;
                if (cVarD != null) {
                    cVarD.a();
                    return;
                }
                Object tag = se2.f30564d.getTag(com.apple.android.music.R.id.metrics_position_index);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, se2.f30564d, num != null ? num.intValue() : -1, "ShelfItem", recommendation.getId(), null, 96);
                N8.d impressionLogger3 = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger3 != null) {
                    impressionLogger3.k(bVarC.a(), recommendation.getId());
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Q implements com.airbnb.epoxy.b0<w1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f44932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f44933b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f44934c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Recommendation f44935d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f44936e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ MutableLiveData<String[]> f44937f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ S0 f44938g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.K<String[]> f44939h;

        public Q(MediaEntity mediaEntity, Recommendation recommendation, ListenNowEpoxyController listenNowEpoxyController, MutableLiveData<String[]> mutableLiveData, S0 s10, androidx.lifecycle.K<String[]> k10) {
            this.f44934c = mediaEntity;
            this.f44935d = recommendation;
            this.f44936e = listenNowEpoxyController;
            this.f44937f = mutableLiveData;
            this.f44938g = s10;
            this.f44939h = k10;
        }

        public final void a(Oe oe2) {
            String str;
            Integer num = this.f44932a;
            if (num != null) {
                oe2.f70768Z.setVisibility((num.intValue() <= 1 || !((str = oe2.f70778j0) == null || Gj.A.Q(str))) ? 0 : 8);
            }
            this.f44932a = null;
            this.f44933b = null;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, final int i10) {
            androidx.lifecycle.K<String[]> k10;
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            final Oe oe2 = viewDataBinding instanceof Oe ? (Oe) viewDataBinding : null;
            if (oe2 != null) {
                oe2.f70770b0.post(new C3.B(this, 2, oe2));
                oe2.f70768Z.post(new Runnable() { // from class: com.apple.android.music.listennow.C
                    @Override // java.lang.Runnable
                    public final void run() {
                        Oe oe3 = oe2;
                        Integer numValueOf = Integer.valueOf(oe3.f70768Z.getLineCount());
                        ListenNowEpoxyController.Q q2 = this.f44832a;
                        q2.f44933b = numValueOf;
                        if (q2.f44932a != null) {
                            q2.a(oe3);
                        }
                    }
                });
                ConstraintLayout constraintLayout = oe2.f70769a0;
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                ListenNowEpoxyController listenNowEpoxyController = this.f44936e;
                layoutParams.height = listenNowEpoxyController.mCtx.getResources().getInteger(com.apple.android.music.R.integer.custom_match_parent);
                constraintLayout.setLayoutParams(layoutParams);
                final MediaEntity mediaEntity = this.f44934c;
                final S0 s10 = this.f44938g;
                constraintLayout.setOnClickListener(new com.apple.android.music.listennow.D(s10, mediaEntity, i10, 0));
                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.listennow.E
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        kotlin.jvm.internal.l.d(view);
                        return s10.q(mediaEntity, view, i10, null);
                    }
                });
                Recommendation recommendation = this.f44935d;
                N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, oe2.f30564d, i10, "ShelfItem", recommendation.getId(), null, 96);
                N8.d impressionLogger = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.k(bVarC.a(), recommendation.getId());
                }
                oe2.f30564d.setTag(com.apple.android.music.R.id.metrics_position_index, Integer.valueOf(i10));
                if (mediaEntity.getPersistentId() != null) {
                    MutableLiveData<String[]> mutableLiveData = this.f44937f;
                    if (mutableLiveData.getValue() == null) {
                        oe2.g0(listenNowEpoxyController.mViewLifecycleOwner);
                        androidx.lifecycle.C c10 = listenNowEpoxyController.mViewLifecycleOwner;
                        if (c10 != null && (k10 = this.f44939h) != null) {
                            mutableLiveData.observe(c10, (androidx.lifecycle.K<? super String[]>) k10);
                        }
                        CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null, false);
                        if (collectionItemView != null) {
                            com.apple.android.music.common.N.INSTANCE.w(new DelegatingCollectionItemView(collectionItemView, mutableLiveData, false, 4, null));
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class R implements com.airbnb.epoxy.g0<w1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.K<String[]> f44940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MutableLiveData<String[]> f44941b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f44942c;

        public R(androidx.lifecycle.K<String[]> k10, MutableLiveData<String[]> mutableLiveData, ListenNowEpoxyController listenNowEpoxyController) {
            this.f44940a = k10;
            this.f44941b = mutableLiveData;
            this.f44942c = listenNowEpoxyController;
        }

        @Override // com.airbnb.epoxy.g0
        public final void d(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar) {
            AbstractC3235l.a aVar2 = aVar;
            androidx.lifecycle.K<String[]> k10 = this.f44940a;
            if (k10 != null) {
                this.f44941b.removeObserver(k10);
            }
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Oe oe2 = viewDataBinding instanceof Oe ? (Oe) viewDataBinding : null;
            if (oe2 != null) {
                oe2.f70769a0.getLayoutParams().height = this.f44942c.mCtx.getResources().getInteger(com.apple.android.music.R.integer.custom_wrap_content);
                oe2.f70768Z.setVisibility(0);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class S implements com.airbnb.epoxy.i0<w1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f44943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f44944b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Recommendation f44945c;

        public S(MediaEntity mediaEntity, ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation) {
            this.f44943a = mediaEntity;
            this.f44944b = listenNowEpoxyController;
            this.f44945c = recommendation;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            N8.d impressionLogger;
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Oe oe2 = viewDataBinding instanceof Oe ? (Oe) viewDataBinding : null;
            if (oe2 != null) {
                String unused = ListenNowEpoxyController.TAG;
                MediaEntity mediaEntity = this.f44943a;
                mediaEntity.getTitle();
                mediaEntity.getId();
                ListenNowEpoxyController listenNowEpoxyController = this.f44944b;
                Recommendation recommendation = this.f44945c;
                if (i10 != 5) {
                    if (i10 == 6 && (impressionLogger = listenNowEpoxyController.getImpressionLogger()) != null) {
                        impressionLogger.i(mediaEntity, recommendation.getId());
                        return;
                    }
                    return;
                }
                listenNowEpoxyController.mSocialBadging.a(mediaEntity);
                N8.d impressionLogger2 = listenNowEpoxyController.getImpressionLogger();
                N8.c cVarD = impressionLogger2 != null ? impressionLogger2.d(mediaEntity, recommendation.getId()) : null;
                if (cVarD != null) {
                    cVarD.a();
                    return;
                }
                Object tag = oe2.f30564d.getTag(com.apple.android.music.R.id.metrics_position_index);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, oe2.f30564d, num != null ? num.intValue() : -1, "ShelfItem", recommendation.getId(), null, 96);
                N8.d impressionLogger3 = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger3 != null) {
                    impressionLogger3.k(bVarC.a(), recommendation.getId());
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class T implements com.airbnb.epoxy.b0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Recommendation f44947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f44948c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N8.c.b f44949d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f44950e;

        public T(Recommendation recommendation, int i10, N8.c.b bVar, p054c8.b bVar2) {
            this.f44947b = recommendation;
            this.f44948c = i10;
            this.f44949d = bVar;
            this.f44950e = bVar2;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                p054c8.b bVar = this.f44950e;
                bVar.c(absolutePeekCarousel2);
                bVar.a(absolutePeekCarousel2);
            }
            ListenNowEpoxyController.this.logRecommendationImpression(this.f44947b, this.f44948c, this.f44949d);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class U implements com.airbnb.epoxy.g0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f44951a;

        public U(p054c8.b bVar) {
            this.f44951a = bVar;
        }

        @Override // com.airbnb.epoxy.g0
        public final void d(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                this.f44951a.c(absolutePeekCarousel2);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class V implements com.airbnb.epoxy.i0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Recommendation f44953b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f44954c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N8.c.b f44955d;

        public V(Recommendation recommendation, int i10, N8.c.b bVar) {
            this.f44953b = recommendation;
            this.f44954c = i10;
            this.f44955d = bVar;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            if (i10 == 0) {
                ListenNowEpoxyController.this.logRecommendationImpression(this.f44953b, this.f44954c, this.f44955d);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class W extends p054c8.a {
        public W() {
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            N8.d impressionLogger = listenNowEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.a(view);
            } else {
                listenNowEpoxyController.getMImpressionRecyclerViews().add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            N8.d impressionLogger = listenNowEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m(view);
            } else {
                listenNowEpoxyController.getMImpressionRecyclerViews().remove(view);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class X implements com.airbnb.epoxy.b0<r1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f44957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f44958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Recommendation f44959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ EditorialCard f44960d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ EditorialVideo f44961e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f44962f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ EditorialVideo.Flavor f44963g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ boolean f44964h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ S0 f44965j;

        public X(MediaEntity mediaEntity, int i10, Recommendation recommendation, EditorialCard editorialCard, EditorialVideo editorialVideo, ListenNowEpoxyController listenNowEpoxyController, EditorialVideo.Flavor flavor, boolean z10, S0 s10) {
            this.f44957a = mediaEntity;
            this.f44958b = i10;
            this.f44959c = recommendation;
            this.f44960d = editorialCard;
            this.f44961e = editorialVideo;
            this.f44962f = listenNowEpoxyController;
            this.f44963g = flavor;
            this.f44964h = z10;
            this.f44965j = s10;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            final r1 r1Var = (r1) abstractC3245w;
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            AbstractC6100re abstractC6100re = viewDataBinding instanceof AbstractC6100re ? (AbstractC6100re) viewDataBinding : null;
            if (abstractC6100re != null) {
                final Bundle bundle = new Bundle();
                bundle.putSerializable("KEY_ARTWORK_FLAVOR", this.f44963g.getFallbackArt());
                bundle.putBoolean("KEY_IS_LIVE_NOW", this.f44964h);
                final ListenNowEpoxyController listenNowEpoxyController = this.f44962f;
                final MediaEntity mediaEntity = this.f44957a;
                final S0 s10 = this.f44965j;
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.listennow.F
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        view.setTag(R.id.metrics_target_type, ClickEvent.ClickTargetType.posterItem);
                        r1 r1Var2 = r1Var;
                        view.setTag(R.id.metrics_location_description, r1Var2 != null ? r1Var2.f47986L : null);
                        ListenNowEpoxyController listenNowEpoxyController2 = listenNowEpoxyController;
                        MediaEntity mediaEntity2 = mediaEntity;
                        view.setTag(R.id.metrics_kind, listenNowEpoxyController2.getMetricsKind(mediaEntity2));
                        s10.j(mediaEntity2, view, 0, bundle);
                    }
                };
                ConstraintLayout constraintLayout = abstractC6100re.f73391X;
                constraintLayout.setOnClickListener(onClickListener);
                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.listennow.G
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        kotlin.jvm.internal.l.d(view);
                        return s10.q(mediaEntity, view, 0, bundle);
                    }
                });
                Recommendation recommendation = this.f44959c;
                N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, abstractC6100re.f30564d, this.f44958b, "PosterItem", recommendation.getId(), null, 96);
                EditorialCard editorialCard = this.f44960d;
                String explanation = editorialCard.getExplanation();
                if (explanation == null) {
                    explanation = mediaEntity.getExplanation();
                }
                bVarC.f13242j = explanation;
                bVarC.f13243k = editorialCard.getCaption();
                EditorialVideo editorialVideo = this.f44961e;
                bVarC.l = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                bVarC.f13245n = recommendation.getRecommendationId();
                N8.d impressionLogger = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.k(bVarC.a(), recommendation.getId());
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Y implements com.airbnb.epoxy.i0<r1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f44967b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Recommendation f44968c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f44969d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ EditorialCard f44970e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ EditorialVideo f44971f;

        public Y(MediaEntity mediaEntity, Recommendation recommendation, int i10, EditorialCard editorialCard, EditorialVideo editorialVideo) {
            this.f44967b = mediaEntity;
            this.f44968c = recommendation;
            this.f44969d = i10;
            this.f44970e = editorialCard;
            this.f44971f = editorialVideo;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            MediaEntity mediaEntity = this.f44967b;
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            if (i10 == 0) {
                listenNowEpoxyController.mSocialBadging.a(mediaEntity);
            }
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            AbstractC6100re abstractC6100re = viewDataBinding instanceof AbstractC6100re ? (AbstractC6100re) viewDataBinding : null;
            if (abstractC6100re != null) {
                String unused = ListenNowEpoxyController.TAG;
                mediaEntity.getTitle();
                mediaEntity.getId();
                TextureView.SurfaceTextureListener surfaceTextureListener = abstractC6100re.f73398e0.getSurfaceTextureListener();
                Recommendation recommendation = this.f44968c;
                EditorialCard editorialCard = this.f44970e;
                int i11 = this.f44969d;
                EditorialVideo editorialVideo = this.f44971f;
                if (i10 == 0) {
                    N8.d impressionLogger = listenNowEpoxyController.getImpressionLogger();
                    N8.c cVarD = impressionLogger != null ? impressionLogger.d(mediaEntity, recommendation.getId()) : null;
                    if (cVarD != null) {
                        cVarD.f13228r = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                        cVarD.a();
                        return;
                    }
                    N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, abstractC6100re.f30564d, i11, "PosterItem", recommendation.getId(), null, 96);
                    String explanation = editorialCard.getExplanation();
                    if (explanation == null) {
                        explanation = mediaEntity.getExplanation();
                    }
                    bVarC.f13242j = explanation;
                    bVarC.f13243k = editorialCard.getCaption();
                    bVarC.l = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                    bVarC.f13245n = recommendation.getRecommendationId();
                    N8.d impressionLogger2 = listenNowEpoxyController.getImpressionLogger();
                    if (impressionLogger2 != null) {
                        impressionLogger2.k(bVarC.a(), recommendation.getId());
                        return;
                    }
                    return;
                }
                if (i10 == 1) {
                    String unused2 = ListenNowEpoxyController.TAG;
                    if (abstractC6100re.f73401h0 != null && (surfaceTextureListener instanceof Y7.d)) {
                        Y7.d dVar = (Y7.d) surfaceTextureListener;
                        if (dVar.c()) {
                            dVar.a();
                        }
                    }
                    N8.d impressionLogger3 = listenNowEpoxyController.getImpressionLogger();
                    N8.c cVarD2 = impressionLogger3 != null ? impressionLogger3.d(mediaEntity, recommendation.getId()) : null;
                    if (cVarD2 != null) {
                        cVarD2.f13228r = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                    }
                    if (cVarD2 != null) {
                        cVarD2.f13229s = false;
                    }
                    N8.d impressionLogger4 = listenNowEpoxyController.getImpressionLogger();
                    if (impressionLogger4 != null) {
                        impressionLogger4.i(mediaEntity, recommendation.getId());
                        return;
                    }
                    return;
                }
                if (i10 == 2) {
                    if (abstractC6100re.f73401h0 == null || !(surfaceTextureListener instanceof Y7.d)) {
                        return;
                    }
                    String unused3 = ListenNowEpoxyController.TAG;
                    Y7.d dVar2 = (Y7.d) surfaceTextureListener;
                    if (dVar2.c()) {
                        return;
                    }
                    dVar2.b();
                    N8.c.b bVarC2 = com.apple.android.music.metrics.c.c(mediaEntity, abstractC6100re.f30564d, i11, "PosterItem", recommendation.getId(), null, 96);
                    String explanation2 = editorialCard.getExplanation();
                    if (explanation2 == null) {
                        explanation2 = mediaEntity.getExplanation();
                    }
                    bVarC2.f13242j = explanation2;
                    bVarC2.f13243k = editorialCard.getCaption();
                    bVarC2.l = true;
                    bVarC2.f13244m = true;
                    bVarC2.f13245n = recommendation.getRecommendationId();
                    N8.d impressionLogger5 = listenNowEpoxyController.getImpressionLogger();
                    if (impressionLogger5 != null) {
                        impressionLogger5.k(bVarC2.a(), recommendation.getId());
                        return;
                    }
                    return;
                }
                if (i10 == 3 && abstractC6100re.f73401h0 != null && (surfaceTextureListener instanceof Y7.d)) {
                    String unused4 = ListenNowEpoxyController.TAG;
                    Y7.d dVar3 = (Y7.d) surfaceTextureListener;
                    if (dVar3.c()) {
                        dVar3.a();
                        N8.c.b bVarC3 = com.apple.android.music.metrics.c.c(mediaEntity, abstractC6100re.f30564d, i11, "PosterItem", recommendation.getId(), null, 96);
                        String explanation3 = editorialCard.getExplanation();
                        if (explanation3 == null) {
                            explanation3 = mediaEntity.getExplanation();
                        }
                        bVarC3.f13242j = explanation3;
                        bVarC3.f13243k = editorialCard.getCaption();
                        bVarC3.l = true;
                        bVarC3.f13244m = false;
                        bVarC3.f13245n = recommendation.getRecommendationId();
                        N8.d impressionLogger6 = listenNowEpoxyController.getImpressionLogger();
                        if (impressionLogger6 != null) {
                            impressionLogger6.k(bVarC3.a(), recommendation.getId());
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Z extends r1 {

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F f44972W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f44973X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public final /* synthetic */ EditorialCard f44974Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f44975Z;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F f44976a0;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public final /* synthetic */ EditorialCard f44977b0;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F f44978c0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f44979d0;

        public Z(kotlin.jvm.internal.F f10, ListenNowEpoxyController listenNowEpoxyController, EditorialCard editorialCard, MediaEntity mediaEntity, kotlin.jvm.internal.F f11, EditorialCard editorialCard2, kotlin.jvm.internal.F f12, MediaEntity mediaEntity2) {
            this.f44972W = f10;
            this.f44973X = listenNowEpoxyController;
            this.f44974Y = editorialCard;
            this.f44975Z = mediaEntity;
            this.f44976a0 = f11;
            this.f44977b0 = editorialCard2;
            this.f44978c0 = f12;
            this.f44979d0 = mediaEntity2;
        }

        /* JADX WARN: Type inference failed for: r8v4, types: [T, com.apple.android.music.figarometrics.events.ComponentRenderEvent] */
        @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final void h(AbstractC3235l.a holder, AbstractC3245w<?> abstractC3245w) {
            String str;
            String str2;
            String str3;
            kotlin.jvm.internal.l.g(holder, "holder");
            super.h(holder, abstractC3245w);
            ViewDataBinding viewDataBinding = holder.f37500a;
            kotlin.jvm.internal.l.d(viewDataBinding);
            ListenNowEpoxyController listenNowEpoxyController = this.f44973X;
            if ((abstractC3245w instanceof r1) && (viewDataBinding instanceof AbstractC6100re)) {
                r1 r1Var = (r1) abstractC3245w;
                String str4 = r1Var.f47990U;
                if (str4 != null && str4.length() > 0 && this.f47989T.booleanValue()) {
                    AbstractC6100re abstractC6100re = (AbstractC6100re) viewDataBinding;
                    D3 d10 = abstractC6100re.f73397d0;
                    d10.f69756X.setText(r1Var.f47990U);
                    View liveBadge = abstractC6100re.f73394a0;
                    kotlin.jvm.internal.l.f(liveBadge, "liveBadge");
                    CustomTextView upcomingText = d10.f69756X;
                    kotlin.jvm.internal.l.f(upcomingText, "upcomingText");
                    listenNowEpoxyController.animateLiveBadgingTransition(liveBadge, upcomingText);
                } else if (r1Var.f47989T.booleanValue() && (str3 = this.f47990U) != null && str3.length() > 0) {
                    AbstractC6100re abstractC6100re2 = (AbstractC6100re) viewDataBinding;
                    CustomTextView upcomingText2 = abstractC6100re2.f73397d0.f69756X;
                    kotlin.jvm.internal.l.f(upcomingText2, "upcomingText");
                    View liveBadge2 = abstractC6100re2.f73394a0;
                    kotlin.jvm.internal.l.f(liveBadge2, "liveBadge");
                    listenNowEpoxyController.animateLiveBadgingTransition(upcomingText2, liveBadge2);
                } else if (!r1Var.f47989T.booleanValue() || this.f47989T.booleanValue()) {
                    String str5 = r1Var.f47990U;
                    if (str5 == null || str5.length() <= 0 || !((str2 = this.f47990U) == null || str2.length() == 0)) {
                        String str6 = r1Var.f47990U;
                        if (str6 != null && (str = this.f47990U) != null && !str6.equals(str)) {
                            CustomTextView upcomingText3 = ((AbstractC6100re) viewDataBinding).f73397d0.f69756X;
                            kotlin.jvm.internal.l.f(upcomingText3, "upcomingText");
                            String str7 = r1Var.f47990U;
                            kotlin.jvm.internal.l.f(str7, "upcomingTime(...)");
                            String str8 = this.f47990U;
                            kotlin.jvm.internal.l.f(str8, "upcomingTime(...)");
                            listenNowEpoxyController.animateLiveBadgingUpdate(upcomingText3, str7, str8);
                        }
                    } else {
                        D3 d11 = ((AbstractC6100re) viewDataBinding).f73397d0;
                        d11.f69756X.setText(r1Var.f47990U);
                        CustomTextView upcomingText4 = d11.f69756X;
                        kotlin.jvm.internal.l.f(upcomingText4, "upcomingText");
                        listenNowEpoxyController.animateLiveBadgingExpiration(upcomingText4);
                    }
                } else {
                    View liveBadge3 = ((AbstractC6100re) viewDataBinding).f73394a0;
                    kotlin.jvm.internal.l.f(liveBadge3, "liveBadge");
                    listenNowEpoxyController.animateLiveBadgingExpiration(liveBadge3);
                }
            } else {
                String unused = ListenNowEpoxyController.TAG;
                kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
                h3.b(Z.class).i();
                h3.b(abstractC3245w.getClass()).i();
                h3.b(viewDataBinding.getClass()).i();
                new Throwable().fillInStackTrace();
            }
            if ((abstractC3245w instanceof r1) && (viewDataBinding instanceof AbstractC6100re)) {
                String str9 = this.f47985H;
                String str10 = ((r1) abstractC3245w).f47985H;
                TextureView videoTexture = ((AbstractC6100re) viewDataBinding).f73398e0;
                kotlin.jvm.internal.l.f(videoTexture, "videoTexture");
                EditorialCard editorialCard = this.f44977b0;
                if (listenNowEpoxyController.cardNeedsVideoPreparation(str9, str10, videoTexture, editorialCard.getCaption())) {
                    String unused2 = ListenNowEpoxyController.TAG;
                    editorialCard.getCaption();
                    this.f44978c0.f62969a = listenNowEpoxyController.prepareVideoForCard(this.f47985H, videoTexture, editorialCard.getCaption(), this.f44979d0.getId(), "PosterItem");
                }
            }
        }

        /* JADX WARN: Type inference failed for: r7v6, types: [T, com.apple.android.music.figarometrics.events.ComponentRenderEvent] */
        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public final void u(AbstractC3235l.a vh2) {
            kotlin.jvm.internal.l.g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f37500a;
            AbstractC6100re abstractC6100re = viewDataBinding instanceof AbstractC6100re ? (AbstractC6100re) viewDataBinding : null;
            if (abstractC6100re != null) {
                String str = abstractC6100re.f73401h0;
                TextureView videoTexture = abstractC6100re.f73398e0;
                kotlin.jvm.internal.l.f(videoTexture, "videoTexture");
                this.f44972W.f62969a = this.f44973X.prepareVideoForCard(str, videoTexture, this.f44974Y.getCaption(), this.f44975Z.getId(), "PosterItem");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public final void v(AbstractC3235l.a vh2) {
            kotlin.jvm.internal.l.g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f37500a;
            AbstractC6100re abstractC6100re = viewDataBinding instanceof AbstractC6100re ? (AbstractC6100re) viewDataBinding : null;
            if (abstractC6100re != null) {
                TextureView videoTexture = abstractC6100re.f73398e0;
                kotlin.jvm.internal.l.f(videoTexture, "videoTexture");
                this.f44973X.cleanupVideoForCard(videoTexture, (ComponentRenderEvent) this.f44976a0.f62969a);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3725a implements androidx.lifecycle.B {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.C f44980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f44981b;

        public C3725a(androidx.lifecycle.C c10, ListenNowEpoxyController listenNowEpoxyController) {
            this.f44980a = c10;
            this.f44981b = listenNowEpoxyController;
        }

        @androidx.lifecycle.L(AbstractC2922u.a.ON_STOP)
        public final void executePendingRecommendationsRefresh() {
            Iterator it = this.f44981b.getMRecommendationsToRefresh().iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String unused = ListenNowEpoxyController.TAG;
                p020ai.t tVar = RecommendationHelper.f45194c;
                RecommendationHelper.b.a().c(str);
                it.remove();
            }
        }

        @androidx.lifecycle.L(AbstractC2922u.a.ON_STOP)
        public final void pauseAllMotion() {
            this.f44981b.pauseMotion();
        }

        @androidx.lifecycle.L(AbstractC2922u.a.ON_DESTROY)
        public final void removeSelf() {
            String unused = ListenNowEpoxyController.TAG;
            this.f44980a.getLifecycle().d(this);
            this.f44981b.mViewLifecycleOwner = null;
        }

        @androidx.lifecycle.L(AbstractC2922u.a.ON_START)
        public final void requeryExpiredInflectionPoints() {
            String unused = ListenNowEpoxyController.TAG;
            this.f44981b.refreshInflectionPoints();
        }

        @androidx.lifecycle.L(AbstractC2922u.a.ON_START)
        public final void restartMotionOnVisibleCards() {
            this.f44981b.restartMotion();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a0 implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f44982a;

        public a0(String str, String str2, ListenNowEpoxyController listenNowEpoxyController) {
            this.f44982a = listenNowEpoxyController;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            String unused = ListenNowEpoxyController.TAG;
            this.f44982a.mEpoxyVisRegistry.a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b0 implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextureView.SurfaceTextureListener f44983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f44984b;

        public b0(TextureView.SurfaceTextureListener surfaceTextureListener, String str, String str2, ListenNowEpoxyController listenNowEpoxyController) {
            this.f44983a = surfaceTextureListener;
            this.f44984b = listenNowEpoxyController;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            String unused = ListenNowEpoxyController.TAG;
            Objects.toString(this.f44983a);
            this.f44984b.mEpoxyVisRegistry.a();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3727c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f44985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f44986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f44987c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f44988d;

        public C3727c(String str, String title, String description, String actionButtonText) {
            kotlin.jvm.internal.l.g(title, "title");
            kotlin.jvm.internal.l.g(description, "description");
            kotlin.jvm.internal.l.g(actionButtonText, "actionButtonText");
            this.f44985a = str;
            this.f44986b = title;
            this.f44987c = description;
            this.f44988d = actionButtonText;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C3727c)) {
                return false;
            }
            C3727c c3727c = (C3727c) obj;
            return kotlin.jvm.internal.l.c(this.f44985a, c3727c.f44985a) && kotlin.jvm.internal.l.c(this.f44986b, c3727c.f44986b) && kotlin.jvm.internal.l.c(this.f44987c, c3727c.f44987c) && kotlin.jvm.internal.l.c(this.f44988d, c3727c.f44988d);
        }

        public final int hashCode() {
            String str = this.f44985a;
            return this.f44988d.hashCode() + J3.C.a(J3.C.a((str == null ? 0 : str.hashCode()) * 31, 31, this.f44986b), 31, this.f44987c);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ConcertTooltipConfig(locationCityName=");
            sb2.append(this.f44985a);
            sb2.append(", title=");
            sb2.append(this.f44986b);
            sb2.append(", description=");
            sb2.append(this.f44987c);
            sb2.append(", actionButtonText=");
            return J3.B.a(sb2, this.f44988d, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f44989a;

        public c0(TextureView textureView, String str, String str2, ListenNowEpoxyController listenNowEpoxyController) {
            this.f44989a = listenNowEpoxyController;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String unused = ListenNowEpoxyController.TAG;
            this.f44989a.mEpoxyVisRegistry.a();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC3728d {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ EnumC3728d[] $VALUES;
        public static final EnumC3728d END;
        public static final EnumC3728d START;

        static {
            EnumC3728d enumC3728d = new EnumC3728d("START", 0);
            START = enumC3728d;
            EnumC3728d enumC3728d2 = new EnumC3728d("END", 1);
            END = enumC3728d2;
            EnumC3728d[] enumC3728dArr = {enumC3728d, enumC3728d2};
            $VALUES = enumC3728dArr;
            $ENTRIES = C4609h0.e(enumC3728dArr);
        }

        public EnumC3728d() {
            throw null;
        }

        public static EnumC3728d valueOf(String str) {
            return (EnumC3728d) Enum.valueOf(EnumC3728d.class, str);
        }

        public static EnumC3728d[] values() {
            return (EnumC3728d[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d0 extends C5267k implements p308oi.l<Set<String>, Unit> {
        @Override // p308oi.l
        public final Unit invoke(Set<String> set) {
            Set<String> p8 = set;
            kotlin.jvm.internal.l.g(p8, "p0");
            ((ListenNowEpoxyController) this.receiver).lookupInflectionPoints(p8);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3729e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f44990a;

        public C3729e(View view) {
            this.f44990a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            View view = this.f44990a;
            view.setVisibility(8);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e0 extends Sh.a<MediaLibrary.MediaLibraryState> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f44991b;

        public e0() {
        }

        @Override // p522zh.k
        public final void b() {
            if (this.f44991b) {
                return;
            }
            String unused = ListenNowEpoxyController.TAG;
        }

        @Override // p522zh.k
        public final void c(Object obj) {
            MediaLibrary.MediaLibraryState state = (MediaLibrary.MediaLibraryState) obj;
            kotlin.jvm.internal.l.g(state, "state");
            if (state == MediaLibrary.MediaLibraryState.INITIALIZED) {
                this.f44991b = true;
                String unused = ListenNowEpoxyController.TAG;
                ListenNowEpoxyController.this.mViewModel.loadRecommendations(false);
                dispose();
            }
        }

        @Override // p522zh.k
        public final void onError(Throwable e10) {
            kotlin.jvm.internal.l.g(e10, "e");
            String unused = ListenNowEpoxyController.TAG;
            e10.getMessage();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3730f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f44993a;

        public C3730f(View view) {
            this.f44993a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            View view = this.f44993a;
            view.setVisibility(8);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f0 implements View.OnAttachStateChangeListener {
        public f0() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View v9) {
            kotlin.jvm.internal.l.g(v9, "v");
            if (v9 instanceof RecyclerView) {
                ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
                N8.d impressionLogger = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.a((RecyclerView) v9);
                } else {
                    listenNowEpoxyController.getMImpressionRecyclerViews().add(v9);
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View v9) {
            kotlin.jvm.internal.l.g(v9, "v");
            if (v9 instanceof RecyclerView) {
                ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
                N8.d impressionLogger = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m((RecyclerView) v9);
                } else {
                    listenNowEpoxyController.getMImpressionRecyclerViews().remove(v9);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3731g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f44995a;

        public C3731g(View view) {
            this.f44995a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            this.f44995a.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g0 implements Comparator<p020ai.u<? extends String, ? extends EnumC3728d, ? extends Date>> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(p020ai.u<? extends String, ? extends EnumC3728d, ? extends Date> uVar, p020ai.u<? extends String, ? extends EnumC3728d, ? extends Date> uVar2) {
            p020ai.u<? extends String, ? extends EnumC3728d, ? extends Date> uVar3 = uVar;
            p020ai.u<? extends String, ? extends EnumC3728d, ? extends Date> uVar4 = uVar2;
            if (uVar3 == null && uVar4 == null) {
                return 0;
            }
            if (uVar3 == null) {
                return -1;
            }
            if (uVar4 == null) {
                return 1;
            }
            return ((Date) uVar3.f29121c).compareTo((Date) uVar4.f29121c);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3732h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f44996a;

        public C3732h(View view) {
            this.f44996a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            View view = this.f44996a;
            view.setVisibility(8);
            view.setRotationX(0.0f);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h0 implements com.airbnb.epoxy.c0 {
        public h0() {
        }

        @Override // com.airbnb.epoxy.c0
        public final void a(C3238o result) {
            kotlin.jvm.internal.l.g(result, "result");
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            listenNowEpoxyController.duplicateIds.clear();
            String unused = ListenNowEpoxyController.TAG;
            listenNowEpoxyController.mInflectionPtsLookupIds.size();
            p042bi.v.j0(listenNowEpoxyController.mInflectionPtsLookupIds, null, null, null, null, 63);
            listenNowEpoxyController.getDebouncedLookupInflectionPoints().invoke(listenNowEpoxyController.mInflectionPtsLookupIds);
            listenNowEpoxyController.getMUpcomingEventsLiveData().setValue(listenNowEpoxyController.mUpcomingLiveEvents);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3733i extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextView f44998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f44999b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f45000c;

        public C3733i(float f10, TextView textView, String str) {
            this.f44998a = textView;
            this.f44999b = str;
            this.f45000c = f10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            TextView textView = this.f44998a;
            textView.setText(this.f44999b);
            textView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            textView.setPivotX(textView.getWidth() / 2.0f);
            textView.setPivotY(this.f45000c / 2.0f);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i0 implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextureView f45001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y7.d f45002b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ U5.G f45003c;

        public i0(TextureView textureView, Y7.d dVar, U5.G g10) {
            this.f45001a = textureView;
            this.f45002b = dVar;
            this.f45003c = g10;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            if (this.f45001a.getSurfaceTextureListener() == this.f45002b) {
                this.f45003c.invoke(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3734j extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextView f45004a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f45005b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f45006c;

        public C3734j(float f10, TextView textView, String str) {
            this.f45004a = textView;
            this.f45005b = str;
            this.f45006c = f10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            TextView textView = this.f45004a;
            textView.setText(this.f45005b);
            textView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            textView.setPivotX(textView.getMeasuredWidth() / 2.0f);
            textView.setPivotY(this.f45006c / 2.0f);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j0 extends r1 {

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<AbstractC3235l.a, Unit> f45007W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<AbstractC3235l.a, Unit> f45008X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public final /* synthetic */ p308oi.q<AbstractC3245w<?>, AbstractC3235l.a, AbstractC3245w<?>, Unit> f45009Y;

        /* JADX WARN: Multi-variable type inference failed */
        public j0(p308oi.l<? super AbstractC3235l.a, Unit> lVar, p308oi.l<? super AbstractC3235l.a, Unit> lVar2, p308oi.q<? super AbstractC3245w<?>, ? super AbstractC3235l.a, ? super AbstractC3245w<?>, Unit> qVar) {
            this.f45007W = lVar;
            this.f45008X = lVar2;
            this.f45009Y = qVar;
        }

        @Override // com.airbnb.epoxy.D
        /* JADX INFO: renamed from: E */
        public final void u(AbstractC3243u abstractC3243u) {
            AbstractC3235l.a vh2 = (AbstractC3235l.a) abstractC3243u;
            kotlin.jvm.internal.l.g(vh2, "vh");
            this.f45007W.invoke(vh2);
        }

        @Override // com.airbnb.epoxy.D
        /* JADX INFO: renamed from: F */
        public final void v(AbstractC3243u abstractC3243u) {
            AbstractC3235l.a vh2 = (AbstractC3235l.a) abstractC3243u;
            kotlin.jvm.internal.l.g(vh2, "vh");
            this.f45008X.invoke(vh2);
        }

        @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: J */
        public final void h(AbstractC3235l.a holder, AbstractC3245w<?> abstractC3245w) {
            kotlin.jvm.internal.l.g(holder, "holder");
            super.h(holder, abstractC3245w);
            this.f45009Y.invoke(this, holder, abstractC3245w);
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final void u(Object obj) {
            AbstractC3235l.a vh2 = (AbstractC3235l.a) obj;
            kotlin.jvm.internal.l.g(vh2, "vh");
            this.f45007W.invoke(vh2);
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final void v(Object obj) {
            AbstractC3235l.a vh2 = (AbstractC3235l.a) obj;
            kotlin.jvm.internal.l.g(vh2, "vh");
            this.f45008X.invoke(vh2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3735k extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextView f45010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f45011b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f45012c;

        public C3735k(float f10, TextView textView, String str) {
            this.f45010a = textView;
            this.f45011b = f10;
            this.f45012c = str;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            TextView textView = this.f45010a;
            textView.setPivotY(this.f45011b);
            textView.setText(this.f45012c);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3736l extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextView f45013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f45014b;

        public C3736l(TextView textView, String str) {
            this.f45013a = textView;
            this.f45014b = str;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            TextView textView = this.f45013a;
            textView.setPivotY(0.0f);
            textView.setText(this.f45014b);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3737m implements com.airbnb.epoxy.b0<v1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f45015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f45016b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f45017c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Recommendation f45018d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f45019e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ S0 f45020f;

        public C3737m(MediaEntity mediaEntity, Recommendation recommendation, ListenNowEpoxyController listenNowEpoxyController, S0 s10) {
            this.f45017c = mediaEntity;
            this.f45018d = recommendation;
            this.f45019e = listenNowEpoxyController;
            this.f45020f = s10;
        }

        public final void a(Me me2) {
            String str;
            Integer num = this.f45015a;
            if (num != null) {
                me2.f70585b0.setVisibility((num.intValue() <= 1 || !((str = me2.f70593j0) == null || Gj.A.Q(str))) ? 0 : 8);
            }
            this.f45015a = null;
            this.f45016b = null;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, final int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Me me2 = viewDataBinding instanceof Me ? (Me) viewDataBinding : null;
            if (me2 != null) {
                me2.f70587d0.post(new S5.h(this, 2, me2));
                me2.f70585b0.post(new RunnableC3761k(this, 0, me2));
                ConstraintLayout constraintLayout = me2.f70586c0;
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                ListenNowEpoxyController listenNowEpoxyController = this.f45019e;
                layoutParams.height = listenNowEpoxyController.mCtx.getResources().getInteger(com.apple.android.music.R.integer.custom_match_parent);
                constraintLayout.setLayoutParams(layoutParams);
                final MediaEntity mediaEntity = this.f45017c;
                final S0 s10 = this.f45020f;
                constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.listennow.l
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        kotlin.jvm.internal.l.d(view);
                        s10.j(mediaEntity, view, i10, null);
                    }
                });
                constraintLayout.setOnLongClickListener(new X8.S(s10, mediaEntity, i10, 2));
                Recommendation recommendation = this.f45018d;
                N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, me2.f30564d, i10, "ShelfItem", recommendation.getId(), null, 96);
                N8.d impressionLogger = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.k(bVarC.a(), recommendation.getId());
                }
                me2.f30564d.setTag(com.apple.android.music.R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3738n extends p054c8.a {
        public C3738n() {
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            N8.d impressionLogger = listenNowEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.a(view);
            } else {
                listenNowEpoxyController.getMImpressionRecyclerViews().add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            kotlin.jvm.internal.l.g(view, "view");
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            N8.d impressionLogger = listenNowEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m(view);
            } else {
                listenNowEpoxyController.getMImpressionRecyclerViews().remove(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3739o implements com.airbnb.epoxy.b0<com.apple.android.music.O, AbstractC3235l.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Recommendation f45023b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f45024c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N8.c.b f45025d;

        public C3739o(Recommendation recommendation, int i10, N8.c.b bVar) {
            this.f45023b = recommendation;
            this.f45024c = i10;
            this.f45025d = bVar;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            AbstractC5801a2 abstractC5801a2 = viewDataBinding instanceof AbstractC5801a2 ? (AbstractC5801a2) viewDataBinding : null;
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            if (abstractC5801a2 != null) {
                abstractC5801a2.f71800b0.setOnClickListener(new D9.b(listenNowEpoxyController, 3));
                abstractC5801a2.f71801c0.setOnClickListener(new ViewOnClickListenerC3763m(listenNowEpoxyController, 0));
            }
            listenNowEpoxyController.logRecommendationImpression(this.f45023b, this.f45024c, this.f45025d);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3741q implements com.airbnb.epoxy.b0<K1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f45027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f45028b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Recommendation f45029c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f45030d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ S0 f45031e;

        public C3741q(MediaEntity mediaEntity, int i10, Recommendation recommendation, ListenNowEpoxyController listenNowEpoxyController, S0 s10) {
            this.f45027a = mediaEntity;
            this.f45028b = i10;
            this.f45029c = recommendation;
            this.f45030d = listenNowEpoxyController;
            this.f45031e = s10;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, final int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Tf tf2 = viewDataBinding instanceof Tf ? (Tf) viewDataBinding : null;
            if (tf2 != null) {
                final S0 s10 = this.f45031e;
                final MediaEntity mediaEntity = this.f45027a;
                tf2.f71202X.setOnClickListener(new ViewOnClickListenerC3764n(s10, mediaEntity, i10));
                tf2.f71204Z.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.listennow.o
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        kotlin.jvm.internal.l.d(view);
                        s10.g(mediaEntity, view, i10);
                    }
                });
                Recommendation recommendation = this.f45029c;
                N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, tf2.f30564d, this.f45028b, "EditorialHero", recommendation.getId(), null, 96);
                bVarC.f13245n = recommendation.getRecommendationId();
                N8.d impressionLogger = this.f45030d.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.k(bVarC.a(), recommendation.getId());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3742r implements com.airbnb.epoxy.i0<K1, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f45032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f45033b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Recommendation f45034c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f45035d;

        public C3742r(MediaEntity mediaEntity, ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation, int i10) {
            this.f45032a = mediaEntity;
            this.f45033b = listenNowEpoxyController;
            this.f45034c = recommendation;
            this.f45035d = i10;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            N8.d impressionLogger;
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            Tf tf2 = viewDataBinding instanceof Tf ? (Tf) viewDataBinding : null;
            if (tf2 != null) {
                String unused = ListenNowEpoxyController.TAG;
                MediaEntity mediaEntity = this.f45032a;
                mediaEntity.getTitle();
                mediaEntity.getId();
                ListenNowEpoxyController listenNowEpoxyController = this.f45033b;
                Recommendation recommendation = this.f45034c;
                if (i10 != 0) {
                    if (i10 == 1 && (impressionLogger = listenNowEpoxyController.getImpressionLogger()) != null) {
                        impressionLogger.i(mediaEntity, recommendation.getId());
                        return;
                    }
                    return;
                }
                N8.d impressionLogger2 = listenNowEpoxyController.getImpressionLogger();
                N8.c cVarD = impressionLogger2 != null ? impressionLogger2.d(mediaEntity, recommendation.getId()) : null;
                if (cVarD != null) {
                    cVarD.a();
                    return;
                }
                N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, tf2.f30564d, this.f45035d, "EditorialHero", recommendation.getId(), null, 96);
                bVarC.f13245n = recommendation.getRecommendationId();
                N8.d impressionLogger3 = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger3 != null) {
                    impressionLogger3.k(bVarC.a(), recommendation.getId());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3743s implements com.airbnb.epoxy.b0<C3610j0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ S0 f45036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ BaseCollectionItemView f45037b;

        public C3743s(S0 s10, BaseCollectionItemView baseCollectionItemView) {
            this.f45036a = s10;
            this.f45037b = baseCollectionItemView;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            AbstractC5908g7 abstractC5908g7 = viewDataBinding instanceof AbstractC5908g7 ? (AbstractC5908g7) viewDataBinding : null;
            if (abstractC5908g7 != null) {
                final BaseCollectionItemView baseCollectionItemView = this.f45037b;
                final S0 s10 = this.f45036a;
                abstractC5908g7.f72423X.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.listennow.p
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        s10.z(0, view, baseCollectionItemView);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3744t implements com.airbnb.epoxy.b0<C4193x0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ SocialProfile f45039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f45040c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ S0 f45041d;

        public C3744t(SocialProfile socialProfile, boolean z10, S0 s10) {
            this.f45039b = socialProfile;
            this.f45040c = z10;
            this.f45041d = s10;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            final SocialProfile socialProfile;
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            S8 s10 = viewDataBinding instanceof S8 ? (S8) viewDataBinding : null;
            if (s10 != null) {
                Context unused = ListenNowEpoxyController.this.mCtx;
                if (Xa.c.e() && (socialProfile = this.f45039b) != null) {
                    final S0 s11 = this.f45041d;
                    s10.f71091a0.setOnClickListener(new ViewOnClickListenerC3767q(s11, socialProfile, 0));
                    s10.f71092b0.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.listennow.r
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            kotlin.jvm.internal.l.d(view);
                            s11.A(socialProfile, view);
                        }
                    });
                }
                if (this.f45040c) {
                    ConstraintLayout constraintLayout = s10.f71088X;
                    constraintLayout.setTag(com.apple.android.music.R.id.original_height, Integer.valueOf(constraintLayout.getHeight()));
                    ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams.height = com.apple.android.music.utils.f1.d(s10.f30564d.getContext());
                    constraintLayout.setLayoutParams(layoutParams);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$u, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3745u implements com.airbnb.epoxy.b0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Recommendation f45043b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f45044c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N8.c.b f45045d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f45046e;

        public C3745u(Recommendation recommendation, int i10, N8.c.b bVar, p054c8.b bVar2) {
            this.f45043b = recommendation;
            this.f45044c = i10;
            this.f45045d = bVar;
            this.f45046e = bVar2;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                p054c8.b bVar = this.f45046e;
                bVar.c(absolutePeekCarousel2);
                bVar.a(absolutePeekCarousel2);
            }
            ListenNowEpoxyController.this.logRecommendationImpression(this.f45043b, this.f45044c, this.f45045d);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$v, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3746v implements com.airbnb.epoxy.g0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f45047a;

        public C3746v(p054c8.b bVar) {
            this.f45047a = bVar;
        }

        @Override // com.airbnb.epoxy.g0
        public final void d(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                this.f45047a.c(absolutePeekCarousel2);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$w, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3747w implements com.airbnb.epoxy.i0<p054c8.a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Recommendation f45049b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f45050c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N8.c.b f45051d;

        public C3747w(Recommendation recommendation, int i10, N8.c.b bVar) {
            this.f45049b = recommendation;
            this.f45050c = i10;
            this.f45051d = bVar;
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(AbstractC3245w abstractC3245w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            if (i10 == 0) {
                ListenNowEpoxyController.this.logRecommendationImpression(this.f45049b, this.f45050c, this.f45051d);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$x, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3748x extends M0 {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<ComponentRenderEvent> f45052f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f45053g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public final /* synthetic */ String f45054h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f45055i0;

        public C3748x(kotlin.jvm.internal.F<ComponentRenderEvent> f10, ListenNowEpoxyController listenNowEpoxyController, String str, MediaEntity mediaEntity) {
            this.f45052f0 = f10;
            this.f45053g0 = listenNowEpoxyController;
            this.f45054h0 = str;
            this.f45055i0 = mediaEntity;
        }

        /* JADX WARN: Type inference failed for: r9v4, types: [T, com.apple.android.music.figarometrics.events.ComponentRenderEvent] */
        @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: J */
        public final void h(AbstractC3235l.a holder, AbstractC3245w<?> abstractC3245w) {
            String str;
            String str2;
            String str3;
            kotlin.jvm.internal.l.g(holder, "holder");
            super.h(holder, abstractC3245w);
            ViewDataBinding viewDataBinding = holder.f37500a;
            kotlin.jvm.internal.l.d(viewDataBinding);
            boolean z10 = abstractC3245w instanceof M0;
            ListenNowEpoxyController listenNowEpoxyController = this.f45053g0;
            if (z10 && (viewDataBinding instanceof AbstractC6233zb)) {
                M0 m10 = (M0) abstractC3245w;
                String str4 = m10.f38097d0;
                if (str4 != null && str4.length() > 0 && this.f38096c0) {
                    AbstractC6233zb abstractC6233zb = (AbstractC6233zb) viewDataBinding;
                    D3 d10 = abstractC6233zb.f74066h0;
                    d10.f69756X.setText(m10.f38097d0);
                    View liveBadge = abstractC6233zb.f74062d0;
                    kotlin.jvm.internal.l.f(liveBadge, "liveBadge");
                    CustomTextView upcomingText = d10.f69756X;
                    kotlin.jvm.internal.l.f(upcomingText, "upcomingText");
                    listenNowEpoxyController.animateLiveBadgingTransition(liveBadge, upcomingText);
                } else if (m10.f38096c0 && (str3 = this.f38097d0) != null && str3.length() > 0) {
                    AbstractC6233zb abstractC6233zb2 = (AbstractC6233zb) viewDataBinding;
                    CustomTextView upcomingText2 = abstractC6233zb2.f74066h0.f69756X;
                    kotlin.jvm.internal.l.f(upcomingText2, "upcomingText");
                    View liveBadge2 = abstractC6233zb2.f74062d0;
                    kotlin.jvm.internal.l.f(liveBadge2, "liveBadge");
                    listenNowEpoxyController.animateLiveBadgingTransition(upcomingText2, liveBadge2);
                } else if (!m10.f38096c0 || this.f38096c0) {
                    String str5 = m10.f38097d0;
                    if (str5 == null || str5.length() <= 0 || !((str2 = this.f38097d0) == null || str2.length() == 0)) {
                        String str6 = m10.f38097d0;
                        if (str6 != null && (str = this.f38097d0) != null && !str6.equals(str)) {
                            CustomTextView upcomingText3 = ((AbstractC6233zb) viewDataBinding).f74066h0.f69756X;
                            kotlin.jvm.internal.l.f(upcomingText3, "upcomingText");
                            String str7 = m10.f38097d0;
                            kotlin.jvm.internal.l.f(str7, "upcomingTime(...)");
                            String str8 = this.f38097d0;
                            kotlin.jvm.internal.l.f(str8, "upcomingTime(...)");
                            listenNowEpoxyController.animateLiveBadgingUpdate(upcomingText3, str7, str8);
                        }
                    } else {
                        D3 d11 = ((AbstractC6233zb) viewDataBinding).f74066h0;
                        d11.f69756X.setText(m10.f38097d0);
                        CustomTextView upcomingText4 = d11.f69756X;
                        kotlin.jvm.internal.l.f(upcomingText4, "upcomingText");
                        listenNowEpoxyController.animateLiveBadgingExpiration(upcomingText4);
                    }
                } else {
                    View liveBadge3 = ((AbstractC6233zb) viewDataBinding).f74062d0;
                    kotlin.jvm.internal.l.f(liveBadge3, "liveBadge");
                    listenNowEpoxyController.animateLiveBadgingExpiration(liveBadge3);
                }
            } else {
                String unused = ListenNowEpoxyController.TAG;
                kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
                h3.b(C3748x.class).i();
                h3.b(abstractC3245w.getClass()).i();
                h3.b(viewDataBinding.getClass()).i();
                new Throwable().fillInStackTrace();
            }
            if (z10 && (viewDataBinding instanceof AbstractC6233zb)) {
                MediaEntity mediaEntity = this.f45055i0;
                String explanation = this.f45054h0;
                if (explanation == null) {
                    explanation = mediaEntity.getExplanation();
                }
                String str9 = explanation;
                String str10 = this.f38089V;
                String str11 = ((M0) abstractC3245w).f38089V;
                TextureView videoTexture = ((AbstractC6233zb) viewDataBinding).f74067i0;
                kotlin.jvm.internal.l.f(videoTexture, "videoTexture");
                if (listenNowEpoxyController.cardNeedsVideoPreparation(str10, str11, videoTexture, str9)) {
                    String unused2 = ListenNowEpoxyController.TAG;
                    this.f45052f0.f62969a = listenNowEpoxyController.prepareVideoForCard(this.f38089V, videoTexture, str9, mediaEntity.getId(), "PosterItem");
                }
            }
        }

        /* JADX WARN: Type inference failed for: r7v6, types: [T, com.apple.android.music.figarometrics.events.ComponentRenderEvent] */
        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public final void u(AbstractC3235l.a vh2) {
            kotlin.jvm.internal.l.g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f37500a;
            AbstractC6233zb abstractC6233zb = viewDataBinding instanceof AbstractC6233zb ? (AbstractC6233zb) viewDataBinding : null;
            if (abstractC6233zb != null) {
                String str = abstractC6233zb.f74074p0;
                TextureView videoTexture = abstractC6233zb.f74067i0;
                kotlin.jvm.internal.l.f(videoTexture, "videoTexture");
                String explanation = this.f45054h0;
                MediaEntity mediaEntity = this.f45055i0;
                if (explanation == null) {
                    explanation = mediaEntity.getExplanation();
                }
                this.f45052f0.f62969a = this.f45053g0.prepareVideoForCard(str, videoTexture, explanation, mediaEntity.getId(), "PosterItem");
            }
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public final void v(AbstractC3235l.a vh2) {
            kotlin.jvm.internal.l.g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f37500a;
            AbstractC6233zb abstractC6233zb = viewDataBinding instanceof AbstractC6233zb ? (AbstractC6233zb) viewDataBinding : null;
            if (abstractC6233zb != null) {
                TextureView videoTexture = abstractC6233zb.f74067i0;
                kotlin.jvm.internal.l.f(videoTexture, "videoTexture");
                this.f45053g0.cleanupVideoForCard(videoTexture, this.f45052f0.f62969a);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$y, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3749y implements com.airbnb.epoxy.b0<M0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f45056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f45057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f45058c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f45059d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Recommendation f45060e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f45061f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ EditorialVideo f45062g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ MutableLiveData<String[]> f45063h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ boolean f45064j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ S0 f45065k;
        public final /* synthetic */ androidx.lifecycle.K<String[]> l;

        public C3749y(MediaEntity mediaEntity, ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation, String str, EditorialVideo editorialVideo, MutableLiveData<String[]> mutableLiveData, boolean z10, S0 s10, androidx.lifecycle.K<String[]> k10) {
            this.f45058c = mediaEntity;
            this.f45059d = listenNowEpoxyController;
            this.f45060e = recommendation;
            this.f45061f = str;
            this.f45062g = editorialVideo;
            this.f45063h = mutableLiveData;
            this.f45064j = z10;
            this.f45065k = s10;
            this.l = k10;
        }

        public final void a(AbstractC6233zb abstractC6233zb) {
            int i10;
            Integer num = this.f45056a;
            if (num != null) {
                if (TextUtils.isEmpty(abstractC6233zb.f74075q0)) {
                    i10 = 3;
                } else {
                    i10 = num.intValue() == 1 ? 2 : 1;
                }
                abstractC6233zb.f74064f0.setMaxLines(i10);
            }
            Integer num2 = this.f45057b;
            if (num != null && num2 != null) {
                int iIntValue = num2.intValue() + num.intValue();
                CustomTextView customTextView = abstractC6233zb.f74058Z;
                if (iIntValue == 1) {
                    customTextView.setMaxLines(2);
                } else if (iIntValue != 2) {
                    customTextView.setVisibility(8);
                } else {
                    customTextView.setMaxLines(1);
                }
            }
            this.f45056a = null;
            this.f45057b = null;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, final int i10) {
            androidx.lifecycle.K<String[]> k10;
            final M0 m10 = (M0) abstractC3245w;
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            AbstractC6233zb abstractC6233zb = viewDataBinding instanceof AbstractC6233zb ? (AbstractC6233zb) viewDataBinding : null;
            if (abstractC6233zb != null) {
                abstractC6233zb.f74065g0.post(new RunnableC1473v(this, 2, abstractC6233zb));
                RunnableC1478w runnableC1478w = new RunnableC1478w(this, 5, abstractC6233zb);
                CustomTextView customTextView = abstractC6233zb.f74064f0;
                customTextView.post(runnableC1478w);
                final MediaEntity mediaEntity = this.f45058c;
                boolean z10 = mediaEntity instanceof Playlist;
                ListenNowEpoxyController listenNowEpoxyController = this.f45059d;
                customTextView.setContentDescription(z10 ? listenNowEpoxyController.getChinAccessibilitySubtitle((Playlist) mediaEntity) : mediaEntity.getSubtitle());
                final Bundle bundle = new Bundle();
                bundle.putBoolean("KEY_IS_LIVE_NOW", this.f45064j);
                final S0 s10 = this.f45065k;
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.listennow.s
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        String str;
                        view.setTag(R.id.metrics_target_type, ClickEvent.ClickTargetType.powerSwooshItem);
                        M0 m11 = m10;
                        String str2 = null;
                        view.setTag(R.id.metrics_location_heading, m11 != null ? m11.f38083H : null);
                        if (m11 != null && (str = m11.f38091X) != null) {
                            str2 = str;
                        } else if (m11 != null) {
                            str2 = m11.f38092Y;
                        }
                        view.setTag(R.id.metrics_location_description, str2);
                        s10.j(mediaEntity, view, i10, bundle);
                    }
                };
                ConstraintLayout constraintLayout = abstractC6233zb.f74057Y;
                constraintLayout.setOnClickListener(onClickListener);
                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.listennow.t
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        kotlin.jvm.internal.l.d(view);
                        return s10.q(mediaEntity, view, i10, null);
                    }
                });
                Recommendation recommendation = this.f45060e;
                N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, abstractC6233zb.f30564d, i10, "PosterItem", recommendation.getId(), null, 96);
                bVarC.f13242j = mediaEntity.getExplanation();
                bVarC.f13243k = this.f45061f;
                EditorialVideo editorialVideo = this.f45062g;
                bVarC.l = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                N8.d impressionLogger = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.k(bVarC.a(), recommendation.getId());
                }
                abstractC6233zb.f30564d.setTag(com.apple.android.music.R.id.metrics_position_index, Integer.valueOf(i10));
                if (mediaEntity.getPersistentId() != null) {
                    MutableLiveData<String[]> mutableLiveData = this.f45063h;
                    if (mutableLiveData.getValue() == null) {
                        abstractC6233zb.g0(listenNowEpoxyController.mViewLifecycleOwner);
                        androidx.lifecycle.C c10 = listenNowEpoxyController.mViewLifecycleOwner;
                        if (c10 != null && (k10 = this.l) != null) {
                            mutableLiveData.observe(c10, (androidx.lifecycle.K<? super String[]>) k10);
                        }
                        CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null, false);
                        if (collectionItemView != null) {
                            com.apple.android.music.common.N.INSTANCE.w(new DelegatingCollectionItemView(collectionItemView, mutableLiveData, false, 4, null));
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$z, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3750z implements com.airbnb.epoxy.h0<M0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f45066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Recommendation f45067b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f45068c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ListenNowEpoxyController f45069d;

        public C3750z(MediaEntity mediaEntity, Recommendation recommendation, String str, ListenNowEpoxyController listenNowEpoxyController) {
            this.f45066a = mediaEntity;
            this.f45067b = recommendation;
            this.f45068c = str;
            this.f45069d = listenNowEpoxyController;
        }

        @Override // com.airbnb.epoxy.h0
        public final void a(AbstractC3235l abstractC3235l, AbstractC3235l.a aVar, float f10, float f11, int i10, int i11) {
            ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
            AbstractC6233zb abstractC6233zb = viewDataBinding instanceof AbstractC6233zb ? (AbstractC6233zb) viewDataBinding : null;
            if (abstractC6233zb != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = abstractC6233zb.f74067i0.getSurfaceTextureListener();
                if (abstractC6233zb.f74074p0 == null || !(surfaceTextureListener instanceof Y7.d)) {
                    return;
                }
                if (f11 == 100.0f || f11 == 0.0f) {
                    String unused = ListenNowEpoxyController.TAG;
                    ((Y7.d) surfaceTextureListener).c();
                }
                MediaEntity mediaEntity = this.f45066a;
                Recommendation recommendation = this.f45067b;
                ListenNowEpoxyController listenNowEpoxyController = this.f45069d;
                String str = this.f45068c;
                if (f11 >= 60.0f && f10 >= 99.0f) {
                    Y7.d dVar = (Y7.d) surfaceTextureListener;
                    if (!dVar.c()) {
                        dVar.b();
                        N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, abstractC6233zb.f30564d, -1, "PosterItem", recommendation.getId(), null, 96);
                        bVarC.f13242j = mediaEntity.getExplanation();
                        bVarC.f13243k = str;
                        bVarC.l = true;
                        bVarC.f13244m = true;
                        N8.d impressionLogger = listenNowEpoxyController.getImpressionLogger();
                        if (impressionLogger != null) {
                            impressionLogger.k(bVarC.a(), recommendation.getId());
                            return;
                        }
                        return;
                    }
                }
                if (f11 < 60.0f || f10 < 99.0f) {
                    Y7.d dVar2 = (Y7.d) surfaceTextureListener;
                    if (dVar2.c()) {
                        dVar2.a();
                        N8.c.b bVarC2 = com.apple.android.music.metrics.c.c(mediaEntity, abstractC6233zb.f30564d, -1, "PosterItem", recommendation.getId(), null, 96);
                        bVarC2.f13242j = mediaEntity.getExplanation();
                        bVarC2.f13243k = str;
                        bVarC2.l = true;
                        bVarC2.f13244m = false;
                        N8.d impressionLogger2 = listenNowEpoxyController.getImpressionLogger();
                        if (impressionLogger2 != null) {
                            impressionLogger2.k(bVarC2.a(), recommendation.getId());
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ListenNowEpoxyController(Context mCtx, ListenNowViewModel mViewModel, p308oi.a<Unit> onShowLocationPicker, Xa.b mSocialBadging, androidx.lifecycle.C viewLifecycleOwner) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.l.g(mCtx, "mCtx");
        kotlin.jvm.internal.l.g(mViewModel, "mViewModel");
        kotlin.jvm.internal.l.g(onShowLocationPicker, "onShowLocationPicker");
        kotlin.jvm.internal.l.g(mSocialBadging, "mSocialBadging");
        kotlin.jvm.internal.l.g(viewLifecycleOwner, "viewLifecycleOwner");
        this.mCtx = mCtx;
        this.mViewModel = mViewModel;
        this.onShowLocationPicker = onShowLocationPicker;
        this.mSocialBadging = mSocialBadging;
        this.POWER_SWOOSH_ITEMS_ON_SCREEN = mCtx.getResources().getInteger(com.apple.android.music.R.integer.listen_now_power_swoosh_items_on_screen);
        this.STANDARD_SWOOSH_ITEMS_ON_SCREEN = mCtx.getResources().getInteger(com.apple.android.music.R.integer.listen_now_standard_swoosh_items_on_screen);
        this.endSpacing = mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.endMargin);
        this.itemSpacing = mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.dynamic_grid_item_spacing_gutter);
        this.peek = mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.dynamic_grid_peek);
        this.mViewLifecycleOwner = viewLifecycleOwner;
        this.mBindingComp = new W2();
        this.duplicateIds = new LinkedHashMap();
        this.mInflectionPtsLookupIds = new LinkedHashSet();
        this.debouncedLookupInflectionPoints = p020ai.l.b(new C3090d(viewLifecycleOwner, 1, this));
        this.countDownToLiveEvent = p020ai.l.b(new N0.g(viewLifecycleOwner, 2, this));
        this.mUpcomingLiveEvents = new TreeSet<>(new g0());
        this.mUpcomingEventsLiveData = p020ai.l.b(new androidx.work.impl.utils.n(viewLifecycleOwner, 2, this));
        this.mRecommendationsToRefresh = p020ai.l.b(new C0(2));
        this.mCompDisposable = p020ai.l.b(new Sa.F(2));
        this.mImpressionRecyclerViews = p020ai.l.b(new Sa.G(5));
        this.mSocialHelper = p020ai.l.b(new C1130i(3));
        this.mRemovedRecommendedFriendIds = p020ai.l.b(new I0(2));
        this.mRecyclerViewAttachStateChangeListener = new f0();
        this.mMotionMgrRegistry = new Y7.b();
        p054c8.c cVar = new p054c8.c();
        this.mEpoxyVisRegistry = cVar;
        this.mParentVisibilityTracker = new p054c8.b(cVar);
        viewLifecycleOwner.getLifecycle().a(new C3725a(viewLifecycleOwner, this));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ac  */
    private final N8.c.b addSectionHeader(Recommendation reco, S0 viewCtrl, String headerTitle, boolean includeBottomMargin) {
        boolean z10;
        String strC;
        SpannableString spannableString;
        boolean zBooleanValue;
        Relationship relationship;
        MediaEntity[] entities;
        Attributes attributes = reco.getAttributes();
        if (!kotlin.jvm.internal.l.c(attributes != null ? attributes.getKind() : null, Recommendation.AttributeKind.CONCERTS_FOR_YOU)) {
            Attributes attributes2 = reco.getAttributes();
            if (!kotlin.jvm.internal.l.c(attributes2 != null ? attributes2.getKind() : null, Recommendation.DisplayKind.MUSIC_CONCERTS_EMPTY_SHELF)) {
                Map<String, Relationship> relationships = reco.getRelationships();
                MediaEntity mediaEntity = (relationships == null || (relationship = relationships.get(Relationship.PRIMARY_CONTENT)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities);
                p020ai.t tVar = p223ka.d.f62653a;
                ka.d.a.a(this, this.mCtx, this.mBindingComp, reco, mediaEntity, viewCtrl, headerTitle, reco.hasSeeAll(), includeBottomMargin);
                return null;
            }
        }
        String str = headerTitle;
        p020ai.t tVar2 = p223ka.d.f62653a;
        Context ctx = this.mCtx;
        Boolean boolHasSeeAll = reco.hasSeeAll();
        F7.m mVar = new F7.m(this, 7);
        kotlin.jvm.internal.l.g(ctx, "ctx");
        kotlin.jvm.internal.l.g(viewCtrl, "viewCtrl");
        Attributes attributes3 = reco.getAttributes();
        int i10 = 0;
        if (kotlin.jvm.internal.l.c(attributes3 != null ? attributes3.getKind() : null, Recommendation.AttributeKind.CONCERTS_FOR_YOU)) {
            z10 = true;
        } else {
            Attributes attributes4 = reco.getAttributes();
            if (kotlin.jvm.internal.l.c(attributes4 != null ? attributes4.getKind() : null, Recommendation.DisplayKind.MUSIC_CONCERTS_EMPTY_SHELF)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (z10) {
            strC = p202ja.r.c();
            if (strC.length() <= 0) {
                strC = null;
            }
            Boolean bool = p202ja.r.f60914o;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                synchronized (p202ja.r.f60901a) {
                    Boolean bool2 = p202ja.r.f60914o;
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        Xj.c cVar = Nj.Y.f13596a;
                        Boolean bool3 = (Boolean) C1699g.d(Xj.b.f26480b, new C5138s(2, null));
                        boolean zBooleanValue2 = bool3.booleanValue();
                        p202ja.r.f60914o = bool3;
                        zBooleanValue = zBooleanValue2;
                    }
                }
            }
            if (zBooleanValue) {
                C4153i.f51285a.getClass();
                if (p235l2.a.a(ctx, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    i10 = com.apple.android.music.R.drawable.concerts_sectionheader_locationfill;
                } else {
                    p202ja.r.h(null, null);
                }
            } else {
                i10 = com.apple.android.music.R.drawable.ic_location_on;
            }
        } else {
            strC = null;
        }
        G0 g10 = new G0();
        g10.p("recommendation:" + reco.getId() + ":title");
        Boolean bool4 = Boolean.TRUE;
        if (kotlin.jvm.internal.l.c(boolHasSeeAll, bool4)) {
            spannableString = ka.d.a.j(ctx, str);
        } else {
            if (str == null) {
                str = " ";
            }
            spannableString = new SpannableString(str);
        }
        g10.t();
        g10.f38000y = !includeBottomMargin;
        g10.t();
        g10.l = spannableString;
        String subtitle = reco.getSubtitle();
        g10.t();
        g10.f37999x = subtitle;
        g10.t();
        g10.f37996L = strC;
        g10.t();
        g10.f37997M = i10;
        com.apple.android.music.search.fragments.viewpager.r rVar = kotlin.jvm.internal.l.c(boolHasSeeAll, bool4) ? new com.apple.android.music.search.fragments.viewpager.r(reco, viewCtrl, ctx) : null;
        g10.t();
        if (rVar == null) {
            g10.f37995H = null;
        } else {
            g10.f37995H = new q0(rVar);
        }
        p223ka.b bVar = new p223ka.b(boolHasSeeAll, reco, z10, mVar);
        g10.t();
        g10.f37998k = bVar;
        add(g10);
        return null;
    }

    public static /* synthetic */ N8.c.b addSectionHeader$default(ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation, S0 s10, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = recommendation.getTitle();
        }
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        return listenNowEpoxyController.addSectionHeader(recommendation, s10, str, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addSectionHeader$lambda$24(ListenNowEpoxyController listenNowEpoxyController) {
        listenNowEpoxyController.onShowLocationPicker.invoke();
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animateLiveBadgingExpiration(View expiredView) {
        expiredView.setVisibility(0);
        expiredView.setPivotX(expiredView.getWidth() / 2.0f);
        expiredView.setPivotY(expiredView.getHeight() / 2.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.SCALE_X;
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat((Property<?, Float>) property, expiredView.getScaleX(), 1.1f);
        Property property2 = View.SCALE_Y;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(expiredView, propertyValuesHolderOfFloat, PropertyValuesHolder.ofFloat((Property<?, Float>) property2, expiredView.getScaleY(), 1.1f));
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f));
        objectAnimatorOfPropertyValuesHolder.setDuration(750L);
        Unit unit = Unit.f62964a;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(expiredView, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) property2, 0.0f));
        objectAnimatorOfPropertyValuesHolder2.setInterpolator(new PathInterpolator(0.25f, 0.0f, 1.0f, 0.2f));
        objectAnimatorOfPropertyValuesHolder2.setDuration(250L);
        animatorSet.playSequentially(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder2);
        animatorSet.addListener(new C3729e(expiredView));
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animateLiveBadgingTransition(View appearingView, View hiddenView) {
        float dimension = this.mCtx.getResources().getDimension(com.apple.android.music.R.dimen.entitled_live_badge_height);
        if (!C5107c.b().equals(this.mCtx.getString(com.apple.android.music.R.string.setting_anim_standard))) {
            hiddenView.setVisibility(0);
            hiddenView.setPivotY(dimension);
            appearingView.setPivotY(0.0f);
            appearingView.setRotationX(-90.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.ROTATION_X;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(hiddenView, (Property<View, Float>) property, 0.0f, -90.0f);
            objectAnimatorOfFloat.setDuration(1000L);
            objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
            Unit unit = Unit.f62964a;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(appearingView, (Property<View, Float>) property, appearingView.getRotationX(), 0.0f);
            objectAnimatorOfFloat2.setStartDelay(250L);
            objectAnimatorOfFloat2.setDuration(1000L);
            objectAnimatorOfFloat2.setInterpolator(new BounceInterpolator());
            animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.addListener(new C3732h(hiddenView));
            animatorSet.start();
            return;
        }
        hiddenView.setVisibility(0);
        hiddenView.setPivotX(hiddenView.getWidth() / 2.0f);
        float f10 = dimension / 2;
        hiddenView.setPivotY(f10);
        appearingView.setVisibility(4);
        appearingView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        appearingView.setPivotX(appearingView.getMeasuredWidth() / 2.0f);
        appearingView.setPivotY(f10);
        AnimatorSet animatorSet2 = new AnimatorSet();
        Property property2 = View.SCALE_X;
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat((Property<?, Float>) property2, hiddenView.getScaleX(), 1.1f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(hiddenView, propertyValuesHolderOfFloat, PropertyValuesHolder.ofFloat((Property<?, Float>) property3, hiddenView.getScaleY(), 1.1f));
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f));
        objectAnimatorOfPropertyValuesHolder.setDuration(250L);
        objectAnimatorOfPropertyValuesHolder.addListener(new C3730f(hiddenView));
        Unit unit2 = Unit.f62964a;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(appearingView, PropertyValuesHolder.ofFloat((Property<?, Float>) property2, 1.1f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) property3, 1.1f, 1.0f));
        objectAnimatorOfPropertyValuesHolder2.setInterpolator(new OvershootInterpolator(4.0f));
        objectAnimatorOfPropertyValuesHolder2.setDuration(325L);
        objectAnimatorOfPropertyValuesHolder2.addListener(new C3731g(appearingView));
        animatorSet2.playSequentially(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder2);
        animatorSet2.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animateLiveBadgingUpdate(TextView updateView, String previousValue, String currentValue) {
        float dimension = this.mCtx.getResources().getDimension(com.apple.android.music.R.dimen.entitled_live_badge_height);
        if (!C5107c.b().equals(this.mCtx.getString(com.apple.android.music.R.string.setting_anim_standard))) {
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.ROTATION_X;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(updateView, (Property<TextView, Float>) property, 0.0f, -90.0f);
            objectAnimatorOfFloat.setDuration(1000L);
            objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
            objectAnimatorOfFloat.addListener(new C3735k(dimension, updateView, previousValue));
            Unit unit = Unit.f62964a;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(updateView, (Property<TextView, Float>) property, -90.0f, 0.0f);
            objectAnimatorOfFloat2.setStartDelay(250L);
            objectAnimatorOfFloat2.setDuration(1000L);
            objectAnimatorOfFloat2.setInterpolator(new BounceInterpolator());
            objectAnimatorOfFloat2.addListener(new C3736l(updateView, currentValue));
            animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.start();
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        Property property2 = View.SCALE_X;
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat((Property<?, Float>) property2, updateView.getScaleX(), 1.1f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(updateView, propertyValuesHolderOfFloat, PropertyValuesHolder.ofFloat((Property<?, Float>) property3, updateView.getScaleY(), 1.1f));
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f));
        objectAnimatorOfPropertyValuesHolder.setDuration(250L);
        objectAnimatorOfPropertyValuesHolder.addListener(new C3733i(dimension, updateView, previousValue));
        Unit unit2 = Unit.f62964a;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(updateView, PropertyValuesHolder.ofFloat((Property<?, Float>) property2, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) property3, 1.0f));
        objectAnimatorOfPropertyValuesHolder2.setInterpolator(new OvershootInterpolator(4.0f));
        objectAnimatorOfPropertyValuesHolder2.setDuration(325L);
        objectAnimatorOfPropertyValuesHolder2.addListener(new C3734j(dimension, updateView, currentValue));
        animatorSet2.playSequentially(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder2);
        animatorSet2.start();
    }

    private final void buildCircleCoverShelf(final Recommendation reco, final int index, S0 viewCtrl) {
        Relationship relationship;
        MediaEntity[] entities;
        v1 v1Var;
        final N8.c.b bVarAddSectionHeader$default = addSectionHeader$default(this, reco, viewCtrl, null, false, 12, null);
        Map<String, Relationship> relationships = reco.getRelationships();
        if (relationships == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) {
            return;
        }
        C3738n c3738n = new C3738n();
        c3738n.p("recommendation:" + reco.getId() + ":carousel");
        c3738n.G((float) this.mCtx.getResources().getInteger(com.apple.android.music.R.integer.grid_c_column_count));
        c3738n.L(this.peek);
        c3738n.K(new Carousel.b(this.endSpacing, this.mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.standard_swoosh_margin_top), this.endSpacing, this.mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.listen_now_standard_swoosh_margin_bottom), this.itemSpacing));
        c3738n.E(reco.getId());
        p054c8.c registry = this.mEpoxyVisRegistry;
        kotlin.jvm.internal.l.g(registry, "registry");
        final p054c8.b bVar = new p054c8.b(registry);
        bVar.f37431k = 20;
        c3738n.H(new com.airbnb.epoxy.b0() { // from class: com.apple.android.music.listennow.d
            @Override // com.airbnb.epoxy.b0
            public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
                ListenNowEpoxyController listenNowEpoxyController = this.f45219a;
                Recommendation recommendation = reco;
                p054c8.b bVar2 = bVar;
                ListenNowEpoxyController.buildCircleCoverShelf$lambda$87$lambda$84$lambda$73(listenNowEpoxyController, recommendation, index, bVarAddSectionHeader$default, bVar2, (p054c8.a) abstractC3245w, (AbsolutePeekCarousel) obj, i10);
            }
        });
        c3738n.I(new C1323t(bVar, 4));
        c3738n.J(new com.airbnb.epoxy.i0() { // from class: com.apple.android.music.listennow.e
            @Override // com.airbnb.epoxy.i0
            public final void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
                ListenNowEpoxyController.buildCircleCoverShelf$lambda$87$lambda$84$lambda$76(this.f45224a, reco, index, bVarAddSectionHeader$default, (p054c8.a) abstractC3245w, (AbsolutePeekCarousel) obj, i10);
            }
        });
        reco.getId();
        reco.getTitle();
        ArrayList arrayList = new ArrayList();
        for (MediaEntity mediaEntity : entities) {
            if (mediaEntity.getAttributes() != null) {
                v1Var = new v1();
                v1Var.p("recommendation:" + reco.getId() + ":relationship:" + mediaEntity.getId());
                String title = mediaEntity.getTitle();
                v1Var.t();
                v1Var.f51511Q = title;
                boolean zIsExplicit = mediaEntity.isExplicit();
                v1Var.t();
                v1Var.f51517Y = zIsExplicit;
                boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity);
                v1Var.t();
                v1Var.f51518Z = zG;
                String imageUrl = mediaEntity.getImageUrl();
                v1Var.t();
                v1Var.f51525y = imageUrl;
                String artworkBGColor = mediaEntity.getArtworkBGColor();
                v1Var.t();
                v1Var.f51508H = artworkBGColor;
                Integer numValueOf = Integer.valueOf(mediaEntity.getContentType());
                v1Var.t();
                v1Var.f51514V = numValueOf;
                EnumC3607i0 enumC3607i0 = mediaEntity.getContentType() == 6 ? EnumC3607i0.CIRCLE : EnumC3607i0.SQUARE;
                v1Var.t();
                v1Var.f51510M = enumC3607i0;
                float imageAspectRatio = mediaEntity.getImageAspectRatio();
                v1Var.t();
                v1Var.f51515W = imageAspectRatio;
                C3737m c3737m = new C3737m(mediaEntity, reco, this, viewCtrl);
                v1Var.t();
                v1Var.f51523k = c3737m;
                G8.w wVar = new G8.w(this, 5);
                v1Var.t();
                v1Var.l = wVar;
                T0 t9 = new T0(mediaEntity, this, reco);
                v1Var.t();
                v1Var.f51524x = t9;
            } else {
                v1Var = null;
            }
            if (v1Var != null) {
                arrayList.add(v1Var);
            }
        }
        c3738n.F(arrayList);
        add(c3738n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildCircleCoverShelf$lambda$87$lambda$84$lambda$73(ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation, int i10, N8.c.b bVar, com.airbnb.epoxy.M m10, p054c8.a aVar, AbsolutePeekCarousel absolutePeekCarousel, int i11) {
        if (absolutePeekCarousel != null) {
            m10.c(absolutePeekCarousel);
            m10.a(absolutePeekCarousel);
        }
        listenNowEpoxyController.logRecommendationImpression(recommendation, i10, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildCircleCoverShelf$lambda$87$lambda$84$lambda$75(com.airbnb.epoxy.M m10, p054c8.a aVar, AbsolutePeekCarousel absolutePeekCarousel) {
        if (absolutePeekCarousel != null) {
            m10.c(absolutePeekCarousel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildCircleCoverShelf$lambda$87$lambda$84$lambda$76(ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation, int i10, N8.c.b bVar, p054c8.a aVar, AbsolutePeekCarousel absolutePeekCarousel, int i11) {
        if (i11 == 0) {
            listenNowEpoxyController.logRecommendationImpression(recommendation, i10, bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildCircleCoverShelf$lambda$87$lambda$84$lambda$83$lambda$82$lambda$79(ListenNowEpoxyController listenNowEpoxyController, v1 v1Var, AbstractC3235l.a aVar) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        Me me2 = viewDataBinding instanceof Me ? (Me) viewDataBinding : null;
        if (me2 != null) {
            me2.f70586c0.getLayoutParams().height = listenNowEpoxyController.mCtx.getResources().getInteger(com.apple.android.music.R.integer.custom_wrap_content);
            me2.f70585b0.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildCircleCoverShelf$lambda$87$lambda$84$lambda$83$lambda$82$lambda$81(MediaEntity mediaEntity, ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation, v1 v1Var, AbstractC3235l.a aVar, int i10) {
        N8.d dVar;
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        Me me2 = viewDataBinding instanceof Me ? (Me) viewDataBinding : null;
        if (me2 != null) {
            mediaEntity.getTitle();
            mediaEntity.getId();
            if (i10 != 5) {
                if (i10 == 6 && (dVar = listenNowEpoxyController.impressionLogger) != null) {
                    dVar.i(mediaEntity, recommendation.getId());
                    return;
                }
                return;
            }
            N8.d dVar2 = listenNowEpoxyController.impressionLogger;
            N8.c cVarD = dVar2 != null ? dVar2.d(mediaEntity, recommendation.getId()) : null;
            if (cVarD != null) {
                cVarD.a();
                return;
            }
            Object tag = me2.f30564d.getTag(com.apple.android.music.R.id.metrics_position_index);
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            N8.c.b bVarC = com.apple.android.music.metrics.c.c(mediaEntity, me2.f30564d, num != null ? num.intValue() : -1, "ShelfItem", recommendation.getId(), null, 96);
            N8.d dVar3 = listenNowEpoxyController.impressionLogger;
            if (dVar3 != null) {
                dVar3.k(bVarC.a(), recommendation.getId());
            }
        }
    }

    private final void buildConcertTooltip(Recommendation reco, boolean hasLocationSet, int index, N8.c.b seeAllImpression) {
        float dimensionPixelSize = this.mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.endMargin);
        C3727c concertTooltipConfig = getConcertTooltipConfig(reco);
        if (concertTooltipConfig == null) {
            return;
        }
        com.apple.android.music.O o10 = new com.apple.android.music.O();
        o10.p("concert_tooltip_item");
        o10.t();
        o10.f38133y = concertTooltipConfig.f44986b;
        o10.t();
        o10.f38127H = concertTooltipConfig.f44987c;
        o10.t();
        o10.f38128L = concertTooltipConfig.f44988d;
        Integer numValueOf = Integer.valueOf(this.mCtx.getColor(com.apple.android.music.R.color.secondary_label_color));
        o10.t();
        o10.f38132x = numValueOf;
        o10.t();
        o10.f38129M = !hasLocationSet;
        int i10 = hasLocationSet ? 0 : com.apple.android.music.R.drawable.ic_concerts_music_note_ticket;
        o10.t();
        o10.f38130Q = i10;
        o10.t();
        o10.l = dimensionPixelSize;
        C3739o c3739o = new C3739o(reco, index, seeAllImpression);
        o10.t();
        o10.f38131k = c3739o;
        add(o10);
    }

    private final void buildFriendsUpsell(Recommendation reco, int index, S0 viewCtrl) {
        Relationship relationship;
        MediaEntity[] entities;
        if (((Boolean) p202ja.T0.e().d(p202ja.T0.f60561d, Boolean.FALSE)).booleanValue()) {
            return;
        }
        viewCtrl.l(new C3740p());
        Map<String, Relationship> relationships = reco.getRelationships();
        if (relationships == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) {
            return;
        }
        reco.getId();
        reco.getTitle();
        MediaEntity mediaEntity = (MediaEntity) p042bi.n.S(entities);
        if (mediaEntity == null || mediaEntity.getAttributes() == null) {
            return;
        }
        K1 k10 = new K1();
        k10.p("recommendation:" + reco.getId() + ":relationship:" + mediaEntity.getId());
        String imageUrl = mediaEntity.getImageUrl();
        k10.t();
        k10.f38053x = imageUrl;
        String title = mediaEntity.getTitle();
        k10.t();
        k10.f38054y = title;
        String subtitle = mediaEntity.getSubtitle();
        k10.t();
        k10.f38049H = subtitle;
        String action = mediaEntity.getAction();
        k10.t();
        k10.f38050L = action;
        Integer numValueOf = Integer.valueOf(mediaEntity.getContentType());
        k10.t();
        k10.f38051M = numValueOf;
        C3741q c3741q = new C3741q(mediaEntity, index, reco, this, viewCtrl);
        k10.t();
        k10.f38052k = c3741q;
        C3742r c3742r = new C3742r(mediaEntity, this, reco, index);
        k10.t();
        k10.l = c3742r;
        add(k10);
    }

    private final void buildInContentConcertTooltip(Recommendation reco, int index, S0 viewCtrl, p200j8.B concertLocationSnapshot) {
        boolean zBooleanValue;
        if (p200j8.w.c()) {
            boolean z10 = concertLocationSnapshot != null;
            Boolean bool = p202ja.r.f60916q;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                synchronized (p202ja.r.f60901a) {
                    Boolean bool2 = p202ja.r.f60916q;
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        Xj.c cVar = Nj.Y.f13596a;
                        Boolean bool3 = (Boolean) C1699g.d(Xj.b.f26480b, new C5140t(2, null));
                        boolean zBooleanValue2 = bool3.booleanValue();
                        p202ja.r.f60916q = bool3;
                        zBooleanValue = zBooleanValue2;
                    }
                }
            }
            if (z10 || !zBooleanValue) {
                buildConcertTooltip(reco, z10, index, addSectionHeader$default(this, reco, viewCtrl, null, false, 12, null));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$22$lambda$17(boolean z10, C4193x0 c4193x0, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f37500a;
        S8 s10 = viewDataBinding instanceof S8 ? (S8) viewDataBinding : null;
        if (s10 == null || !z10) {
            return;
        }
        ConstraintLayout headerPageCListenNowContainer = s10.f71088X;
        headerPageCListenNowContainer.setTag(com.apple.android.music.R.id.original_height, Integer.valueOf(headerPageCListenNowContainer.getHeight()));
        kotlin.jvm.internal.l.f(headerPageCListenNowContainer, "headerPageCListenNowContainer");
        ViewGroup.LayoutParams layoutParams = headerPageCListenNowContainer.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = com.apple.android.music.utils.f1.d(s10.f30564d.getContext());
        headerPageCListenNowContainer.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$22$lambda$21(boolean z10, C4193x0 c4193x0, AbstractC3235l.a aVar) {
        ViewDataBinding viewDataBinding = aVar.f37500a;
        S8 s10 = viewDataBinding instanceof S8 ? (S8) viewDataBinding : null;
        if (s10 == null || !z10) {
            return;
        }
        ConstraintLayout headerPageCListenNowContainer = s10.f71088X;
        Object tag = headerPageCListenNowContainer.getTag(com.apple.android.music.R.id.original_height);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        if (num != null) {
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.f(headerPageCListenNowContainer, "headerPageCListenNowContainer");
            ViewGroup.LayoutParams layoutParams = headerPageCListenNowContainer.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = iIntValue;
            headerPageCListenNowContainer.setLayoutParams(layoutParams);
        }
    }

    /* JADX WARN: Code duplicated, block: B:162:0x0851  */
    /* JADX WARN: Code duplicated, block: B:163:0x085a  */
    /* JADX WARN: Code duplicated, block: B:165:0x085d  */
    /* JADX WARN: Code duplicated, block: B:169:0x0868 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x086a  */
    /* JADX WARN: Code duplicated, block: B:171:0x086f  */
    /* JADX WARN: Code duplicated, block: B:173:0x0874 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:175:0x087b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:176:0x087d  */
    /* JADX WARN: Code duplicated, block: B:178:0x0887 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:180:0x088e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:181:0x0890  */
    /* JADX WARN: Code duplicated, block: B:183:0x089a  */
    /* JADX WARN: Code duplicated, block: B:185:0x08a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:187:0x08b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x08b3  */
    /* JADX WARN: Code duplicated, block: B:192:0x08c3  */
    /* JADX WARN: Code duplicated, block: B:194:0x08d3  */
    /* JADX WARN: Code duplicated, block: B:200:0x08ee  */
    /* JADX WARN: Code duplicated, block: B:202:0x08f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:21:0x017c  */
    /* JADX WARN: Code duplicated, block: B:223:0x0936 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:224:0x0938  */
    /* JADX WARN: Code duplicated, block: B:226:0x094c  */
    /* JADX WARN: Code duplicated, block: B:228:0x0952 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:229:0x0954  */
    /* JADX WARN: Code duplicated, block: B:230:0x095d  */
    /* JADX WARN: Code duplicated, block: B:232:0x0962  */
    /* JADX WARN: Code duplicated, block: B:234:0x0971  */
    /* JADX WARN: Code duplicated, block: B:236:0x0977 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:237:0x0979  */
    /* JADX WARN: Code duplicated, block: B:238:0x0982  */
    /* JADX WARN: Code duplicated, block: B:241:0x0987  */
    /* JADX WARN: Code duplicated, block: B:246:0x0992  */
    /* JADX WARN: Code duplicated, block: B:248:0x09a0  */
    /* JADX WARN: Code duplicated, block: B:251:0x09bc  */
    /* JADX WARN: Code duplicated, block: B:252:0x09c4  */
    /* JADX WARN: Code duplicated, block: B:255:0x09cc  */
    /* JADX WARN: Code duplicated, block: B:256:0x09d4  */
    /* JADX WARN: Code duplicated, block: B:258:0x09da  */
    /* JADX WARN: Code duplicated, block: B:260:0x09e5  */
    /* JADX WARN: Code duplicated, block: B:263:0x0a2e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:264:0x0a30  */
    /* JADX WARN: Code duplicated, block: B:265:0x0a35  */
    /* JADX WARN: Code duplicated, block: B:269:0x0a57  */
    /* JADX WARN: Code duplicated, block: B:271:0x0a5a  */
    /* JADX WARN: Code duplicated, block: B:272:0x0a64  */
    /* JADX WARN: Code duplicated, block: B:275:0x0a6c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:277:0x0a73  */
    /* JADX WARN: Code duplicated, block: B:280:0x0a85  */
    /* JADX WARN: Code duplicated, block: B:281:0x0a8c  */
    /* JADX WARN: Code duplicated, block: B:284:0x0b03  */
    /* JADX WARN: Code duplicated, block: B:292:0x0b06 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    private final boolean buildPowerSwoosh(Recommendation reco, Map<String, ? extends List<C4175t0<String, SocialProfile>>> badgingMap, Map<String, InflectionPoints> idToInflectionPtsMap, int index, S0 viewCtrl, boolean isMediaLibReady, boolean isMotionEnabled) {
        Relationship relationship;
        MediaEntity[] entities;
        int i10;
        boolean z10;
        boolean z11;
        String editorialArtworkImageUrl;
        EditorialVideo editorialVideo;
        String editorialArtworkBGColor;
        String[] editorialArtworkTextGradient$default;
        Integer numValueOf;
        Gradient editorialArtworkGradient$default;
        Pair pair;
        String color;
        boolean z12;
        Gradient editorialArtworkGradient;
        String editorialArtworkBGColor2;
        boolean z13;
        String title;
        String powerSwooshSubtitle;
        String description;
        String explanation;
        W2 w10;
        Integer numValueOf2;
        String hlsVideoUrl;
        String strQ0;
        String str;
        boolean zHasGradient;
        String str2;
        Object obj;
        C3748x c3748x;
        String editorialArtworkImageUrl2;
        String str3;
        List<p020ai.u<String, String, String>> list;
        String str4;
        String editorialArtworkBGColor3;
        float f10;
        float fPow;
        float fPow2;
        float fPow3;
        float f11;
        float f12;
        float f13;
        p020ai.u uVar;
        com.apple.android.music.utils.F.a aVar;
        boolean zHasExplanations = hasExplanations(reco);
        N8.c.b bVarAddSectionHeader$default = addSectionHeader$default(this, reco, viewCtrl, null, true, 4, null);
        ListenNowEpoxyController listenNowEpoxyController = this;
        Map<String, Relationship> relationships = reco.getRelationships();
        if (relationships == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) {
            return false;
        }
        F f14 = listenNowEpoxyController.new F();
        String str5 = "recommendation:";
        f14.p("recommendation:" + reco.getId() + ":carousel");
        f14.G((float) listenNowEpoxyController.POWER_SWOOSH_ITEMS_ON_SCREEN);
        int i11 = (listenNowEpoxyController.mCtx.getResources().getDisplayMetrics().widthPixels - listenNowEpoxyController.endSpacing) - listenNowEpoxyController.peek;
        int i12 = listenNowEpoxyController.STANDARD_SWOOSH_ITEMS_ON_SCREEN;
        int iB = p347qi.a.b((i11 - (listenNowEpoxyController.itemSpacing * i12)) / i12);
        TypedValue typedValue = new TypedValue();
        listenNowEpoxyController.mCtx.getResources().getValue(com.apple.android.music.R.dimen.power_swoosh_peek_standard_items, typedValue, true);
        float f15 = typedValue.getFloat();
        TypedValue typedValue2 = new TypedValue();
        listenNowEpoxyController.mCtx.getResources().getValue(com.apple.android.music.R.dimen.power_swoosh_peek_item_spacings, typedValue2, true);
        f14.L(p347qi.a.b((listenNowEpoxyController.itemSpacing * typedValue2.getFloat()) + (iB * f15) + listenNowEpoxyController.peek));
        f14.K(new Carousel.b(listenNowEpoxyController.endSpacing, listenNowEpoxyController.mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.power_swoosh_margin_top), listenNowEpoxyController.endSpacing, listenNowEpoxyController.mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.power_swoosh_margin_bottom), listenNowEpoxyController.itemSpacing));
        f14.E(reco.getId());
        p054c8.c registry = listenNowEpoxyController.mEpoxyVisRegistry;
        kotlin.jvm.internal.l.g(registry, "registry");
        p054c8.b bVar = new p054c8.b(registry);
        bVar.f37431k = 20;
        f14.H(listenNowEpoxyController.new C3745u(reco, index, bVarAddSectionHeader$default, bVar));
        f14.I(new C3746v(bVar));
        f14.J(listenNowEpoxyController.new C3747w(reco, index, bVarAddSectionHeader$default));
        reco.getId();
        reco.getTitle();
        ArrayList arrayList = new ArrayList();
        int length = entities.length;
        int i13 = 0;
        boolean z14 = false;
        while (i13 < length) {
            MediaEntity mediaEntity = entities[i13];
            List<p020ai.u<String, String, String>> listB = listenNowEpoxyController.mSocialBadging.b(mediaEntity, badgingMap);
            Pair<Boolean, String> pairCheckForLiveEvent = listenNowEpoxyController.checkForLiveEvent(mediaEntity, idToInflectionPtsMap);
            Boolean first = pairCheckForLiveEvent.getFirst();
            MediaEntity[] mediaEntityArr = entities;
            boolean zBooleanValue = first.booleanValue();
            String second = pairCheckForLiveEvent.getSecond();
            kotlin.jvm.internal.F f16 = new kotlin.jvm.internal.F();
            F f17 = f14;
            EditorialCard editorialCard = mediaEntity.getEditorialCard();
            ArrayList arrayList2 = arrayList;
            EditorialVideo.Flavor flavor = EditorialVideo.Flavor.TALL_3x4;
            if (mediaEntity.hasEditorialVideo(flavor)) {
                i10 = length;
            } else {
                i10 = length;
                if (!mediaEntity.hasEditorialArtwork(flavor.getFallbackArt())) {
                    z10 = false;
                }
                if (editorialCard == null || z10) {
                    i13 = i13;
                    String str6 = str5;
                    z11 = zHasExplanations;
                    if (editorialCard != null) {
                        editorialArtworkImageUrl = editorialCard.getEditorialArtworkImageUrl(flavor.getFallbackArt());
                    } else {
                        editorialArtworkImageUrl = null;
                    }
                    if (editorialCard == null && (editorialVideo = editorialCard.getEditorialVideo(flavor)) != null) {
                        editorialVideo = editorialVideo;
                    } else if (editorialArtworkImageUrl == null) {
                        EditorialVideo editorialVideo2 = mediaEntity.getEditorialVideo(flavor);
                        editorialVideo = editorialVideo2;
                    } else {
                        editorialVideo = null;
                    }
                    if (!isMotionEnabled && editorialVideo != null) {
                        editorialArtworkImageUrl = editorialVideo.getPreviewFrameImageUrl();
                    } else if (editorialArtworkImageUrl == null) {
                        editorialArtworkImageUrl = mediaEntity.getEditorialArtworkImageUrl(flavor.getFallbackArt(), false);
                    }
                    if (!isMotionEnabled && editorialVideo != null) {
                        editorialArtworkBGColor = editorialVideo.getPreviewFrameArtworkBGColor();
                    } else if (editorialCard != null || (editorialArtworkBGColor = editorialCard.getEditorialArtworkBGColor(flavor.getFallbackArt())) == null) {
                        editorialArtworkBGColor = mediaEntity.getEditorialArtworkBGColor(flavor.getFallbackArt(), false);
                    }
                    if (!isMotionEnabled && editorialVideo != null) {
                        editorialArtworkTextGradient$default = editorialVideo.getPreviewFrameTextGradient();
                    } else if (editorialCard != null || (editorialArtworkTextGradient$default = editorialCard.getEditorialArtworkTextGradient(flavor.getFallbackArt())) == null) {
                        editorialArtworkTextGradient$default = MediaEntity.getEditorialArtworkTextGradient$default(mediaEntity, flavor.getFallbackArt(), false, 2, null);
                    }
                    if (editorialArtworkTextGradient$default != null || (str2 = (String) p042bi.n.S(editorialArtworkTextGradient$default)) == null) {
                        numValueOf = null;
                    } else {
                        com.apple.android.music.utils.F.f51085a.getClass();
                        numValueOf = Integer.valueOf(com.apple.android.music.utils.F.h(str2) ? -16777216 : -1);
                    }
                    if (isMotionEnabled || editorialVideo == null) {
                        if (editorialCard != null) {
                            Boolean boolValueOf = Boolean.valueOf(editorialCard.hasGradient());
                            editorialArtworkGradient = editorialCard.getEditorialArtworkGradient(flavor.getFallbackArt());
                            if (editorialArtworkGradient != null || (editorialArtworkBGColor2 = editorialArtworkGradient.getColor()) == null) {
                                if (numValueOf != null) {
                                    editorialArtworkBGColor2 = editorialCard.getEditorialArtworkBGColor(flavor.getFallbackArt());
                                } else {
                                    editorialArtworkBGColor2 = null;
                                }
                            }
                            pair = new Pair(boolValueOf, editorialArtworkBGColor2);
                        } else {
                            f16 = f16;
                            editorialArtworkGradient$default = MediaEntity.getEditorialArtworkGradient$default(mediaEntity, flavor.getFallbackArt(), false, 2, null);
                            if (editorialArtworkGradient$default != null) {
                                color = editorialArtworkGradient$default.getColor();
                                if (color == null) {
                                    if (numValueOf != null) {
                                        color = MediaEntity.getEditorialArtworkBGColor$default(mediaEntity, flavor.getFallbackArt(), false, 2, null);
                                    } else {
                                        color = null;
                                    }
                                }
                                if (color != null || Gj.A.Q(color)) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                pair = new Pair(Boolean.valueOf(!z12), color);
                            } else {
                                pair = new Pair(Boolean.TRUE, null);
                            }
                        }
                        boolean zBooleanValue2 = ((Boolean) pair.component1()).booleanValue();
                        String str7 = (String) pair.component2();
                        z13 = mediaEntity instanceof Playlist;
                        if (z13) {
                            title = listenNowEpoxyController.getChinTitle((Playlist) mediaEntity);
                        } else {
                            title = mediaEntity.getTitle();
                        }
                        if (z13) {
                            powerSwooshSubtitle = listenNowEpoxyController.getChinSubtitle((Playlist) mediaEntity);
                        } else {
                            powerSwooshSubtitle = listenNowEpoxyController.getPowerSwooshSubtitle(mediaEntity);
                        }
                        if (z13) {
                            description = listenNowEpoxyController.getChinDescription((Playlist) mediaEntity);
                        } else {
                            description = mediaEntity.getDescription();
                        }
                        String str8 = editorialArtworkBGColor;
                        String str9 = powerSwooshSubtitle;
                        String str10 = title;
                        EditorialVideo editorialVideo3 = editorialVideo;
                        String str11 = editorialArtworkImageUrl;
                        B b10 = new B(f16, listenNowEpoxyController, str10, str9, mediaEntity);
                        b10.p(str6 + reco.getId() + ":relationship:" + mediaEntity.getId());
                        b10.t();
                        b10.f38117Y = z11;
                        explanation = mediaEntity.getExplanation();
                        if (explanation == null) {
                            if (editorialCard != null) {
                                explanation = editorialCard.getExplanation();
                            } else {
                                explanation = null;
                            }
                        }
                        b10.t();
                        b10.f38126y = explanation;
                        b10.t();
                        b10.f38109L = str8;
                        Integer numValueOf3 = Integer.valueOf(mediaEntity.getContentType());
                        b10.t();
                        b10.f38116X = numValueOf3;
                        b10.t();
                        b10.f38108H = str11;
                        w10 = androidx.databinding.g.f30585b;
                        if (w10 == null) {
                            w10 = null;
                        }
                        if (w10 != null) {
                            numValueOf2 = Integer.valueOf(W2.O(mediaEntity, true));
                        } else {
                            numValueOf2 = null;
                        }
                        b10.t();
                        b10.f38121c0 = numValueOf2;
                        if (isMotionEnabled || editorialVideo3 == null) {
                            hlsVideoUrl = null;
                        } else {
                            hlsVideoUrl = editorialVideo3.getVideo();
                        }
                        b10.t();
                        b10.f38110M = hlsVideoUrl;
                        b10.t();
                        b10.f38111Q = str10;
                        b10.t();
                        b10.f38112T = str9;
                        if (description != null) {
                            strQ0 = Gj.B.q0(200, description);
                        } else {
                            strQ0 = null;
                        }
                        b10.t();
                        b10.f38113U = strQ0;
                        boolean zIsExplicit = mediaEntity.isExplicit();
                        b10.t();
                        b10.f38114V = zIsExplicit;
                        b10.t();
                        b10.f38115W = numValueOf;
                        b10.t();
                        b10.f38118Z = zBooleanValue2;
                        b10.t();
                        b10.f38119a0 = str7;
                        b10.t();
                        b10.f38120b0 = first;
                        b10.t();
                        b10.f38122d0 = second;
                        b10.t();
                        b10.f38123e0 = listB;
                        B b11 = b10;
                        str = str6;
                        arrayList2 = arrayList2;
                        C c10 = new C(mediaEntity, this, reco, editorialCard, str10, str9, editorialVideo3, zBooleanValue, viewCtrl);
                        b11.t();
                        b11.f38124k = c10;
                        D d10 = new D(mediaEntity, reco, editorialCard, str10, str9, this);
                        b11.t();
                        b11.f38125x = d10;
                        listenNowEpoxyController = this;
                        E e10 = listenNowEpoxyController.new E(mediaEntity, reco, editorialCard, str10, str9, editorialVideo3);
                        b11.t();
                        b11.l = e10;
                        obj = b11;
                    } else {
                        Gradient previewFrameArtworkGradient = editorialVideo.getPreviewFrameArtworkGradient();
                        if (previewFrameArtworkGradient != null) {
                            String color2 = previewFrameArtworkGradient.getColor();
                            if (color2 == null) {
                                color2 = numValueOf != null ? editorialVideo.getPreviewFrameArtworkBGColor() : null;
                            }
                            if (editorialCard != null) {
                                zHasGradient = editorialCard.hasGradient();
                            } else {
                                zHasGradient = (color2 == null || Gj.A.Q(color2)) ? false : true;
                            }
                            pair = new Pair(Boolean.valueOf(zHasGradient), color2);
                        } else {
                            pair = new Pair(Boolean.TRUE, null);
                        }
                        boolean zBooleanValue3 = ((Boolean) pair.component1()).booleanValue();
                        String str12 = (String) pair.component2();
                        z13 = mediaEntity instanceof Playlist;
                        if (z13) {
                            title = listenNowEpoxyController.getChinTitle((Playlist) mediaEntity);
                        } else {
                            title = mediaEntity.getTitle();
                        }
                        if (z13) {
                            powerSwooshSubtitle = listenNowEpoxyController.getChinSubtitle((Playlist) mediaEntity);
                        } else {
                            powerSwooshSubtitle = listenNowEpoxyController.getPowerSwooshSubtitle(mediaEntity);
                        }
                        if (z13) {
                            description = listenNowEpoxyController.getChinDescription((Playlist) mediaEntity);
                        } else {
                            description = mediaEntity.getDescription();
                        }
                        String str13 = editorialArtworkBGColor;
                        String str14 = powerSwooshSubtitle;
                        String str15 = title;
                        EditorialVideo editorialVideo4 = editorialVideo;
                        String str16 = editorialArtworkImageUrl;
                        B b12 = new B(f16, listenNowEpoxyController, str15, str14, mediaEntity);
                        b12.p(str6 + reco.getId() + ":relationship:" + mediaEntity.getId());
                        b12.t();
                        b12.f38117Y = z11;
                        explanation = mediaEntity.getExplanation();
                        if (explanation == null) {
                            if (editorialCard != null) {
                                explanation = editorialCard.getExplanation();
                            } else {
                                explanation = null;
                            }
                        }
                        b12.t();
                        b12.f38126y = explanation;
                        b12.t();
                        b12.f38109L = str13;
                        Integer numValueOf4 = Integer.valueOf(mediaEntity.getContentType());
                        b12.t();
                        b12.f38116X = numValueOf4;
                        b12.t();
                        b12.f38108H = str16;
                        w10 = androidx.databinding.g.f30585b;
                        if (w10 == null) {
                            w10 = null;
                        }
                        if (w10 != null) {
                            numValueOf2 = Integer.valueOf(W2.O(mediaEntity, true));
                        } else {
                            numValueOf2 = null;
                        }
                        b12.t();
                        b12.f38121c0 = numValueOf2;
                        if (isMotionEnabled) {
                            hlsVideoUrl = null;
                        } else {
                            hlsVideoUrl = null;
                        }
                        b12.t();
                        b12.f38110M = hlsVideoUrl;
                        b12.t();
                        b12.f38111Q = str15;
                        b12.t();
                        b12.f38112T = str14;
                        if (description != null) {
                            strQ0 = Gj.B.q0(200, description);
                        } else {
                            strQ0 = null;
                        }
                        b12.t();
                        b12.f38113U = strQ0;
                        boolean zIsExplicit2 = mediaEntity.isExplicit();
                        b12.t();
                        b12.f38114V = zIsExplicit2;
                        b12.t();
                        b12.f38115W = numValueOf;
                        b12.t();
                        b12.f38118Z = zBooleanValue3;
                        b12.t();
                        b12.f38119a0 = str12;
                        b12.t();
                        b12.f38120b0 = first;
                        b12.t();
                        b12.f38122d0 = second;
                        b12.t();
                        b12.f38123e0 = listB;
                        B b13 = b12;
                        str = str6;
                        arrayList2 = arrayList2;
                        C c11 = new C(mediaEntity, this, reco, editorialCard, str15, str14, editorialVideo4, zBooleanValue, viewCtrl);
                        b13.t();
                        b13.f38124k = c11;
                        D d11 = new D(mediaEntity, reco, editorialCard, str15, str14, this);
                        b13.t();
                        b13.f38125x = d11;
                        listenNowEpoxyController = this;
                        E e11 = listenNowEpoxyController.new E(mediaEntity, reco, editorialCard, str15, str14, editorialVideo4);
                        b13.t();
                        b13.l = e11;
                        obj = b13;
                    }
                    boolean zBooleanValue4 = ((Boolean) pair.component1()).booleanValue();
                    String str17 = (String) pair.component2();
                    z13 = mediaEntity instanceof Playlist;
                    if (z13) {
                        title = listenNowEpoxyController.getChinTitle((Playlist) mediaEntity);
                    } else {
                        title = mediaEntity.getTitle();
                    }
                    if (z13) {
                        powerSwooshSubtitle = listenNowEpoxyController.getChinSubtitle((Playlist) mediaEntity);
                    } else {
                        powerSwooshSubtitle = listenNowEpoxyController.getPowerSwooshSubtitle(mediaEntity);
                    }
                    if (z13) {
                        description = listenNowEpoxyController.getChinDescription((Playlist) mediaEntity);
                    } else {
                        description = mediaEntity.getDescription();
                    }
                    String str18 = editorialArtworkBGColor;
                    String str19 = powerSwooshSubtitle;
                    String str110 = title;
                    EditorialVideo editorialVideo5 = editorialVideo;
                    String str111 = editorialArtworkImageUrl;
                    B b14 = new B(f16, listenNowEpoxyController, str110, str19, mediaEntity);
                    b14.p(str6 + reco.getId() + ":relationship:" + mediaEntity.getId());
                    b14.t();
                    b14.f38117Y = z11;
                    explanation = mediaEntity.getExplanation();
                    if (explanation == null) {
                        if (editorialCard != null) {
                            explanation = editorialCard.getExplanation();
                        } else {
                            explanation = null;
                        }
                    }
                    b14.t();
                    b14.f38126y = explanation;
                    b14.t();
                    b14.f38109L = str18;
                    Integer numValueOf5 = Integer.valueOf(mediaEntity.getContentType());
                    b14.t();
                    b14.f38116X = numValueOf5;
                    b14.t();
                    b14.f38108H = str111;
                    w10 = androidx.databinding.g.f30585b;
                    if (w10 == null) {
                        w10 = null;
                    }
                    if (w10 != null) {
                        numValueOf2 = Integer.valueOf(W2.O(mediaEntity, true));
                    } else {
                        numValueOf2 = null;
                    }
                    b14.t();
                    b14.f38121c0 = numValueOf2;
                    if (isMotionEnabled) {
                        hlsVideoUrl = null;
                    } else {
                        hlsVideoUrl = null;
                    }
                    b14.t();
                    b14.f38110M = hlsVideoUrl;
                    b14.t();
                    b14.f38111Q = str110;
                    b14.t();
                    b14.f38112T = str19;
                    if (description != null) {
                        strQ0 = Gj.B.q0(200, description);
                    } else {
                        strQ0 = null;
                    }
                    b14.t();
                    b14.f38113U = strQ0;
                    boolean zIsExplicit3 = mediaEntity.isExplicit();
                    b14.t();
                    b14.f38114V = zIsExplicit3;
                    b14.t();
                    b14.f38115W = numValueOf;
                    b14.t();
                    b14.f38118Z = zBooleanValue4;
                    b14.t();
                    b14.f38119a0 = str17;
                    b14.t();
                    b14.f38120b0 = first;
                    b14.t();
                    b14.f38122d0 = second;
                    b14.t();
                    b14.f38123e0 = listB;
                    B b15 = b14;
                    str = str6;
                    arrayList2 = arrayList2;
                    C c12 = new C(mediaEntity, this, reco, editorialCard, str110, str19, editorialVideo5, zBooleanValue, viewCtrl);
                    b15.t();
                    b15.f38124k = c12;
                    D d12 = new D(mediaEntity, reco, editorialCard, str110, str19, this);
                    b15.t();
                    b15.f38125x = d12;
                    listenNowEpoxyController = this;
                    E e12 = listenNowEpoxyController.new E(mediaEntity, reco, editorialCard, str110, str19, editorialVideo5);
                    b15.t();
                    b15.l = e12;
                    obj = b15;
                } else if (!C9.G.j(mediaEntity) || isMediaLibReady) {
                    if (mediaEntity.getAttributes() == null || mediaEntity.isVideo()) {
                        i13 = i13;
                        str = str5;
                        z11 = zHasExplanations;
                        if (mediaEntity.isVideo()) {
                            reco.getTitle();
                            mediaEntity.getType();
                            mediaEntity.getId();
                        }
                        c3748x = null;
                    } else {
                        boolean z15 = mediaEntity instanceof Playlist;
                        String chinTitle = z15 ? listenNowEpoxyController.getChinTitle((Playlist) mediaEntity) : mediaEntity.getTitle();
                        String chinSubtitle = z15 ? listenNowEpoxyController.getChinSubtitle((Playlist) mediaEntity) : listenNowEpoxyController.getPowerSwooshSubtitle(mediaEntity);
                        String chinDescription = z15 ? listenNowEpoxyController.getChinDescription((Playlist) mediaEntity) : mediaEntity.getDescription();
                        String strB0 = p042bi.n.b0(new String[]{chinSubtitle, chinDescription}, " ", null, null, new C1523a0(8), 30);
                        EditorialVideo.Flavor flavor2 = EditorialVideo.Flavor.SQUARE_1x1;
                        EditorialVideo editorialVideo6 = mediaEntity.getEditorialVideo(flavor2);
                        if (!isMotionEnabled || editorialVideo6 == null) {
                            editorialArtworkImageUrl2 = mediaEntity.hasEditorialVideo(flavor2) ? mediaEntity.getEditorialArtworkImageUrl(flavor2.getFallbackArt(), true) : mediaEntity.getImageUrl();
                        } else {
                            editorialArtworkImageUrl2 = editorialVideo6.getPreviewFrameImageUrl();
                        }
                        MutableLiveData mutableLiveData = new MutableLiveData();
                        if (editorialArtworkImageUrl2 != null) {
                            mutableLiveData.setValue(new String[]{editorialArtworkImageUrl2});
                            Unit unit = Unit.f62964a;
                            str3 = chinDescription;
                            list = listB;
                            str4 = strB0;
                        } else {
                            if (mediaEntity.getPersistentId() != null) {
                                str4 = strB0;
                                list = listB;
                                str3 = chinDescription;
                                String[] strArr = listenNowEpoxyController.mViewModel.getLocalMLArtworkURLCache().get(new Pair(Integer.valueOf(mediaEntity.getContentType()), mediaEntity.getPersistentId()));
                                mediaEntity.getTitle();
                                mediaEntity.getContentType();
                                mediaEntity.getPersistentId();
                                if (strArr != null) {
                                    p042bi.n.b0(strArr, null, null, null, null, 63);
                                }
                                if (strArr != null) {
                                    mutableLiveData.setValue(strArr);
                                }
                            } else {
                                str3 = chinDescription;
                                list = listB;
                                str4 = strB0;
                            }
                            Unit unit2 = Unit.f62964a;
                        }
                        androidx.lifecycle.K<String[]> kCreateMLArtworkObserver = listenNowEpoxyController.createMLArtworkObserver(mediaEntity);
                        if (!isMotionEnabled || editorialVideo6 == null) {
                            editorialArtworkBGColor3 = mediaEntity.hasEditorialVideo(flavor2) ? mediaEntity.getEditorialArtworkBGColor(flavor2.getFallbackArt(), true) : mediaEntity.getArtworkBGColor();
                        } else {
                            editorialArtworkBGColor3 = editorialVideo6.getPreviewFrameArtworkBGColor();
                        }
                        com.apple.android.music.utils.F.f51085a.getClass();
                        String strG = editorialArtworkBGColor3 == null ? com.apple.android.music.utils.F.g(-1) : editorialArtworkBGColor3;
                        String strB = Gj.w.B(strG, "#", "");
                        String str20 = chinSubtitle;
                        if (strB.length() == 3) {
                            ArrayList arrayList3 = new ArrayList(strB.length());
                            int i14 = 0;
                            while (i14 < strB.length()) {
                                char cCharAt = strB.charAt(i14);
                                int i15 = i14;
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(cCharAt);
                                sb2.append(cCharAt);
                                arrayList3.add(sb2.toString());
                                i14 = i15 + 1;
                            }
                            strB = p042bi.v.j0(arrayList3, "", null, null, null, 62);
                        } else if (strB.length() > 6) {
                            strB = strB.substring(strB.length() - 6, strB.length());
                            kotlin.jvm.internal.l.f(strB, "substring(...)");
                        }
                        C1149a.h(16);
                        int i16 = Integer.parseInt(strB, 16);
                        int i17 = (i16 >> 16) & 255;
                        int i18 = (i16 >> 8) & 255;
                        int i19 = i16 & 255;
                        com.apple.android.music.utils.F.e eVar = new com.apple.android.music.utils.F.e(i17, i18, i19);
                        float f18 = i17 / 255.0f;
                        float f19 = i18 / 255.0f;
                        float f20 = i19 / 255.0f;
                        if (f18 <= 0.03928f) {
                            fPow = f18 / 12.92f;
                            f10 = f18;
                        } else {
                            f10 = f18;
                            double d13 = 2.4f;
                            fPow = ((float) Math.pow(f10 + 0.055f, d13)) / ((float) Math.pow(1.055f, d13));
                        }
                        if (f19 <= 0.03928f) {
                            fPow2 = f19 / 12.92f;
                        } else {
                            double d14 = f19 + 0.055f;
                            double d15 = 2.4f;
                            fPow2 = ((float) Math.pow(d14, d15)) / ((float) Math.pow(1.055f, d15));
                        }
                        if (f20 <= 0.03928f) {
                            fPow3 = f20 / 12.92f;
                        } else {
                            double d16 = 2.4f;
                            fPow3 = ((float) Math.pow(f20 + 0.055f, d16)) / ((float) Math.pow(1.055f, d16));
                        }
                        float f21 = 1.05f / (((fPow3 * 0.0722f) + ((fPow2 * 0.7152f) + (0.2126f * fPow))) + 0.05f);
                        J0 j10 = new J0(4);
                        float fFloatValue = ((Number) j10.invoke(Float.valueOf(f10))).floatValue();
                        float fFloatValue2 = ((Number) j10.invoke(Float.valueOf(f19))).floatValue();
                        float fFloatValue3 = ((Number) j10.invoke(Float.valueOf(f20))).floatValue();
                        float f22 = (0.1804375f * fFloatValue3) + (0.3575761f * fFloatValue2) + (0.4124564f * fFloatValue);
                        float f23 = (0.072175f * fFloatValue3) + (0.7151522f * fFloatValue2) + (0.2126729f * fFloatValue);
                        float f24 = ((fFloatValue3 * 0.9503041f) + ((fFloatValue2 * 0.119192f) + (fFloatValue * 0.0193339f))) / 1.08883f;
                        C1813x c1813x = new C1813x(7);
                        float fFloatValue4 = ((Number) c1813x.invoke(Float.valueOf(f22 / 0.95047f))).floatValue();
                        float fFloatValue5 = ((Number) c1813x.invoke(Float.valueOf(f23 / 1.0f))).floatValue();
                        float fFloatValue6 = ((Number) c1813x.invoke(Float.valueOf(f24))).floatValue();
                        float f25 = BR.displayTextTitle;
                        float f26 = 16;
                        float f27 = (f25 * fFloatValue5) - f26;
                        float f28 = 500;
                        float f29 = (fFloatValue4 - fFloatValue5) * f28;
                        float f30 = 200;
                        float f31 = (fFloatValue5 - fFloatValue6) * f30;
                        float fSqrt = (float) Math.sqrt((f31 * f31) + (f29 * f29));
                        float fAtan2 = ((float) Math.atan2(f31, f29)) * 57.295776f;
                        if (fAtan2 < 0.0f) {
                            fAtan2 += BR.repeatActionAllowed;
                        }
                        com.apple.android.music.utils.F.c cVar = new com.apple.android.music.utils.F.c(fAtan2, fSqrt, f27);
                        if (f21 >= 3) {
                            aVar = new com.apple.android.music.utils.F.a(new com.apple.android.music.utils.F.b(strG, eVar, cVar), null);
                        } else {
                            float f32 = 65;
                            float f33 = (f32 / f27) * fSqrt;
                            com.apple.android.music.utils.F.c cVar2 = new com.apple.android.music.utils.F.c(fAtan2, f33, f32);
                            double d17 = (fAtan2 * 3.1415927f) / BR.horizontalMargin;
                            float fCos = ((float) Math.cos(d17)) * f33;
                            float f34 = (f32 + f26) / f25;
                            float fSin = f34 - ((f33 * ((float) Math.sin(d17))) / f30);
                            Cc.a aVar2 = new Cc.a(10);
                            float fFloatValue7 = ((Number) aVar2.invoke(Float.valueOf((fCos / f28) + f34))).floatValue() * 0.95047f;
                            float fFloatValue8 = ((Number) aVar2.invoke(Float.valueOf(f34))).floatValue() * 1.0f;
                            float fFloatValue9 = ((Number) aVar2.invoke(Float.valueOf(fSin))).floatValue() * 1.08883f;
                            A0 a10 = new A0(2);
                            float fFloatValue10 = ((Number) a10.invoke(Float.valueOf(((-0.4985314f) * fFloatValue9) + ((-1.5371385f) * fFloatValue8) + (3.2404542f * fFloatValue7)))).floatValue();
                            float fFloatValue11 = ((Number) a10.invoke(Float.valueOf((0.041556f * fFloatValue9) + (1.8760108f * fFloatValue8) + ((-0.969266f) * fFloatValue7)))).floatValue();
                            float fFloatValue12 = ((Number) a10.invoke(Float.valueOf((fFloatValue9 * 1.0572252f) + (fFloatValue8 * (-0.2040259f)) + (fFloatValue7 * 0.0556434f)))).floatValue();
                            float fMin = Math.min(Math.max(0.0f, fFloatValue10), 1.0f);
                            float f35 = 255;
                            float fB = p347qi.a.b(fMin * f35) / 255.0f;
                            float fB2 = p347qi.a.b(Math.min(Math.max(0.0f, fFloatValue11), 1.0f) * f35) / 255.0f;
                            float fB3 = p347qi.a.b(Math.min(Math.max(0.0f, fFloatValue12), 1.0f) * f35) / 255.0f;
                            float fMax = Math.max(fB, Math.max(fB2, fB3));
                            float fMin2 = Math.min(fB, Math.min(fB2, fB3));
                            float f36 = fMax + fMin2;
                            float f37 = 2;
                            float f38 = f36 / f37;
                            if (fMax == fMin2) {
                                f13 = 0.0f;
                                f11 = 0.0f;
                            } else {
                                float f39 = fMax - fMin2;
                                if (f38 > 0.5f) {
                                    f36 = (f37 - fMax) - fMin2;
                                }
                                f11 = f39 / f36;
                                if (fMax == fB) {
                                    f12 = ((fB2 - fB3) / f39) + (fB2 < fB3 ? 6 : 0);
                                } else {
                                    if (fMax == fB2) {
                                        f12 = ((fB3 - fB) / f39) + f37;
                                    } else {
                                        f12 = ((fB - fB2) / f39) + 4;
                                    }
                                    f13 = f12 * 60.0f;
                                }
                                f13 = f12 * 60.0f;
                            }
                            float fMin3 = Math.min((f11 * 100.0f) * 1.5f, 100.0f) / 100.0f;
                            float f40 = (f38 * 100.0f) / 100.0f;
                            float f41 = 1;
                            float fAbs = (f41 - Math.abs((f37 * f40) - f41)) * fMin3;
                            float fAbs2 = (f41 - Math.abs(((f13 / 60) % f37) - f41)) * fAbs;
                            float f42 = f40 - (fAbs / f37);
                            if (f13 < 60.0f) {
                                uVar = new p020ai.u(Float.valueOf(fAbs), Float.valueOf(fAbs2), Float.valueOf(0.0f));
                            } else if (f13 < 120.0f) {
                                uVar = new p020ai.u(Float.valueOf(fAbs2), Float.valueOf(fAbs), Float.valueOf(0.0f));
                            } else if (f13 < 180.0f) {
                                uVar = new p020ai.u(Float.valueOf(0.0f), Float.valueOf(fAbs), Float.valueOf(fAbs2));
                            } else if (f13 < 240.0f) {
                                uVar = new p020ai.u(Float.valueOf(0.0f), Float.valueOf(fAbs2), Float.valueOf(fAbs));
                            } else {
                                uVar = f13 < 300.0f ? new p020ai.u(Float.valueOf(fAbs2), Float.valueOf(0.0f), Float.valueOf(fAbs)) : new p020ai.u(Float.valueOf(fAbs), Float.valueOf(0.0f), Float.valueOf(fAbs2));
                            }
                            float fFloatValue13 = ((Number) uVar.f29119a).floatValue();
                            float fFloatValue14 = ((Number) uVar.f29120b).floatValue();
                            float fFloatValue15 = ((Number) uVar.f29121c).floatValue();
                            int iB2 = p347qi.a.b((fFloatValue13 + f42) * f35);
                            int iB3 = p347qi.a.b((fFloatValue14 + f42) * f35);
                            int iB4 = p347qi.a.b((fFloatValue15 + f42) * f35);
                            aVar = new com.apple.android.music.utils.F.a(new com.apple.android.music.utils.F.b(strG, eVar, cVar), new com.apple.android.music.utils.F.b(String.format("#%02X%02X%02X", Arrays.copyOf(new Object[]{Integer.valueOf(iB2), Integer.valueOf(iB3), Integer.valueOf(iB4)}, 3)), new com.apple.android.music.utils.F.e(iB2, iB3, iB4), cVar2));
                        }
                        c3748x = new C3748x(f16, listenNowEpoxyController, chinTitle, mediaEntity);
                        String str21 = str5;
                        c3748x.p(str21 + reco.getId() + ":relationship:" + mediaEntity.getId());
                        c3748x.t();
                        z11 = zHasExplanations;
                        c3748x.f38095b0 = z11;
                        String explanation2 = mediaEntity.getExplanation();
                        c3748x.t();
                        c3748x.f38083H = explanation2;
                        com.apple.android.music.utils.F.b bVar2 = aVar.f51087b;
                        String str22 = bVar2 != null ? bVar2.f51088a : aVar.f51086a.f51088a;
                        c3748x.t();
                        c3748x.f38087T = str22;
                        c3748x.t();
                        c3748x.f38088U = editorialArtworkBGColor3;
                        Integer numValueOf6 = Integer.valueOf(mediaEntity.getContentType());
                        c3748x.t();
                        c3748x.f38094a0 = numValueOf6;
                        c3748x.t();
                        c3748x.f38084L = mutableLiveData;
                        String hlsVideoUrl2 = (!isMotionEnabled || editorialVideo6 == null) ? null : editorialVideo6.getVideo();
                        c3748x.t();
                        c3748x.f38089V = hlsVideoUrl2;
                        String strA = UtilsKt.a(mediaEntity);
                        c3748x.t();
                        c3748x.f38085M = strA;
                        boolean z16 = mediaEntity.getUniversalCloudLibraryId() != null;
                        c3748x.t();
                        c3748x.f38086Q = z16;
                        c3748x.t();
                        c3748x.f38096c0 = zBooleanValue;
                        c3748x.t();
                        c3748x.f38097d0 = second;
                        c3748x.t();
                        c3748x.f38090W = chinTitle;
                        c3748x.t();
                        c3748x.f38091X = str20;
                        String strQ1 = str3 != null ? Gj.B.q0(200, str3) : null;
                        c3748x.t();
                        c3748x.f38092Y = strQ1;
                        boolean zIsExplicit4 = mediaEntity.isExplicit();
                        c3748x.t();
                        c3748x.f38093Z = zIsExplicit4;
                        c3748x.t();
                        c3748x.f38098e0 = list;
                        ListenNowEpoxyController listenNowEpoxyController2 = listenNowEpoxyController;
                        str = str21;
                        String str23 = str4;
                        C3749y c3749y = new C3749y(mediaEntity, listenNowEpoxyController2, reco, str23, editorialVideo6, mutableLiveData, zBooleanValue, viewCtrl, kCreateMLArtworkObserver);
                        listenNowEpoxyController = listenNowEpoxyController2;
                        c3748x.t();
                        c3748x.f38099k = c3749y;
                        H6.b bVar3 = new H6.b(kCreateMLArtworkObserver, 5, mutableLiveData);
                        c3748x.t();
                        c3748x.l = bVar3;
                        C3750z c3750z = new C3750z(mediaEntity, reco, str23, listenNowEpoxyController);
                        c3748x.t();
                        c3748x.f38101y = c3750z;
                        A a11 = listenNowEpoxyController.new A(mediaEntity, reco, str23, editorialVideo6);
                        c3748x.t();
                        c3748x.f38100x = a11;
                    }
                    obj = c3748x;
                } else {
                    arrayList2 = arrayList2;
                    i13 = i13;
                    str = str5;
                    z11 = zHasExplanations;
                    obj = null;
                    z14 = true;
                }
                if (obj != null) {
                    arrayList2.add(obj);
                }
                i13++;
                f14 = f17;
                arrayList = arrayList2;
                zHasExplanations = z11;
                entities = mediaEntityArr;
                length = i10;
                str5 = str;
            }
            z10 = true;
            if (editorialCard == null) {
                i13 = i13;
                String str24 = str5;
                z11 = zHasExplanations;
                if (editorialCard != null) {
                    editorialArtworkImageUrl = editorialCard.getEditorialArtworkImageUrl(flavor.getFallbackArt());
                } else {
                    editorialArtworkImageUrl = null;
                }
                if (editorialCard == null) {
                    if (editorialArtworkImageUrl == null) {
                        EditorialVideo editorialVideo7 = mediaEntity.getEditorialVideo(flavor);
                        editorialVideo = editorialVideo7;
                    } else {
                        editorialVideo = null;
                    }
                } else if (editorialArtworkImageUrl == null) {
                    EditorialVideo editorialVideo8 = mediaEntity.getEditorialVideo(flavor);
                    editorialVideo = editorialVideo8;
                } else {
                    editorialVideo = null;
                }
                if (!isMotionEnabled) {
                    if (editorialArtworkImageUrl == null) {
                        editorialArtworkImageUrl = mediaEntity.getEditorialArtworkImageUrl(flavor.getFallbackArt(), false);
                    }
                } else if (editorialArtworkImageUrl == null) {
                    editorialArtworkImageUrl = mediaEntity.getEditorialArtworkImageUrl(flavor.getFallbackArt(), false);
                }
                if (!isMotionEnabled) {
                    if (editorialCard != null) {
                        editorialArtworkBGColor = mediaEntity.getEditorialArtworkBGColor(flavor.getFallbackArt(), false);
                    } else {
                        editorialArtworkBGColor = mediaEntity.getEditorialArtworkBGColor(flavor.getFallbackArt(), false);
                    }
                } else if (editorialCard != null) {
                    editorialArtworkBGColor = mediaEntity.getEditorialArtworkBGColor(flavor.getFallbackArt(), false);
                } else {
                    editorialArtworkBGColor = mediaEntity.getEditorialArtworkBGColor(flavor.getFallbackArt(), false);
                }
                if (!isMotionEnabled) {
                    if (editorialCard != null) {
                        editorialArtworkTextGradient$default = MediaEntity.getEditorialArtworkTextGradient$default(mediaEntity, flavor.getFallbackArt(), false, 2, null);
                    } else {
                        editorialArtworkTextGradient$default = MediaEntity.getEditorialArtworkTextGradient$default(mediaEntity, flavor.getFallbackArt(), false, 2, null);
                    }
                } else if (editorialCard != null) {
                    editorialArtworkTextGradient$default = MediaEntity.getEditorialArtworkTextGradient$default(mediaEntity, flavor.getFallbackArt(), false, 2, null);
                } else {
                    editorialArtworkTextGradient$default = MediaEntity.getEditorialArtworkTextGradient$default(mediaEntity, flavor.getFallbackArt(), false, 2, null);
                }
                if (editorialArtworkTextGradient$default != null) {
                    numValueOf = null;
                } else {
                    numValueOf = null;
                }
                if (isMotionEnabled) {
                    if (editorialCard != null) {
                        Boolean boolValueOf2 = Boolean.valueOf(editorialCard.hasGradient());
                        editorialArtworkGradient = editorialCard.getEditorialArtworkGradient(flavor.getFallbackArt());
                        if (editorialArtworkGradient != null) {
                            if (numValueOf != null) {
                                editorialArtworkBGColor2 = editorialCard.getEditorialArtworkBGColor(flavor.getFallbackArt());
                            } else {
                                editorialArtworkBGColor2 = null;
                            }
                        } else if (numValueOf != null) {
                            editorialArtworkBGColor2 = editorialCard.getEditorialArtworkBGColor(flavor.getFallbackArt());
                        } else {
                            editorialArtworkBGColor2 = null;
                        }
                        pair = new Pair(boolValueOf2, editorialArtworkBGColor2);
                    } else {
                        f16 = f16;
                        editorialArtworkGradient$default = MediaEntity.getEditorialArtworkGradient$default(mediaEntity, flavor.getFallbackArt(), false, 2, null);
                        if (editorialArtworkGradient$default != null) {
                            color = editorialArtworkGradient$default.getColor();
                            if (color == null) {
                                if (numValueOf != null) {
                                    color = MediaEntity.getEditorialArtworkBGColor$default(mediaEntity, flavor.getFallbackArt(), false, 2, null);
                                } else {
                                    color = null;
                                }
                            }
                            if (color != null) {
                                z12 = true;
                            } else {
                                z12 = true;
                            }
                            pair = new Pair(Boolean.valueOf(!z12), color);
                        } else {
                            pair = new Pair(Boolean.TRUE, null);
                        }
                    }
                } else if (editorialCard != null) {
                    Boolean boolValueOf3 = Boolean.valueOf(editorialCard.hasGradient());
                    editorialArtworkGradient = editorialCard.getEditorialArtworkGradient(flavor.getFallbackArt());
                    if (editorialArtworkGradient != null) {
                        if (numValueOf != null) {
                            editorialArtworkBGColor2 = editorialCard.getEditorialArtworkBGColor(flavor.getFallbackArt());
                        } else {
                            editorialArtworkBGColor2 = null;
                        }
                    } else if (numValueOf != null) {
                        editorialArtworkBGColor2 = editorialCard.getEditorialArtworkBGColor(flavor.getFallbackArt());
                    } else {
                        editorialArtworkBGColor2 = null;
                    }
                    pair = new Pair(boolValueOf3, editorialArtworkBGColor2);
                } else {
                    f16 = f16;
                    editorialArtworkGradient$default = MediaEntity.getEditorialArtworkGradient$default(mediaEntity, flavor.getFallbackArt(), false, 2, null);
                    if (editorialArtworkGradient$default != null) {
                        color = editorialArtworkGradient$default.getColor();
                        if (color == null) {
                            if (numValueOf != null) {
                                color = MediaEntity.getEditorialArtworkBGColor$default(mediaEntity, flavor.getFallbackArt(), false, 2, null);
                            } else {
                                color = null;
                            }
                        }
                        if (color != null) {
                            z12 = true;
                        } else {
                            z12 = true;
                        }
                        pair = new Pair(Boolean.valueOf(!z12), color);
                    } else {
                        pair = new Pair(Boolean.TRUE, null);
                    }
                }
                boolean zBooleanValue5 = ((Boolean) pair.component1()).booleanValue();
                String str112 = (String) pair.component2();
                z13 = mediaEntity instanceof Playlist;
                if (z13) {
                    title = listenNowEpoxyController.getChinTitle((Playlist) mediaEntity);
                } else {
                    title = mediaEntity.getTitle();
                }
                if (z13) {
                    powerSwooshSubtitle = listenNowEpoxyController.getChinSubtitle((Playlist) mediaEntity);
                } else {
                    powerSwooshSubtitle = listenNowEpoxyController.getPowerSwooshSubtitle(mediaEntity);
                }
                if (z13) {
                    description = listenNowEpoxyController.getChinDescription((Playlist) mediaEntity);
                } else {
                    description = mediaEntity.getDescription();
                }
                String str113 = editorialArtworkBGColor;
                String str114 = powerSwooshSubtitle;
                String str115 = title;
                EditorialVideo editorialVideo9 = editorialVideo;
                String str116 = editorialArtworkImageUrl;
                B b16 = new B(f16, listenNowEpoxyController, str115, str114, mediaEntity);
                b16.p(str24 + reco.getId() + ":relationship:" + mediaEntity.getId());
                b16.t();
                b16.f38117Y = z11;
                explanation = mediaEntity.getExplanation();
                if (explanation == null) {
                    if (editorialCard != null) {
                        explanation = editorialCard.getExplanation();
                    } else {
                        explanation = null;
                    }
                }
                b16.t();
                b16.f38126y = explanation;
                b16.t();
                b16.f38109L = str113;
                Integer numValueOf7 = Integer.valueOf(mediaEntity.getContentType());
                b16.t();
                b16.f38116X = numValueOf7;
                b16.t();
                b16.f38108H = str116;
                w10 = androidx.databinding.g.f30585b;
                if (w10 == null) {
                    w10 = null;
                }
                if (w10 != null) {
                    numValueOf2 = Integer.valueOf(W2.O(mediaEntity, true));
                } else {
                    numValueOf2 = null;
                }
                b16.t();
                b16.f38121c0 = numValueOf2;
                if (isMotionEnabled) {
                    hlsVideoUrl = null;
                } else {
                    hlsVideoUrl = null;
                }
                b16.t();
                b16.f38110M = hlsVideoUrl;
                b16.t();
                b16.f38111Q = str115;
                b16.t();
                b16.f38112T = str114;
                if (description != null) {
                    strQ0 = Gj.B.q0(200, description);
                } else {
                    strQ0 = null;
                }
                b16.t();
                b16.f38113U = strQ0;
                boolean zIsExplicit5 = mediaEntity.isExplicit();
                b16.t();
                b16.f38114V = zIsExplicit5;
                b16.t();
                b16.f38115W = numValueOf;
                b16.t();
                b16.f38118Z = zBooleanValue5;
                b16.t();
                b16.f38119a0 = str112;
                b16.t();
                b16.f38120b0 = first;
                b16.t();
                b16.f38122d0 = second;
                b16.t();
                b16.f38123e0 = listB;
                B b17 = b16;
                str = str24;
                arrayList2 = arrayList2;
                C c13 = new C(mediaEntity, this, reco, editorialCard, str115, str114, editorialVideo9, zBooleanValue, viewCtrl);
                b17.t();
                b17.f38124k = c13;
                D d18 = new D(mediaEntity, reco, editorialCard, str115, str114, this);
                b17.t();
                b17.f38125x = d18;
                listenNowEpoxyController = this;
                E e13 = listenNowEpoxyController.new E(mediaEntity, reco, editorialCard, str115, str114, editorialVideo9);
                b17.t();
                b17.l = e13;
                obj = b17;
            } else {
                i13 = i13;
                String str25 = str5;
                z11 = zHasExplanations;
                if (editorialCard != null) {
                    editorialArtworkImageUrl = editorialCard.getEditorialArtworkImageUrl(flavor.getFallbackArt());
                } else {
                    editorialArtworkImageUrl = null;
                }
                if (editorialCard == null) {
                    if (editorialArtworkImageUrl == null) {
                        EditorialVideo editorialVideo10 = mediaEntity.getEditorialVideo(flavor);
                        editorialVideo = editorialVideo10;
                    } else {
                        editorialVideo = null;
                    }
                } else if (editorialArtworkImageUrl == null) {
                    EditorialVideo editorialVideo11 = mediaEntity.getEditorialVideo(flavor);
                    editorialVideo = editorialVideo11;
                } else {
                    editorialVideo = null;
                }
                if (!isMotionEnabled) {
                    if (editorialArtworkImageUrl == null) {
                        editorialArtworkImageUrl = mediaEntity.getEditorialArtworkImageUrl(flavor.getFallbackArt(), false);
                    }
                } else if (editorialArtworkImageUrl == null) {
                    editorialArtworkImageUrl = mediaEntity.getEditorialArtworkImageUrl(flavor.getFallbackArt(), false);
                }
                if (!isMotionEnabled) {
                    if (editorialCard != null) {
                        editorialArtworkBGColor = mediaEntity.getEditorialArtworkBGColor(flavor.getFallbackArt(), false);
                    } else {
                        editorialArtworkBGColor = mediaEntity.getEditorialArtworkBGColor(flavor.getFallbackArt(), false);
                    }
                } else if (editorialCard != null) {
                    editorialArtworkBGColor = mediaEntity.getEditorialArtworkBGColor(flavor.getFallbackArt(), false);
                } else {
                    editorialArtworkBGColor = mediaEntity.getEditorialArtworkBGColor(flavor.getFallbackArt(), false);
                }
                if (!isMotionEnabled) {
                    if (editorialCard != null) {
                        editorialArtworkTextGradient$default = MediaEntity.getEditorialArtworkTextGradient$default(mediaEntity, flavor.getFallbackArt(), false, 2, null);
                    } else {
                        editorialArtworkTextGradient$default = MediaEntity.getEditorialArtworkTextGradient$default(mediaEntity, flavor.getFallbackArt(), false, 2, null);
                    }
                } else if (editorialCard != null) {
                    editorialArtworkTextGradient$default = MediaEntity.getEditorialArtworkTextGradient$default(mediaEntity, flavor.getFallbackArt(), false, 2, null);
                } else {
                    editorialArtworkTextGradient$default = MediaEntity.getEditorialArtworkTextGradient$default(mediaEntity, flavor.getFallbackArt(), false, 2, null);
                }
                if (editorialArtworkTextGradient$default != null) {
                    numValueOf = null;
                } else {
                    numValueOf = null;
                }
                if (isMotionEnabled) {
                    if (editorialCard != null) {
                        Boolean boolValueOf4 = Boolean.valueOf(editorialCard.hasGradient());
                        editorialArtworkGradient = editorialCard.getEditorialArtworkGradient(flavor.getFallbackArt());
                        if (editorialArtworkGradient != null) {
                            if (numValueOf != null) {
                                editorialArtworkBGColor2 = editorialCard.getEditorialArtworkBGColor(flavor.getFallbackArt());
                            } else {
                                editorialArtworkBGColor2 = null;
                            }
                        } else if (numValueOf != null) {
                            editorialArtworkBGColor2 = editorialCard.getEditorialArtworkBGColor(flavor.getFallbackArt());
                        } else {
                            editorialArtworkBGColor2 = null;
                        }
                        pair = new Pair(boolValueOf4, editorialArtworkBGColor2);
                    } else {
                        f16 = f16;
                        editorialArtworkGradient$default = MediaEntity.getEditorialArtworkGradient$default(mediaEntity, flavor.getFallbackArt(), false, 2, null);
                        if (editorialArtworkGradient$default != null) {
                            color = editorialArtworkGradient$default.getColor();
                            if (color == null) {
                                if (numValueOf != null) {
                                    color = MediaEntity.getEditorialArtworkBGColor$default(mediaEntity, flavor.getFallbackArt(), false, 2, null);
                                } else {
                                    color = null;
                                }
                            }
                            if (color != null) {
                                z12 = true;
                            } else {
                                z12 = true;
                            }
                            pair = new Pair(Boolean.valueOf(!z12), color);
                        } else {
                            pair = new Pair(Boolean.TRUE, null);
                        }
                    }
                } else if (editorialCard != null) {
                    Boolean boolValueOf5 = Boolean.valueOf(editorialCard.hasGradient());
                    editorialArtworkGradient = editorialCard.getEditorialArtworkGradient(flavor.getFallbackArt());
                    if (editorialArtworkGradient != null) {
                        if (numValueOf != null) {
                            editorialArtworkBGColor2 = editorialCard.getEditorialArtworkBGColor(flavor.getFallbackArt());
                        } else {
                            editorialArtworkBGColor2 = null;
                        }
                    } else if (numValueOf != null) {
                        editorialArtworkBGColor2 = editorialCard.getEditorialArtworkBGColor(flavor.getFallbackArt());
                    } else {
                        editorialArtworkBGColor2 = null;
                    }
                    pair = new Pair(boolValueOf5, editorialArtworkBGColor2);
                } else {
                    f16 = f16;
                    editorialArtworkGradient$default = MediaEntity.getEditorialArtworkGradient$default(mediaEntity, flavor.getFallbackArt(), false, 2, null);
                    if (editorialArtworkGradient$default != null) {
                        color = editorialArtworkGradient$default.getColor();
                        if (color == null) {
                            if (numValueOf != null) {
                                color = MediaEntity.getEditorialArtworkBGColor$default(mediaEntity, flavor.getFallbackArt(), false, 2, null);
                            } else {
                                color = null;
                            }
                        }
                        if (color != null) {
                            z12 = true;
                        } else {
                            z12 = true;
                        }
                        pair = new Pair(Boolean.valueOf(!z12), color);
                    } else {
                        pair = new Pair(Boolean.TRUE, null);
                    }
                }
                boolean zBooleanValue6 = ((Boolean) pair.component1()).booleanValue();
                String str117 = (String) pair.component2();
                z13 = mediaEntity instanceof Playlist;
                if (z13) {
                    title = listenNowEpoxyController.getChinTitle((Playlist) mediaEntity);
                } else {
                    title = mediaEntity.getTitle();
                }
                if (z13) {
                    powerSwooshSubtitle = listenNowEpoxyController.getChinSubtitle((Playlist) mediaEntity);
                } else {
                    powerSwooshSubtitle = listenNowEpoxyController.getPowerSwooshSubtitle(mediaEntity);
                }
                if (z13) {
                    description = listenNowEpoxyController.getChinDescription((Playlist) mediaEntity);
                } else {
                    description = mediaEntity.getDescription();
                }
                String str118 = editorialArtworkBGColor;
                String str119 = powerSwooshSubtitle;
                String str1110 = title;
                EditorialVideo editorialVideo12 = editorialVideo;
                String str1111 = editorialArtworkImageUrl;
                B b18 = new B(f16, listenNowEpoxyController, str1110, str119, mediaEntity);
                b18.p(str25 + reco.getId() + ":relationship:" + mediaEntity.getId());
                b18.t();
                b18.f38117Y = z11;
                explanation = mediaEntity.getExplanation();
                if (explanation == null) {
                    if (editorialCard != null) {
                        explanation = editorialCard.getExplanation();
                    } else {
                        explanation = null;
                    }
                }
                b18.t();
                b18.f38126y = explanation;
                b18.t();
                b18.f38109L = str118;
                Integer numValueOf8 = Integer.valueOf(mediaEntity.getContentType());
                b18.t();
                b18.f38116X = numValueOf8;
                b18.t();
                b18.f38108H = str1111;
                w10 = androidx.databinding.g.f30585b;
                if (w10 == null) {
                    w10 = null;
                }
                if (w10 != null) {
                    numValueOf2 = Integer.valueOf(W2.O(mediaEntity, true));
                } else {
                    numValueOf2 = null;
                }
                b18.t();
                b18.f38121c0 = numValueOf2;
                if (isMotionEnabled) {
                    hlsVideoUrl = null;
                } else {
                    hlsVideoUrl = null;
                }
                b18.t();
                b18.f38110M = hlsVideoUrl;
                b18.t();
                b18.f38111Q = str1110;
                b18.t();
                b18.f38112T = str119;
                if (description != null) {
                    strQ0 = Gj.B.q0(200, description);
                } else {
                    strQ0 = null;
                }
                b18.t();
                b18.f38113U = strQ0;
                boolean zIsExplicit6 = mediaEntity.isExplicit();
                b18.t();
                b18.f38114V = zIsExplicit6;
                b18.t();
                b18.f38115W = numValueOf;
                b18.t();
                b18.f38118Z = zBooleanValue6;
                b18.t();
                b18.f38119a0 = str117;
                b18.t();
                b18.f38120b0 = first;
                b18.t();
                b18.f38122d0 = second;
                b18.t();
                b18.f38123e0 = listB;
                B b19 = b18;
                str = str25;
                arrayList2 = arrayList2;
                C c14 = new C(mediaEntity, this, reco, editorialCard, str1110, str119, editorialVideo12, zBooleanValue, viewCtrl);
                b19.t();
                b19.f38124k = c14;
                D d19 = new D(mediaEntity, reco, editorialCard, str1110, str119, this);
                b19.t();
                b19.f38125x = d19;
                listenNowEpoxyController = this;
                E e14 = listenNowEpoxyController.new E(mediaEntity, reco, editorialCard, str1110, str119, editorialVideo12);
                b19.t();
                b19.l = e14;
                obj = b19;
            }
            if (obj != null) {
                arrayList2.add(obj);
            }
            i13++;
            f14 = f17;
            arrayList = arrayList2;
            zHasExplanations = z11;
            entities = mediaEntityArr;
            length = i10;
            str5 = str;
        }
        F f43 = f14;
        f43.F(arrayList);
        listenNowEpoxyController.add(f43);
        Unit unit3 = Unit.f62964a;
        return z14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildPowerSwoosh$lambda$40$lambda$37$lambda$36$lambda$32(String str) {
        return (str == null || str.length() == 0) ? "" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildPowerSwoosh$lambda$40$lambda$37$lambda$36$lambda$35(androidx.lifecycle.K k10, MutableLiveData mutableLiveData, M0 m10, AbstractC3235l.a aVar) {
        if (k10 != null) {
            mutableLiveData.removeObserver(k10);
        }
    }

    private final void buildRecommendedFriendsSwoosh(Recommendation reco, int index, S0 viewCtrl) {
        Relationship relationship;
        MediaEntity[] entities;
        viewCtrl.l(new G(reco));
        N8.c.b bVarAddSectionHeader$default = addSectionHeader$default(this, reco, viewCtrl, null, false, 12, null);
        Map<String, Relationship> relationships = reco.getRelationships();
        if (relationships == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) {
            return;
        }
        M m10 = new M();
        m10.p("recommendation:" + reco.getId() + ":carousel");
        m10.G((float) this.STANDARD_SWOOSH_ITEMS_ON_SCREEN);
        m10.L(this.peek);
        m10.K(new Carousel.b(this.endSpacing, this.mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.standard_swoosh_margin_top), this.endSpacing, this.mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.listen_now_standard_swoosh_margin_bottom), this.itemSpacing));
        m10.E(reco.getId());
        p054c8.c registry = this.mEpoxyVisRegistry;
        kotlin.jvm.internal.l.g(registry, "registry");
        p054c8.b bVar = new p054c8.b(registry);
        bVar.f37431k = 20;
        m10.H(new H(reco, index, bVarAddSectionHeader$default, bVar));
        m10.I(new I(bVar));
        m10.J(new J(reco, index, bVarAddSectionHeader$default));
        reco.getId();
        reco.getTitle();
        ArrayList arrayList = new ArrayList();
        for (MediaEntity mediaEntity : entities) {
            B1 b10 = null;
            if (!p042bi.v.T(getMRemovedRecommendedFriendIds(), mediaEntity.getId()) && mediaEntity.getAttributes() != null) {
                b10 = new B1();
                b10.p("recommendation:" + reco.getId() + ":relationship:" + mediaEntity.getId());
                String artworkBGColor = mediaEntity.getArtworkBGColor();
                b10.t();
                b10.f37909y = artworkBGColor;
                Integer numValueOf = Integer.valueOf(mediaEntity.getContentType());
                b10.t();
                b10.f37905Q = numValueOf;
                String imageUrl = mediaEntity.getImageUrl();
                b10.t();
                b10.f37908x = imageUrl;
                String title = mediaEntity.getTitle();
                b10.t();
                b10.f37902H = title;
                String subtitle = mediaEntity.getSubtitle();
                b10.t();
                b10.f37903L = subtitle;
                SocialProfileStatus socialProfileFollowStatus = mediaEntity.getSocialProfileFollowStatus();
                b10.t();
                b10.f37906T = socialProfileFollowStatus;
                String action = mediaEntity.getAction();
                b10.t();
                b10.f37904M = action;
                K k10 = new K(mediaEntity, reco, this, viewCtrl);
                b10.t();
                b10.f37907k = k10;
                L l = new L(mediaEntity, this, reco);
                b10.t();
                b10.l = l;
            }
            if (b10 != null) {
                arrayList.add(b10);
            }
        }
        m10.F(arrayList);
        add(m10);
    }

    private final boolean buildStandardSwoosh(final Recommendation reco, Map<String, ? extends List<C4175t0<String, SocialProfile>>> badgingMap, int index, final S0 viewCtrl, boolean isMediaLibReady, p200j8.B concertLocationSnapshot) {
        Relationship relationship;
        Attributes attributes = reco.getAttributes();
        MediaEntity[] entities = null;
        if (!kotlin.jvm.internal.l.c(attributes != null ? attributes.getKind() : null, Recommendation.AttributeKind.CONCERTS_FOR_YOU)) {
            return buildStandardSwoosh(reco, badgingMap, index, viewCtrl, isMediaLibReady, new p308oi.p() { // from class: com.apple.android.music.listennow.j
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    return ListenNowEpoxyController.buildStandardSwoosh$lambda$44(this.f45236a, reco, viewCtrl, (MediaEntity) obj, (List) obj2);
                }
            });
        }
        Map<String, Relationship> relationships = reco.getRelationships();
        if (relationships != null && (relationship = relationships.get("contents")) != null) {
            entities = relationship.getEntities();
        }
        boolean z10 = entities == null || entities.length == 0;
        boolean z11 = concertLocationSnapshot != null;
        if (!z10 && p200j8.w.c() && z11) {
            return buildStandardSwoosh(reco, badgingMap, index, viewCtrl, isMediaLibReady, new p308oi.p() { // from class: com.apple.android.music.listennow.i
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    return ListenNowEpoxyController.buildStandardSwoosh$lambda$41(this.f45233a, reco, viewCtrl, (MediaEntity) obj, (List) obj2);
                }
            });
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC3235l buildStandardSwoosh$lambda$41(ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation, S0 s10, MediaEntity entity, List list) {
        String title;
        MediaEntity venue;
        Month month;
        kotlin.jvm.internal.l.g(entity, "entity");
        String title2 = null;
        Concert concert = entity instanceof Concert ? (Concert) entity : null;
        MediaEntity artist = concert != null ? concert.getArtist() : null;
        String imageUrl = artist != null ? artist.getImageUrl() : null;
        LocalDateTime startLocalDateTime = concert != null ? concert.getStartLocalDateTime() : null;
        String displayName = (startLocalDateTime == null || (month = startLocalDateTime.getMonth()) == null) ? null : month.getDisplayName(TextStyle.SHORT_STANDALONE, Locale.getDefault());
        String str = startLocalDateTime != null ? NumberFormat.getInstance(Locale.getDefault()).format(Integer.valueOf(startLocalDateTime.getDayOfMonth())) : null;
        String title3 = (concert == null || (venue = concert.getVenue()) == null) ? null : venue.getTitle();
        String strB = com.apple.android.music.collection.mediaapi.controller.b.c.b(listenNowEpoxyController.mCtx, concert, false);
        entity.getTitle();
        if (artist != null) {
            artist.getArtworkBGColor();
        }
        y1 y1Var = new y1();
        y1Var.p("recommendation:" + recommendation.getId() + ":relationship:" + entity.getId());
        String artworkBGColor = artist != null ? artist.getArtworkBGColor() : null;
        y1Var.t();
        y1Var.f51701H = artworkBGColor;
        Integer numValueOf = Integer.valueOf(entity.getContentType());
        y1Var.t();
        y1Var.f51707V = numValueOf;
        y1Var.t();
        y1Var.f51715y = imageUrl;
        float imageAspectRatio = entity.getImageAspectRatio();
        y1Var.t();
        y1Var.f51708W = imageAspectRatio;
        Integer numValueOf2 = Integer.valueOf(com.apple.android.music.R.drawable.placeholder_artist);
        y1Var.t();
        y1Var.f51702L = numValueOf2;
        if (artist != null && (title = artist.getTitle()) != null) {
            title2 = title;
        } else if (concert != null) {
            title2 = concert.getTitle();
        }
        y1Var.t();
        y1Var.f51704Q = title2;
        y1Var.t();
        y1Var.f51712a0 = str;
        y1Var.t();
        y1Var.f51711Z = displayName;
        y1Var.t();
        y1Var.f51705T = title3;
        y1Var.t();
        y1Var.f51706U = strB;
        N n10 = new N(entity, recommendation, listenNowEpoxyController, s10);
        y1Var.t();
        y1Var.f51713k = n10;
        O o10 = listenNowEpoxyController.new O();
        y1Var.t();
        y1Var.l = o10;
        P p8 = new P(entity, listenNowEpoxyController, recommendation);
        y1Var.t();
        y1Var.f51714x = p8;
        return y1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC3235l buildStandardSwoosh$lambda$44(ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation, S0 s10, MediaEntity entity, List list) {
        kotlin.jvm.internal.l.g(entity, "entity");
        MutableLiveData mutableLiveData = new MutableLiveData();
        String imageUrl = entity.getImageUrl();
        if (imageUrl != null) {
            mutableLiveData.setValue(new String[]{imageUrl});
        } else if (entity.getPersistentId() != null) {
            String[] strArr = listenNowEpoxyController.mViewModel.getLocalMLArtworkURLCache().get(new Pair(Integer.valueOf(entity.getContentType()), entity.getPersistentId()));
            entity.getTitle();
            entity.getContentType();
            entity.getPersistentId();
            if (strArr != null) {
                p042bi.n.b0(strArr, null, null, null, null, 63);
            }
            if (strArr != null) {
                mutableLiveData.setValue(strArr);
            }
        }
        String string = entity.getContentType() == 9 ? listenNowEpoxyController.mCtx.getString(com.apple.android.music.R.string.radio_station) : entity.getSubtitle();
        androidx.lifecycle.K<String[]> kCreateMLArtworkObserver = listenNowEpoxyController.createMLArtworkObserver(entity);
        entity.getTitle();
        entity.isFavorite();
        entity.isExplicit();
        w1 w1Var = new w1();
        String id2 = recommendation.getId();
        String id3 = entity.getId();
        int instanceCount = listenNowEpoxyController.getInstanceCount(recommendation, entity);
        StringBuilder sbB = A6.m.b("recommendation:", id2, ":relationship:", id3, ":");
        sbB.append(instanceCount);
        w1Var.p(sbB.toString());
        String artworkBGColor = entity.getArtworkBGColor();
        w1Var.t();
        w1Var.f51559M = artworkBGColor;
        Integer numValueOf = Integer.valueOf(entity.getContentType());
        w1Var.t();
        w1Var.f51564W = numValueOf;
        w1Var.t();
        w1Var.f51571y = mutableLiveData;
        float imageAspectRatio = entity.getImageAspectRatio();
        w1Var.t();
        w1Var.f51565X = imageAspectRatio;
        Integer numValueOf2 = Integer.valueOf(listenNowEpoxyController.mBindingComp.b(entity.toCollectionItemView(null, false)));
        w1Var.t();
        w1Var.f51560Q = numValueOf2;
        String strA = UtilsKt.a(entity);
        w1Var.t();
        w1Var.f51557H = strA;
        boolean z10 = entity.getUniversalCloudLibraryId() != null;
        w1Var.t();
        w1Var.f51558L = z10;
        String title = entity.getTitle();
        w1Var.t();
        w1Var.f51562U = title;
        boolean zIsExplicit = entity.isExplicit();
        w1Var.t();
        w1Var.f51567Z = zIsExplicit;
        boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(entity);
        w1Var.t();
        w1Var.f51566Y = zG;
        w1Var.t();
        w1Var.f51563V = string;
        w1Var.t();
        w1Var.f51568a0 = list;
        Q q2 = new Q(entity, recommendation, listenNowEpoxyController, mutableLiveData, s10, kCreateMLArtworkObserver);
        w1Var.t();
        w1Var.f51569k = q2;
        R r10 = new R(kCreateMLArtworkObserver, mutableLiveData, listenNowEpoxyController);
        w1Var.t();
        w1Var.l = r10;
        S s11 = new S(entity, listenNowEpoxyController, recommendation);
        w1Var.t();
        w1Var.f51570x = s11;
        return w1Var;
    }

    private final void buildSuperHero(Recommendation reco, Map<String, ? extends List<C4175t0<String, SocialProfile>>> badgingMap, Map<String, InflectionPoints> idToInflectionPtsMap, int index, S0 viewCtrl, boolean isMotionEnabled) {
        Relationship relationship;
        MediaEntity[] entities;
        EditorialCard editorialCard;
        String editorialArtworkImageUrl;
        String str;
        String editorialArtworkBGColor;
        String hlsVideoUrl;
        Map<String, Relationship> relationships = reco.getRelationships();
        if (relationships == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) {
            return;
        }
        reco.getId();
        reco.getTitle();
        MediaEntity mediaEntity = (MediaEntity) p042bi.n.S(entities);
        if (mediaEntity == null || (editorialCard = mediaEntity.getEditorialCard()) == null) {
            return;
        }
        String explanation = editorialCard.getExplanation();
        if (explanation == null) {
            explanation = reco.getTitle();
        }
        addSectionHeader$default(this, reco, viewCtrl, explanation, false, 8, null);
        EditorialVideo.Flavor flavor = this.mCtx.getResources().getBoolean(com.apple.android.music.R.bool.listen_now_is_super_hero_tall) ? EditorialVideo.Flavor.TALL_3x4 : EditorialVideo.Flavor.WIDE_21x9;
        EditorialVideo editorialVideo = editorialCard.getEditorialVideo(flavor);
        if (!isMotionEnabled || editorialVideo == null) {
            editorialArtworkImageUrl = editorialCard.getEditorialArtworkImageUrl(flavor.getFallbackArt());
            if (editorialArtworkImageUrl == null) {
                editorialArtworkImageUrl = mediaEntity.getEditorialArtworkImageUrl(flavor.getFallbackArt(), true);
            }
        } else {
            editorialArtworkImageUrl = editorialVideo.getPreviewFrameImageUrl();
        }
        String str2 = editorialArtworkImageUrl;
        if (!isMotionEnabled || editorialVideo == null) {
            String editorialArtworkBGColor2 = editorialCard.getEditorialArtworkBGColor(flavor.getFallbackArt());
            if (editorialArtworkBGColor2 == null) {
                editorialArtworkBGColor = mediaEntity.getEditorialArtworkBGColor(flavor.getFallbackArt(), true);
            } else {
                str = editorialArtworkBGColor2;
            }
            List<p020ai.u<String, String, String>> listB = this.mSocialBadging.b(mediaEntity, badgingMap);
            Pair<Boolean, String> pairCheckForLiveEvent = checkForLiveEvent(mediaEntity, idToInflectionPtsMap);
            Boolean first = pairCheckForLiveEvent.getFirst();
            boolean zBooleanValue = first.booleanValue();
            String second = pairCheckForLiveEvent.getSecond();
            kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
            Z z10 = new Z(f10, this, editorialCard, mediaEntity, f10, editorialCard, f10, mediaEntity);
            z10.p("recommendation:" + reco.getId() + ":relationship:" + mediaEntity.getId());
            z10.t();
            z10.f47994y = str;
            Integer numValueOf = Integer.valueOf(mediaEntity.getContentType());
            z10.t();
            z10.f47987M = numValueOf;
            z10.t();
            z10.f47993x = str2;
            hlsVideoUrl = null;
            if (isMotionEnabled && editorialVideo != null) {
                hlsVideoUrl = editorialVideo.getVideo();
            }
            z10.t();
            z10.f47985H = hlsVideoUrl;
            String caption = editorialCard.getCaption();
            z10.t();
            z10.f47986L = caption;
            boolean zHasGradient = editorialCard.hasGradient();
            z10.t();
            z10.f47988Q = zHasGradient;
            z10.t();
            z10.f47989T = first;
            z10.t();
            z10.f47990U = second;
            z10.t();
            z10.f47991V = listB;
            X x10 = new X(mediaEntity, index, reco, editorialCard, editorialVideo, this, flavor, zBooleanValue, viewCtrl);
            z10.t();
            z10.f47992k = x10;
            Y y10 = new Y(mediaEntity, reco, index, editorialCard, editorialVideo);
            z10.t();
            z10.l = y10;
            add(z10);
        }
        editorialArtworkBGColor = editorialVideo.getPreviewFrameArtworkBGColor();
        str = editorialArtworkBGColor;
        List<p020ai.u<String, String, String>> listB2 = this.mSocialBadging.b(mediaEntity, badgingMap);
        Pair<Boolean, String> pairCheckForLiveEvent2 = checkForLiveEvent(mediaEntity, idToInflectionPtsMap);
        Boolean first2 = pairCheckForLiveEvent2.getFirst();
        boolean zBooleanValue2 = first2.booleanValue();
        String second2 = pairCheckForLiveEvent2.getSecond();
        kotlin.jvm.internal.F f11 = new kotlin.jvm.internal.F();
        Z z11 = new Z(f11, this, editorialCard, mediaEntity, f11, editorialCard, f11, mediaEntity);
        z11.p("recommendation:" + reco.getId() + ":relationship:" + mediaEntity.getId());
        z11.t();
        z11.f47994y = str;
        Integer numValueOf2 = Integer.valueOf(mediaEntity.getContentType());
        z11.t();
        z11.f47987M = numValueOf2;
        z11.t();
        z11.f47993x = str2;
        hlsVideoUrl = null;
        if (isMotionEnabled) {
            hlsVideoUrl = editorialVideo.getVideo();
        }
        z11.t();
        z11.f47985H = hlsVideoUrl;
        String caption2 = editorialCard.getCaption();
        z11.t();
        z11.f47986L = caption2;
        boolean zHasGradient2 = editorialCard.hasGradient();
        z11.t();
        z11.f47988Q = zHasGradient2;
        z11.t();
        z11.f47989T = first2;
        z11.t();
        z11.f47990U = second2;
        z11.t();
        z11.f47991V = listB2;
        X x11 = new X(mediaEntity, index, reco, editorialCard, editorialVideo, this, flavor, zBooleanValue2, viewCtrl);
        z11.t();
        z11.f47992k = x11;
        Y y11 = new Y(mediaEntity, reco, index, editorialCard, editorialVideo);
        z11.t();
        z11.l = y11;
        add(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean cardNeedsVideoPreparation(String currentVideoAssetUrl, String previousVideoAssetUrl, TextureView videoTexture, String cardTitle) {
        if (currentVideoAssetUrl == null || previousVideoAssetUrl != null) {
            return false;
        }
        TextureView.SurfaceTextureListener surfaceTextureListener = videoTexture.getSurfaceTextureListener();
        if (!(surfaceTextureListener instanceof Y7.d)) {
            videoTexture.addOnLayoutChangeListener(new b0(surfaceTextureListener, cardTitle, currentVideoAssetUrl, this));
            return true;
        }
        Y7.d dVar = (Y7.d) surfaceTextureListener;
        if (currentVideoAssetUrl.equals(dVar.f26792a)) {
            videoTexture.addOnLayoutChangeListener(new a0(cardTitle, currentVideoAssetUrl, this));
            return false;
        }
        SurfaceTexture surfaceTexture = videoTexture.getSurfaceTexture();
        if (surfaceTexture != null) {
            dVar.onSurfaceTextureDestroyed(surfaceTexture);
        }
        cleanupVideoForCard(videoTexture, dVar.f26794c);
        ViewTreeObserverOnPreDrawListenerC6775t.a(videoTexture, new c0(videoTexture, cardTitle, currentVideoAssetUrl, this));
        return true;
    }

    private final Pair<Boolean, String> checkForLiveEvent(MediaEntity entity, Map<String, InflectionPoints> idToInflectionPtsMap) {
        InflectionPoints inflectionPoints;
        com.apple.android.music.utils.J.a aVar;
        AirTime airTime;
        Attributes attributes = entity.getAttributes();
        String strS = null;
        boolean z10 = false;
        if (attributes == null || (airTime = attributes.getAirTime()) == null) {
            inflectionPoints = null;
        } else {
            Attributes attributes2 = entity.getAttributes();
            if (!(attributes2 != null ? kotlin.jvm.internal.l.c(attributes2.getSupportsAirTimeUpdates(), Boolean.TRUE) : false)) {
                inflectionPoints = new InflectionPoints(airTime.getStart(), airTime.getEnd(), null);
            } else if (idToInflectionPtsMap == null || (inflectionPoints = idToInflectionPtsMap.get(entity.getId())) == null) {
                String id2 = entity.getId();
                if (id2 != null) {
                    this.mInflectionPtsLookupIds.add(id2);
                } else {
                    entity.toString();
                    new Throwable().fillInStackTrace();
                }
                inflectionPoints = new InflectionPoints(airTime.getStart(), airTime.getEnd(), null);
            } else if (this.mInflectionPtRefreshRequested && inflectionPoints.isDirty(false)) {
                String id3 = entity.getId();
                if (id3 != null) {
                    this.mInflectionPtsLookupIds.add(id3);
                } else {
                    entity.toString();
                    new Throwable().fillInStackTrace();
                }
            } else {
                entity.getId();
            }
        }
        if (inflectionPoints == null) {
            return new Pair<>(Boolean.FALSE, null);
        }
        try {
            Date startTime = inflectionPoints.getStartTime();
            Date endTime = inflectionPoints.getEndTime();
            Date date = new Date();
            boolean z11 = true;
            if (inflectionPoints.isLive()) {
                try {
                    String id4 = entity.getId();
                    if (id4 != null) {
                        this.mUpcomingLiveEvents.add(new p020ai.u<>(id4, EnumC3728d.END, endTime));
                        this.mUpcomingLiveEvents.size();
                        p042bi.v.j0(this.mUpcomingLiveEvents, null, null, null, null, 63);
                    }
                    z10 = true;
                } catch (Exception unused) {
                    z10 = true;
                    inflectionPoints.getStart();
                    inflectionPoints.getEnd();
                }
            } else if (inflectionPoints.isUpcoming()) {
                long days = TimeUnit.MILLISECONDS.toDays(startTime.getTime() - date.getTime());
                if (days == 0) {
                    aVar = com.apple.android.music.utils.J.a.SHORT_TIME;
                } else {
                    if (1 <= days && days < 8) {
                        aVar = com.apple.android.music.utils.J.a.SHORT_DAY_AND_TIME;
                    } else {
                        if (8 > days || days > Long.MAX_VALUE) {
                            z11 = false;
                        }
                        aVar = z11 ? com.apple.android.music.utils.J.a.MONTH_AND_DAY : null;
                    }
                }
                strS = aVar != null ? com.apple.android.music.utils.J.s(this.mCtx, startTime, aVar, null) : null;
                String id5 = entity.getId();
                if (id5 != null) {
                    this.mUpcomingLiveEvents.add(new p020ai.u<>(id5, EnumC3728d.START, startTime));
                    this.mUpcomingLiveEvents.add(new p020ai.u<>(id5, EnumC3728d.END, endTime));
                    this.mUpcomingLiveEvents.size();
                    p042bi.v.j0(this.mUpcomingLiveEvents, null, null, null, null, 63);
                }
            } else {
                entity.getId();
                this.mUpcomingLiveEvents.size();
                p042bi.v.j0(this.mUpcomingLiveEvents, null, null, null, null, 63);
                inflectionPoints.invalidate();
            }
        } catch (Exception unused2) {
        }
        return new Pair<>(Boolean.valueOf(z10), strS);
    }

    private final <T extends AbstractC3245w<?>, S extends ViewDataBinding> void checkToAnimateLiveBadging(T currentModel, T previouslyBoundModel, S binding) {
        r1 r1Var;
        String str;
        String str2;
        String str3;
        N0 n10;
        String str4;
        String str5;
        String str6;
        M0 m10;
        String str7;
        String str8;
        String str9;
        if ((currentModel instanceof M0) && (previouslyBoundModel instanceof M0) && (binding instanceof AbstractC6233zb)) {
            M0 m11 = (M0) previouslyBoundModel;
            String str10 = m11.f38097d0;
            if (str10 != null && str10.length() > 0 && ((M0) currentModel).f38096c0) {
                AbstractC6233zb abstractC6233zb = (AbstractC6233zb) binding;
                abstractC6233zb.f74066h0.f69756X.setText(m11.f38097d0);
                View liveBadge = abstractC6233zb.f74062d0;
                kotlin.jvm.internal.l.f(liveBadge, "liveBadge");
                CustomTextView upcomingText = abstractC6233zb.f74066h0.f69756X;
                kotlin.jvm.internal.l.f(upcomingText, "upcomingText");
                animateLiveBadgingTransition(liveBadge, upcomingText);
                return;
            }
            if (m11.f38096c0 && (str9 = ((M0) currentModel).f38097d0) != null && str9.length() > 0) {
                AbstractC6233zb abstractC6233zb2 = (AbstractC6233zb) binding;
                CustomTextView upcomingText2 = abstractC6233zb2.f74066h0.f69756X;
                kotlin.jvm.internal.l.f(upcomingText2, "upcomingText");
                View liveBadge2 = abstractC6233zb2.f74062d0;
                kotlin.jvm.internal.l.f(liveBadge2, "liveBadge");
                animateLiveBadgingTransition(upcomingText2, liveBadge2);
                return;
            }
            if (m11.f38096c0 && !((M0) currentModel).f38096c0) {
                View liveBadge3 = ((AbstractC6233zb) binding).f74062d0;
                kotlin.jvm.internal.l.f(liveBadge3, "liveBadge");
                animateLiveBadgingExpiration(liveBadge3);
                return;
            }
            String str11 = m11.f38097d0;
            if (str11 != null && str11.length() > 0 && ((str8 = ((M0) currentModel).f38097d0) == null || str8.length() == 0)) {
                AbstractC6233zb abstractC6233zb3 = (AbstractC6233zb) binding;
                abstractC6233zb3.f74066h0.f69756X.setText(m11.f38097d0);
                CustomTextView upcomingText3 = abstractC6233zb3.f74066h0.f69756X;
                kotlin.jvm.internal.l.f(upcomingText3, "upcomingText");
                animateLiveBadgingExpiration(upcomingText3);
                return;
            }
            String str12 = m11.f38097d0;
            if (str12 == null || (str7 = (m10 = (M0) currentModel).f38097d0) == null || str12.equals(str7)) {
                return;
            }
            CustomTextView upcomingText4 = ((AbstractC6233zb) binding).f74066h0.f69756X;
            kotlin.jvm.internal.l.f(upcomingText4, "upcomingText");
            String str13 = m11.f38097d0;
            kotlin.jvm.internal.l.f(str13, "upcomingTime(...)");
            String str14 = m10.f38097d0;
            kotlin.jvm.internal.l.f(str14, "upcomingTime(...)");
            animateLiveBadgingUpdate(upcomingText4, str13, str14);
            return;
        }
        if ((currentModel instanceof N0) && (previouslyBoundModel instanceof N0) && (binding instanceof Bb)) {
            N0 n11 = (N0) previouslyBoundModel;
            String str15 = n11.f38122d0;
            if (str15 != null && str15.length() > 0 && ((N0) currentModel).f38120b0.booleanValue()) {
                Bb bb2 = (Bb) binding;
                bb2.f69642k0.f69756X.setText(n11.f38122d0);
                View liveBadge4 = bb2.f69638g0;
                kotlin.jvm.internal.l.f(liveBadge4, "liveBadge");
                CustomTextView upcomingText5 = bb2.f69642k0.f69756X;
                kotlin.jvm.internal.l.f(upcomingText5, "upcomingText");
                animateLiveBadgingTransition(liveBadge4, upcomingText5);
                return;
            }
            if (n11.f38120b0.booleanValue() && (str6 = ((N0) currentModel).f38122d0) != null && str6.length() > 0) {
                Bb bb3 = (Bb) binding;
                CustomTextView upcomingText6 = bb3.f69642k0.f69756X;
                kotlin.jvm.internal.l.f(upcomingText6, "upcomingText");
                View liveBadge5 = bb3.f69638g0;
                kotlin.jvm.internal.l.f(liveBadge5, "liveBadge");
                animateLiveBadgingTransition(upcomingText6, liveBadge5);
                return;
            }
            if (n11.f38120b0.booleanValue() && !((N0) currentModel).f38120b0.booleanValue()) {
                View liveBadge6 = ((Bb) binding).f69638g0;
                kotlin.jvm.internal.l.f(liveBadge6, "liveBadge");
                animateLiveBadgingExpiration(liveBadge6);
                return;
            }
            String str16 = n11.f38122d0;
            if (str16 != null && str16.length() > 0 && ((str5 = ((N0) currentModel).f38122d0) == null || str5.length() == 0)) {
                Bb bb4 = (Bb) binding;
                bb4.f69642k0.f69756X.setText(n11.f38122d0);
                CustomTextView upcomingText7 = bb4.f69642k0.f69756X;
                kotlin.jvm.internal.l.f(upcomingText7, "upcomingText");
                animateLiveBadgingExpiration(upcomingText7);
                return;
            }
            String str17 = n11.f38122d0;
            if (str17 == null || (str4 = (n10 = (N0) currentModel).f38122d0) == null || str17.equals(str4)) {
                return;
            }
            CustomTextView upcomingText8 = ((Bb) binding).f69642k0.f69756X;
            kotlin.jvm.internal.l.f(upcomingText8, "upcomingText");
            String str18 = n11.f38122d0;
            kotlin.jvm.internal.l.f(str18, "upcomingTime(...)");
            String str19 = n10.f38122d0;
            kotlin.jvm.internal.l.f(str19, "upcomingTime(...)");
            animateLiveBadgingUpdate(upcomingText8, str18, str19);
            return;
        }
        if (!(currentModel instanceof r1) || !(previouslyBoundModel instanceof r1) || !(binding instanceof AbstractC6100re)) {
            String unused = TAG;
            Class<?> cls = currentModel.getClass();
            kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
            h3.b(cls).i();
            h3.b(previouslyBoundModel.getClass()).i();
            h3.b(binding.getClass()).i();
            new Throwable().fillInStackTrace();
            return;
        }
        r1 r1Var2 = (r1) previouslyBoundModel;
        String str20 = r1Var2.f47990U;
        if (str20 != null && str20.length() > 0 && ((r1) currentModel).f47989T.booleanValue()) {
            AbstractC6100re abstractC6100re = (AbstractC6100re) binding;
            abstractC6100re.f73397d0.f69756X.setText(r1Var2.f47990U);
            View liveBadge7 = abstractC6100re.f73394a0;
            kotlin.jvm.internal.l.f(liveBadge7, "liveBadge");
            CustomTextView upcomingText9 = abstractC6100re.f73397d0.f69756X;
            kotlin.jvm.internal.l.f(upcomingText9, "upcomingText");
            animateLiveBadgingTransition(liveBadge7, upcomingText9);
            return;
        }
        if (r1Var2.f47989T.booleanValue() && (str3 = ((r1) currentModel).f47990U) != null && str3.length() > 0) {
            AbstractC6100re abstractC6100re2 = (AbstractC6100re) binding;
            CustomTextView upcomingText10 = abstractC6100re2.f73397d0.f69756X;
            kotlin.jvm.internal.l.f(upcomingText10, "upcomingText");
            View liveBadge8 = abstractC6100re2.f73394a0;
            kotlin.jvm.internal.l.f(liveBadge8, "liveBadge");
            animateLiveBadgingTransition(upcomingText10, liveBadge8);
            return;
        }
        if (r1Var2.f47989T.booleanValue() && !((r1) currentModel).f47989T.booleanValue()) {
            View liveBadge9 = ((AbstractC6100re) binding).f73394a0;
            kotlin.jvm.internal.l.f(liveBadge9, "liveBadge");
            animateLiveBadgingExpiration(liveBadge9);
            return;
        }
        String str21 = r1Var2.f47990U;
        if (str21 != null && str21.length() > 0 && ((str2 = ((r1) currentModel).f47990U) == null || str2.length() == 0)) {
            AbstractC6100re abstractC6100re3 = (AbstractC6100re) binding;
            abstractC6100re3.f73397d0.f69756X.setText(r1Var2.f47990U);
            CustomTextView upcomingText11 = abstractC6100re3.f73397d0.f69756X;
            kotlin.jvm.internal.l.f(upcomingText11, "upcomingText");
            animateLiveBadgingExpiration(upcomingText11);
            return;
        }
        String str22 = r1Var2.f47990U;
        if (str22 == null || (str = (r1Var = (r1) currentModel).f47990U) == null || str22.equals(str)) {
            return;
        }
        CustomTextView upcomingText12 = ((AbstractC6100re) binding).f73397d0.f69756X;
        kotlin.jvm.internal.l.f(upcomingText12, "upcomingText");
        String str23 = r1Var2.f47990U;
        kotlin.jvm.internal.l.f(str23, "upcomingTime(...)");
        String str24 = r1Var.f47990U;
        kotlin.jvm.internal.l.f(str24, "upcomingTime(...)");
        animateLiveBadgingUpdate(upcomingText12, str23, str24);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cleanupVideoForCard(TextureView videoTexture, ComponentRenderEvent compEvent) {
        TextureView.SurfaceTextureListener surfaceTextureListener = videoTexture.getSurfaceTextureListener();
        Y7.d dVar = surfaceTextureListener instanceof Y7.d ? (Y7.d) surfaceTextureListener : null;
        if (dVar != null) {
            dVar.e();
            videoTexture.setSurfaceTextureListener(null);
            if (compEvent != null) {
                com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                compEvent.collectData();
                com.apple.android.music.metrics.f.f().d(compEvent);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p308oi.p countDownToLiveEvent_delegate$lambda$2(androidx.lifecycle.C c10, ListenNowEpoxyController listenNowEpoxyController) {
        return new X0(new kotlin.jvm.internal.F(), E.a.g(c10), new F7.r(listenNowEpoxyController, 9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit countDownToLiveEvent_delegate$lambda$2$lambda$1(ListenNowEpoxyController listenNowEpoxyController, p020ai.u event) {
        kotlin.jvm.internal.l.g(event, "event");
        EnumC3728d enumC3728d = EnumC3728d.END;
        B b10 = event.f29120b;
        if (b10 == enumC3728d) {
            Objects.toString(b10);
            event.toString();
            listenNowEpoxyController.mViewModel.invalidateLiveEventInflectionPoints((String) event.f29119a);
        }
        Objects.toString(b10);
        event.toString();
        listenNowEpoxyController.mViewModel.notifyRecommendationsUpdated();
        return Unit.f62964a;
    }

    private final androidx.lifecycle.K<String[]> createMLArtworkObserver(final MediaEntity entity) {
        if (entity.getPersistentId() != null) {
            return new androidx.lifecycle.K() { // from class: com.apple.android.music.listennow.g
                @Override // androidx.lifecycle.K
                public final void onChanged(Object obj) {
                    ListenNowEpoxyController.createMLArtworkObserver$lambda$51(this.f45230a, entity, (String[]) obj);
                }
            };
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createMLArtworkObserver$lambda$51(ListenNowEpoxyController listenNowEpoxyController, MediaEntity mediaEntity, String[] strArr) {
        if (strArr != null) {
            listenNowEpoxyController.mViewModel.getLocalMLArtworkURLCache().put(new Pair<>(Integer.valueOf(mediaEntity.getContentType()), mediaEntity.getPersistentId()), strArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p308oi.l debouncedLookupInflectionPoints_delegate$lambda$0(androidx.lifecycle.C c10, ListenNowEpoxyController listenNowEpoxyController) {
        return new V0(new kotlin.jvm.internal.F(), E.a.g(c10), AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS, new d0(1, listenNowEpoxyController, ListenNowEpoxyController.class, "lookupInflectionPoints", "lookupInflectionPoints(Ljava/util/Set;)V", 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getChinAccessibilitySubtitle(Playlist playlist) {
        Attributes attributes = playlist.getAttributes();
        if (!"personal-mix".equals(attributes != null ? attributes.getPlaylistType() : null)) {
            Attributes attributes2 = playlist.getAttributes();
            if (!Link.FEATURE_REPLAY.equals(attributes2 != null ? attributes2.getPlaylistType() : null)) {
                Attributes attributes3 = playlist.getAttributes();
                if (!(attributes3 != null ? kotlin.jvm.internal.l.c(attributes3.getIsChart(), Boolean.TRUE) : false)) {
                    return getChinSubtitle(playlist);
                }
            }
        }
        return p042bi.n.b0(new String[]{playlist.getTitle(), getChinSubtitle(playlist)}, " ", null, null, new Nj.B(5), 30);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getChinAccessibilitySubtitle$lambda$140(String str) {
        return (str == null || str.length() == 0) ? "" : str;
    }

    private final String getChinDescription(Playlist playlist) {
        return null;
    }

    private final String getChinSubtitle(Playlist playlist) {
        return playlist.isFavoritePlaylist() ? playlist.getSubtitle() : playlist.getDescription();
    }

    private final String getChinTitle(Playlist playlist) {
        Attributes attributes = playlist.getAttributes();
        if ("personal-mix".equals(attributes != null ? attributes.getPlaylistType() : null)) {
            return null;
        }
        Attributes attributes2 = playlist.getAttributes();
        if (Link.FEATURE_REPLAY.equals(attributes2 != null ? attributes2.getPlaylistType() : null)) {
            return null;
        }
        Attributes attributes3 = playlist.getAttributes();
        if (attributes3 != null ? kotlin.jvm.internal.l.c(attributes3.getIsChart(), Boolean.TRUE) : false) {
            return null;
        }
        return playlist.getTitle();
    }

    private final C3727c getConcertTooltipConfig(Recommendation recommendation) {
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity mediaEntity;
        Attributes attributes;
        p020ai.t tVar = p223ka.d.f62653a;
        String strC = p202ja.r.c();
        if (strC.length() <= 0) {
            strC = null;
        }
        Map<String, Relationship> relationships = recommendation.getRelationships();
        EditorialNotes editorialNotes = (relationships == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null || (mediaEntity = (MediaEntity) p042bi.n.S(entities)) == null || (attributes = mediaEntity.getAttributes()) == null) ? null : attributes.getEditorialNotes();
        if (editorialNotes == null) {
            return null;
        }
        String name = editorialNotes.getName();
        String str = editorialNotes.getShort();
        String tagline = editorialNotes.getTagline();
        if (name == null || Gj.A.Q(name) || str == null || Gj.A.Q(str) || tagline == null || Gj.A.Q(tagline)) {
            return null;
        }
        return new C3727c(strC, name, str, tagline);
    }

    private final p308oi.p<Long, p020ai.u<String, ? extends EnumC3728d, ? extends Date>, Unit> getCountDownToLiveEvent() {
        return (p308oi.p) this.countDownToLiveEvent.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p308oi.l<Set<String>, Unit> getDebouncedLookupInflectionPoints() {
        return (p308oi.l) this.debouncedLookupInflectionPoints.getValue();
    }

    private final int getInstanceCount(MediaEntity recommendation, MediaEntity entity) {
        String strD = A.c.d(recommendation.getId(), entity.getId());
        Integer num = this.duplicateIds.get(strD);
        if (num == null) {
            num = 0;
        }
        int iIntValue = num.intValue() + 1;
        this.duplicateIds.put(strD, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    private final Ah.a getMCompDisposable() {
        return (Ah.a) this.mCompDisposable.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set<RecyclerView> getMImpressionRecyclerViews() {
        return (Set) this.mImpressionRecyclerViews.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set<String> getMRecommendationsToRefresh() {
        return (Set) this.mRecommendationsToRefresh.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set<String> getMRemovedRecommendedFriendIds() {
        return (Set) this.mRemovedRecommendedFriendIds.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Xa.c getMSocialHelper() {
        return (Xa.c) this.mSocialHelper.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<NavigableSet<p020ai.u<String, EnumC3728d, Date>>> getMUpcomingEventsLiveData() {
        return (MutableLiveData) this.mUpcomingEventsLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getMetricsKind(MediaEntity mediaEntity) {
        if (mediaEntity.getContentType() != 30) {
            return mediaEntity.getKind();
        }
        N8.c.C0128c c0128c = N8.c.Companion;
        int contentType = mediaEntity.getContentType();
        c0128c.getClass();
        return N8.c.C0128c.a(contentType);
    }

    private final String getPowerSwooshSubtitle(MediaEntity mediaEntity) {
        EditorialNotes editorialNotes;
        Description description;
        String standard;
        if (!(mediaEntity instanceof RadioStation)) {
            return mediaEntity.getSubtitle();
        }
        Attributes attributes = mediaEntity.getAttributes();
        if (attributes != null && (description = attributes.getDescription()) != null && (standard = description.getStandard()) != null) {
            return standard;
        }
        Attributes attributes2 = mediaEntity.getAttributes();
        if (attributes2 == null || (editorialNotes = attributes2.getEditorialNotes()) == null) {
            return null;
        }
        return editorialNotes.getShort();
    }

    private final S0 getViewController(Context ctx, MediaEntity parent) {
        C3492t0 c3492t0 = new C3492t0(ctx, null);
        c3492t0.f41771W = parent;
        return c3492t0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleTooltipDismiss() {
        Boolean bool;
        synchronized (p202ja.r.f60901a) {
            bool = Boolean.TRUE;
            p202ja.r.f60916q = bool;
            Unit unit = Unit.f62964a;
        }
        p202ja.r.f().h(p202ja.r.f60913n, bool);
        this.mViewModel.notifyRecommendationsUpdated();
    }

    private final boolean hasExplanations(Recommendation recommendation) {
        Display display;
        String[] decorations;
        Attributes attributes = recommendation.getAttributes();
        if (attributes != null && (display = attributes.getDisplay()) != null && (decorations = display.getDecorations()) != null) {
            for (String str : decorations) {
                if (Recommendation.DisplayDecoration.EXPLANATION.equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void listenToMediaLibraryState() {
        getMCompDisposable().d();
        e0 e0Var = new e0();
        String str = TAG;
        Kh.o oVarL = F9.o.l(null, e0Var);
        J3.E e10 = new J3.E(4);
        str.getClass();
        Hh.i iVarJ = oVarL.j(e10, new D0().a());
        getMCompDisposable().c(e0Var);
        getMCompDisposable().c(iVarJ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logRecommendationImpression(Recommendation reco, int index, N8.c.b seeAllImpression) {
        N8.d dVar;
        N8.c.b bVarC = com.apple.android.music.metrics.c.c(reco, null, index, "shelf", null, null, 112);
        bVarC.f13245n = reco.getRecommendationId();
        N8.d dVar2 = this.impressionLogger;
        if (dVar2 != null) {
            dVar2.k(bVarC.a(), null);
        }
        if (seeAllImpression == null || (dVar = this.impressionLogger) == null) {
            return;
        }
        dVar.k(seeAllImpression.a(), reco.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void lookupInflectionPoints(Set<String> ids) {
        Map<String, InflectionPoints> map;
        this.mInflectionPtRefreshRequested = false;
        Set<String> set = ids;
        if (set.isEmpty()) {
            return;
        }
        Set<String> set2 = ids;
        p042bi.v.j0(set2, null, null, null, null, 63);
        com.apple.android.music.common.T0<Map<String, InflectionPoints>> value = this.mViewModel.getLiveEventInflectionPointsLiveResult().getValue();
        if (value != null && (map = value.f40704c) != null) {
            Iterator<String> it = ids.iterator();
            while (it.hasNext()) {
                InflectionPoints inflectionPoints = map.get(it.next());
                if (inflectionPoints != null && !inflectionPoints.isDirty(true)) {
                    it.remove();
                }
            }
        }
        if (set.isEmpty()) {
            return;
        }
        p042bi.v.j0(set2, null, null, null, null, 63);
        this.mViewModel.lookupInflectionPoints(p042bi.v.R0(set2));
        ids.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ah.a mCompDisposable_delegate$lambda$8() {
        return new Ah.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set mImpressionRecyclerViews_delegate$lambda$9() {
        return new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set mRecommendationsToRefresh_delegate$lambda$7() {
        return new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set mRemovedRecommendedFriendIds_delegate$lambda$11() {
        return new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Xa.c mSocialHelper_delegate$lambda$10() {
        return new Xa.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData mUpcomingEventsLiveData_delegate$lambda$6(androidx.lifecycle.C c10, final ListenNowEpoxyController listenNowEpoxyController) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.observe(c10, new androidx.lifecycle.K() { // from class: com.apple.android.music.listennow.h
            @Override // androidx.lifecycle.K
            public final void onChanged(Object obj) {
                ListenNowEpoxyController.mUpcomingEventsLiveData_delegate$lambda$6$lambda$5$lambda$4(this.f45232a, (NavigableSet) obj);
            }
        });
        return mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void mUpcomingEventsLiveData_delegate$lambda$6$lambda$5$lambda$4(ListenNowEpoxyController listenNowEpoxyController, NavigableSet updatedSet) {
        kotlin.jvm.internal.l.g(updatedSet, "updatedSet");
        boolean z10 = false;
        while (!z10) {
            p020ai.u<String, ? extends EnumC3728d, ? extends Date> uVar = (p020ai.u) updatedSet.pollFirst();
            if (uVar == null) {
                return;
            }
            long time = ((Date) uVar.f29121c).getTime() - System.currentTimeMillis();
            long j10 = time / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            timeUnit.toMinutes(time);
            Objects.toString(uVar.f29120b);
            uVar.toString();
            updatedSet.size();
            NavigableSet navigableSet = updatedSet;
            p042bi.v.j0(navigableSet, null, null, null, null, 63);
            if (time >= 0) {
                listenNowEpoxyController.getCountDownToLiveEvent().invoke(Long.valueOf(time), uVar);
                z10 = true;
            } else {
                timeUnit.toMinutes(time);
                uVar.toString();
            }
            updatedSet = navigableSet;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComponentRenderEvent prepareVideoForCard(String videoAssetUrl, TextureView videoTexture, String cardTitle, String entityId, String eventLocationType) {
        if (videoAssetUrl == null) {
            return null;
        }
        ComponentRenderEvent componentRenderEvent = new ComponentRenderEvent(entityId, eventLocationType);
        componentRenderEvent.setComponentPlaceholderAppearTime(System.currentTimeMillis());
        Y7.d dVar = new Y7.d(videoAssetUrl, this.mMotionMgrRegistry, componentRenderEvent, cardTitle, 48);
        U5.G g10 = new U5.G(dVar, 4);
        if (videoTexture.getWidth() > 0 && videoTexture.getHeight() > 0) {
            g10.invoke(videoTexture);
        } else if (!videoTexture.isLaidOut() || videoTexture.isLayoutRequested()) {
            videoTexture.addOnLayoutChangeListener(new i0(videoTexture, dVar, g10));
        } else if (videoTexture.getSurfaceTextureListener() == dVar) {
            g10.invoke(videoTexture);
        }
        videoTexture.setSurfaceTextureListener(dVar);
        SurfaceTexture surfaceTexture = videoTexture.getSurfaceTexture();
        if (surfaceTexture != null) {
            dVar.d(surfaceTexture);
        }
        return componentRenderEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepareVideoForCard$lambda$131$lambda$128(Y7.d dVar, View view) {
        kotlin.jvm.internal.l.g(view, "<this>");
        dVar.f(view.getWidth(), view.getHeight());
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshInflectionPoints() {
        Map<String, InflectionPoints> map;
        this.mInflectionPtRefreshRequested = true;
        com.apple.android.music.common.T0<Map<String, InflectionPoints>> value = this.mViewModel.getLiveEventInflectionPointsLiveResult().getValue();
        if (value == null || (map = value.f40704c) == null) {
            this.mInflectionPtRefreshRequested = false;
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry<String, InflectionPoints> entry : map.entrySet()) {
            if (entry.getValue().isDirty(false)) {
                linkedHashSet.add(entry.getKey());
            }
        }
        if (linkedHashSet.isEmpty()) {
            this.mInflectionPtRefreshRequested = false;
        } else {
            p042bi.v.j0(linkedHashSet, null, null, null, null, 63);
            getDebouncedLookupInflectionPoints().invoke(linkedHashSet);
        }
    }

    private final void superHeroContainerA(com.airbnb.epoxy.X x10, p308oi.l<Object, Unit> lVar, p308oi.l<? super AbstractC3235l.a, Unit> lVar2, p308oi.l<? super AbstractC3235l.a, Unit> lVar3, p308oi.q<? super AbstractC3245w<?>, ? super AbstractC3235l.a, ? super AbstractC3245w<?>, Unit> qVar) {
        j0 j0Var = new j0(lVar2, lVar3, qVar);
        lVar.invoke(j0Var);
        x10.add(j0Var);
    }

    @Override // com.apple.android.music.common.recyclerview.Typed6EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(List<? extends Recommendation> list, SocialProfile socialProfile, Map<String, ? extends List<? extends C4175t0<? extends String, SocialProfile>>> map, Map<String, ? extends InflectionPoints> map2, BaseCollectionItemView baseCollectionItemView, C3752b c3752b) {
        buildModels2(list, socialProfile, (Map<String, ? extends List<C4175t0<String, SocialProfile>>>) map, (Map<String, InflectionPoints>) map2, baseCollectionItemView, c3752b);
    }

    public final N8.d getImpressionLogger() {
        return this.impressionLogger;
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        removeModelBuildListener(this.mModelBuildLstnr);
        h0 h0Var = new h0();
        addModelBuildListener(h0Var);
        this.mModelBuildLstnr = h0Var;
        this.mParentVisibilityTracker.c(recyclerView);
        this.mParentVisibilityTracker.a(recyclerView);
        N8.d dVar = this.impressionLogger;
        if (dVar != null) {
            dVar.a(recyclerView);
        } else {
            getMImpressionRecyclerViews().add(recyclerView);
        }
        recyclerView.removeOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
        recyclerView.addOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
        RecyclerView.n layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.f33095b0 = true;
        }
    }

    @Override // com.airbnb.epoxy.r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        removeModelBuildListener(this.mModelBuildLstnr);
        this.mModelBuildLstnr = null;
        this.mParentVisibilityTracker.c(recyclerView);
        getMCompDisposable().d();
        N8.d dVar = this.impressionLogger;
        if (dVar != null) {
            dVar.m(recyclerView);
        } else {
            getMImpressionRecyclerViews().remove(recyclerView);
        }
        recyclerView.removeOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
    }

    @Override // com.airbnb.epoxy.r
    public void onExceptionSwallowed(RuntimeException exception) {
        kotlin.jvm.internal.l.g(exception, "exception");
        super.onExceptionSwallowed(exception);
    }

    public final void onListenNowTabShown() {
        refreshInflectionPoints();
    }

    public final void pauseMotion() {
        this.mMotionMgrRegistry.c();
    }

    public final void restartMotion() {
        this.mEpoxyVisRegistry.a();
    }

    public final void setImpressionLogger(N8.d dVar) {
        this.impressionLogger = dVar;
        Iterator<RecyclerView> it = getMImpressionRecyclerViews().iterator();
        while (it.hasNext()) {
            if (dVar != null) {
                dVar.a(it.next());
            }
            it.remove();
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0102  */
    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(List<? extends Recommendation> recommendations, SocialProfile userProfile, Map<String, ? extends List<C4175t0<String, SocialProfile>>> badgingMap, Map<String, InflectionPoints> idToInflectionPtsMap, BaseCollectionItemView upsellBanner, C3752b config) {
        S0 s10;
        boolean zBuildStandardSwoosh;
        String artworkBGColor;
        this = this;
        S0 viewController = this.getViewController(this.mCtx, null);
        if (upsellBanner != null) {
            C3610j0 c3610j0 = new C3610j0();
            c3610j0.p("banner");
            c3610j0.t();
            c3610j0.l = upsellBanner;
            C3743s c3743s = new C3743s(viewController, upsellBanner);
            c3610j0.t();
            c3610j0.f43592k = c3743s;
            this.add(c3610j0);
        }
        final boolean z10 = this.mCtx.getResources().getBoolean(com.apple.android.music.R.bool.is_tablet);
        C4193x0 c4193x0 = new C4193x0();
        c4193x0.p("header");
        String string = !z10 ? this.mCtx.getString(com.apple.android.music.R.string.listen_now) : null;
        c4193x0.t();
        c4193x0.f51687y = string;
        if (this.mCtx.getResources().getBoolean(com.apple.android.music.R.bool.listen_now_show_user_profile_badge)) {
            String imageUrl = userProfile != null ? userProfile.getImageUrl() : null;
            c4193x0.t();
            c4193x0.f51681H = imageUrl;
            if (userProfile == null || (artworkBGColor = userProfile.getArtworkBGColor()) == null) {
                artworkBGColor = "#00000000";
            }
            c4193x0.t();
            c4193x0.f51682L = artworkBGColor;
            String title = userProfile != null ? userProfile.getTitle() : null;
            c4193x0.t();
            c4193x0.f51683M = title;
            C3744t c3744t = this.new C3744t(userProfile, z10, viewController);
            c4193x0.t();
            c4193x0.f51685k = c3744t;
        } else {
            com.airbnb.epoxy.b0<C4193x0, AbstractC3235l.a> b0Var = new com.airbnb.epoxy.b0() { // from class: com.apple.android.music.listennow.c
                @Override // com.airbnb.epoxy.b0
                public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
                    ListenNowEpoxyController.buildModels$lambda$22$lambda$17(z10, (C4193x0) abstractC3245w, (AbstractC3235l.a) obj, i10);
                }
            };
            c4193x0.t();
            c4193x0.f51685k = b0Var;
        }
        C3756f c3756f = new C3756f(z10, 0);
        c4193x0.t();
        c4193x0.l = c3756f;
        this.add(c4193x0);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        boolean z11 = false;
        boolean zR = mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r() : false;
        this.mInflectionPtsLookupIds.clear();
        this.mUpcomingLiveEvents.clear();
        if (recommendations != null) {
            int i10 = 0;
            boolean z12 = false;
            for (Object obj : recommendations) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                Recommendation recommendation = (Recommendation) obj;
                String displayKind = recommendation.getDisplayKind();
                S0 viewController2 = this.getViewController(this.mCtx, recommendation);
                recommendation.getTitle();
                String str = "ShelfItem";
                if (displayKind != null) {
                    switch (displayKind.hashCode()) {
                        case -1597259960:
                            zR = zR;
                            s10 = viewController2;
                            if (displayKind.equals(Recommendation.DisplayKind.MUSIC_SOCIAL_CARD_SHELF)) {
                                this.buildRecommendedFriendsSwoosh(recommendation, i10, s10);
                            }
                            zBuildStandardSwoosh = false;
                            break;
                        case -480924520:
                            zR = zR;
                            s10 = viewController2;
                            if (displayKind.equals(Recommendation.DisplayKind.MUSIC_COVER_SHELF)) {
                                zBuildStandardSwoosh = this.buildStandardSwoosh(recommendation, badgingMap, i10, s10, zR, config != null ? config.f45217b : null);
                                zR = zR;
                                s10 = s10;
                                i10 = i10;
                            } else {
                                zBuildStandardSwoosh = false;
                            }
                            break;
                        case 7863855:
                            zR = zR;
                            s10 = viewController2;
                            if (displayKind.equals(Recommendation.DisplayKind.MUSIC_CONCERTS_EMPTY_SHELF)) {
                                this.buildInContentConcertTooltip(recommendation, i10, s10, config != null ? config.f45217b : null);
                            }
                            zBuildStandardSwoosh = false;
                            break;
                        case 588101240:
                            zR = zR;
                            s10 = viewController2;
                            if (displayKind.equals(Recommendation.DisplayKind.MUSIC_UPSELL_SHELF)) {
                                this.buildFriendsUpsell(recommendation, i10, s10);
                                str = "EditorialHero";
                            }
                            zBuildStandardSwoosh = false;
                            break;
                        case 1335902664:
                            zR = zR;
                            s10 = viewController2;
                            if (displayKind.equals(Recommendation.DisplayKind.MUSIC_CIRCLE_COVER_SHELF)) {
                                this.buildCircleCoverShelf(recommendation, i10, s10);
                            }
                            zBuildStandardSwoosh = false;
                            break;
                        case 1428345466:
                            zR = zR;
                            s10 = viewController2;
                            if (displayKind.equals(Recommendation.DisplayKind.MUSIC_SUPER_HERO_SHELF)) {
                                buildSuperHero(recommendation, badgingMap, idToInflectionPtsMap, i10, s10, config != null && config.f45216a);
                                zBuildStandardSwoosh = false;
                                str = "PosterItem";
                            } else {
                                this = this;
                                zBuildStandardSwoosh = false;
                            }
                            break;
                        case 1741406708:
                            if (displayKind.equals(Recommendation.DisplayKind.MUSIC_NOTES_HERO_SHELF)) {
                                s10 = viewController2;
                                boolean zBuildPowerSwoosh = this.buildPowerSwoosh(recommendation, badgingMap, idToInflectionPtsMap, i10, s10, zR, config != null && config.f45216a);
                                this = this;
                                zR = zR;
                                zBuildStandardSwoosh = zBuildPowerSwoosh;
                                str = "PosterItem";
                            } else {
                                this = this;
                                s10 = viewController2;
                                zBuildStandardSwoosh = false;
                            }
                            break;
                        default:
                            s10 = viewController2;
                            zBuildStandardSwoosh = false;
                            break;
                    }
                } else {
                    s10 = viewController2;
                    zBuildStandardSwoosh = false;
                }
                s10.a(str);
                s10.p(com.apple.android.music.metrics.c.d(recommendation, i10));
                z12 = z12 || zBuildStandardSwoosh;
                i10 = i11;
                zR = zR;
            }
            z11 = z12;
        }
        if (z11) {
            this.listenToMediaLibraryState();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ef A[SYNTHETIC] */
    private final boolean buildStandardSwoosh(Recommendation reco, Map<String, ? extends List<C4175t0<String, SocialProfile>>> badgingMap, int index, S0 viewCtrl, boolean isMediaLibReady, p308oi.p<? super MediaEntity, ? super List<p020ai.u<String, String, String>>, ? extends AbstractC3235l> modelCollector) {
        Relationship relationship;
        MediaEntity[] entities;
        AbstractC3235l abstractC3235lInvoke;
        N8.c.b bVarAddSectionHeader$default = addSectionHeader$default(this, reco, viewCtrl, null, false, 12, null);
        Map<String, Relationship> relationships = reco.getRelationships();
        if (relationships == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) {
            return false;
        }
        W w = new W();
        w.p("recommendation:" + reco.getId() + ":carousel");
        w.G((float) this.STANDARD_SWOOSH_ITEMS_ON_SCREEN);
        w.L(this.peek);
        w.K(new Carousel.b(this.endSpacing, this.mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.standard_swoosh_margin_top), this.endSpacing, this.mCtx.getResources().getDimensionPixelSize(com.apple.android.music.R.dimen.listen_now_standard_swoosh_margin_bottom), this.itemSpacing));
        w.E(reco.getId());
        p054c8.c registry = this.mEpoxyVisRegistry;
        kotlin.jvm.internal.l.g(registry, "registry");
        p054c8.b bVar = new p054c8.b(registry);
        bVar.f37431k = 20;
        w.H(new T(reco, index, bVarAddSectionHeader$default, bVar));
        w.I(new U(bVar));
        w.J(new V(reco, index, bVarAddSectionHeader$default));
        reco.getId();
        reco.getTitle();
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        for (MediaEntity mediaEntity : entities) {
            List<p020ai.u<String, String, String>> listB = this.mSocialBadging.b(mediaEntity, badgingMap);
            if (!C9.G.j(mediaEntity) || isMediaLibReady) {
                abstractC3235lInvoke = mediaEntity.getAttributes() != null ? modelCollector.invoke(mediaEntity, listB) : null;
                if (abstractC3235lInvoke != null) {
                    arrayList.add(abstractC3235lInvoke);
                }
            } else {
                z10 = true;
            }
            if (abstractC3235lInvoke != null) {
                arrayList.add(abstractC3235lInvoke);
            }
        }
        w.F(arrayList);
        add(w);
        return z10;
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3740p implements R0.a {
        public C3740p() {
        }

        @Override // com.apple.android.music.common.R0.a
        public final PlayerMainFragment.l c() {
            return null;
        }

        @Override // com.apple.android.music.common.R0.a
        public final void k(int i10, CollectionItemView collectionItemView) {
            if (collectionItemView instanceof p013ab.d) {
                p202ja.T0.k(true);
                ListenNowEpoxyController.this.mViewModel.notifyRecommendationsUpdated();
            }
        }

        @Override // com.apple.android.music.common.R0.a
        public final boolean r() {
            return false;
        }

        @Override // com.apple.android.music.common.R0.a
        public final boolean v() {
            return false;
        }

        @Override // com.apple.android.music.common.R0.a
        public final void o(int i10, CollectionItemView collectionItemView) {
        }
    }
}
