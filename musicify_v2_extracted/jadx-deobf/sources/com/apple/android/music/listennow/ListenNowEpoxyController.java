package com.apple.android.music.listennow;

import ai.C8535l;
import ai.C8543t;
import ai.C8544u;
import ai.InterfaceC8534k;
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
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9130B;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.InterfaceC9142L;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.utils.C9570n;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10395M;
import com.airbnb.epoxy.C10438o;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.InterfaceC10405X;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10413c0;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.airbnb.epoxy.InterfaceC10425h0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.C10547B1;
import com.apple.android.music.C10563G0;
import com.apple.android.music.C10576K1;
import com.apple.android.music.C10581M0;
import com.apple.android.music.C10583N0;
import com.apple.android.music.C10584O;
import com.apple.android.music.C12561j0;
import com.apple.android.music.C14181r1;
import com.apple.android.music.C15603v1;
import com.apple.android.music.C15624w1;
import com.apple.android.music.C15655x0;
import com.apple.android.music.C15659y1;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.InterfaceC11585S0;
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
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.C13335f;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13658f1;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.player2.C13908A0;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.search.fragments.viewpager.C14735r;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15501J;
import com.apple.android.music.utils.C15531V0;
import com.apple.android.music.utils.C15535X0;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15588t0;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.gms.internal.measurement.C17167h0;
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
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p000A.C0002c;
import p006A6.C0087m;
import p017Ah.C0135a;
import p047C3.RunnableC0488B;
import p047C3.RunnableC0518d;
import p047C3.RunnableC0520e;
import p053C9.C0584G;
import p056Cc.C0620a;
import p075D9.ViewOnClickListenerC0825b;
import p087E.C0911a;
import p116F7.C1326i;
import p116F7.C1330m;
import p116F7.C1335r;
import p118F9.C1369o;
import p138G8.C1602w;
import p149Gj.C1708A;
import p149Gj.C1709B;
import p149Gj.C1710a;
import p149Gj.C1732w;
import p157H6.C1901b;
import p167Hh.C1976i;
import p170I.C2058I0;
import p170I.C2060J0;
import p177I6.C2307t;
import p195J3.C2446B;
import p195J3.C2448C;
import p195J3.C2452E;
import p196J4.C2634T0;
import p196J4.RunnableC2794v;
import p196J4.RunnableC2800w;
import p212K.C2946C0;
import p212K.C2993a0;
import p230Kh.C3334o;
import p270Mh.C3747a;
import p274N0.C3791g;
import p282N8.C3931c;
import p282N8.C3932d;
import p292Nj.C4042B;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p298O4.C4391x;
import p383S5.RunnableC5741h;
import p388Sa.C5769F;
import p388Sa.C5770G;
import p394Sh.AbstractC6205a;
import p424U5.C6623G;
import p485X8.ViewOnClickListenerC7726i;
import p485X8.ViewOnLongClickListenerC7702S;
import p487Xa.C7753b;
import p487Xa.C7754c;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p505Y7.C7943b;
import p505Y7.TextureViewSurfaceTextureListenerC7945d;
import p550ab.C8470d;
import p567b9.C9880d;
import p579c8.C10150a;
import p579c8.C10151b;
import p579c8.C10152c;
import p679hi.InterfaceC18961a;
import p710j8.C19328B;
import p710j8.C19360w;
import p712ja.C19403T0;
import p712ja.C19422c;
import p712ja.C19458r;
import p712ja.C19460s;
import p712ja.C19462t;
import p733ka.C19874b;
import p733ka.C19876d;
import p742l2.C20117a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p829q8.AbstractC21898Bb;
import p829q8.AbstractC21924D3;
import p829q8.AbstractC22088Me;
import p829q8.AbstractC22122Oe;
import p829q8.AbstractC22183S8;
import p829q8.AbstractC22189Se;
import p829q8.AbstractC22207Tf;
import p829q8.AbstractC22313a2;
import p829q8.AbstractC22326af;
import p829q8.AbstractC22426g7;
import p829q8.AbstractC22625re;
import p829q8.AbstractC22758zb;
import p829q8.C22245W2;
import p837qi.C22829a;
import p943x2.ViewTreeObserverOnPreDrawListenerC24898t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u008a\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0002ó\u0001\b\u0007\u0018\u0000 \u0082\u00022d\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012&\u0012$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001:\u0006\u0083\u0002\u0084\u0002\u0085\u0002B5\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u0019J\u001b\u0010\u001e\u001a\u00020\u00102\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b$\u0010#J}\u0010+\u001a\u00020\u00102\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010&\u001a\u0004\u0018\u00010\u00042(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u00052\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\b\u0010)\u001a\u0004\u0018\u00010\t2\b\u0010*\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0010¢\u0006\u0004\b-\u0010\u0019J7\u00105\u001a\u0004\u0018\u0001042\u0006\u0010.\u001a\u00020\u00032\u0006\u00100\u001a\u00020/2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u00103\u001a\u000202H\u0002¢\u0006\u0004\b5\u00106Jw\u0010;\u001a\u0002022\u0006\u0010.\u001a\u00020\u00032(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u00052\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0006\u00109\u001a\u0002022\u0006\u0010:\u001a\u000202H\u0002¢\u0006\u0004\b;\u0010<Jc\u0010?\u001a\u0002022\u0006\u0010.\u001a\u00020\u00032(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u00052\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0006\u00109\u001a\u0002022\b\u0010>\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\b?\u0010@J\u0093\u0001\u0010?\u001a\u0002022\u0006\u0010.\u001a\u00020\u00032(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u00052\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0006\u00109\u001a\u00020228\u0010E\u001a4\u0012\u0004\u0012\u00020B\u0012$\u0012\"\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060C\u0018\u00010\u0002\u0012\u0004\u0012\u00020D0AH\u0002¢\u0006\u0004\b?\u0010FJ'\u0010J\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010I\u0018\u00010H2\u0006\u0010G\u001a\u00020BH\u0002¢\u0006\u0004\bJ\u0010KJ\u001f\u0010M\u001a\u0002072\u0006\u0010L\u001a\u00020B2\u0006\u0010G\u001a\u00020BH\u0002¢\u0006\u0004\bM\u0010NJo\u0010O\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u00052\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0006\u0010:\u001a\u000202H\u0002¢\u0006\u0004\bO\u0010PJ'\u0010Q\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\bQ\u0010RJ'\u0010S\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\bS\u0010RJ'\u0010T\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\bT\u0010RJ1\u0010U\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/2\b\u0010>\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\bU\u0010VJ\u0019\u0010X\u001a\u0004\u0018\u00010W2\u0006\u0010L\u001a\u00020\u0003H\u0002¢\u0006\u0004\bX\u0010YJ1\u0010\\\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u0010Z\u001a\u0002022\u0006\u00108\u001a\u0002072\b\u0010[\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u0010H\u0002¢\u0006\u0004\b^\u0010\u0019J!\u0010a\u001a\u00020/2\u0006\u0010_\u001a\u00020\u000b2\b\u0010`\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020\u0010H\u0002¢\u0006\u0004\bc\u0010\u0019J;\u0010e\u001a\u0010\u0012\u0004\u0012\u000202\u0012\u0006\u0012\u0004\u0018\u00010\u00060d2\u0006\u0010G\u001a\u00020B2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005H\u0002¢\u0006\u0004\be\u0010fJ\u001d\u0010i\u001a\u00020\u00102\f\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00060gH\u0002¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020\u0010H\u0002¢\u0006\u0004\bk\u0010\u0019JB\u0010s\u001a\u00020\u0010\"\u000e\b\u0000\u0010m\u0018\u0001*\u0006\u0012\u0002\b\u00030l\"\b\b\u0001\u0010o*\u00020n2\u0006\u0010p\u001a\u00028\u00002\u0006\u0010q\u001a\u00028\u00002\u0006\u0010r\u001a\u00028\u0001H\u0082\b¢\u0006\u0004\bs\u0010tJ\u001f\u0010x\u001a\u00020\u00102\u0006\u0010v\u001a\u00020u2\u0006\u0010w\u001a\u00020uH\u0002¢\u0006\u0004\bx\u0010yJ'\u0010~\u001a\u00020\u00102\u0006\u0010{\u001a\u00020z2\u0006\u0010|\u001a\u00020\u00062\u0006\u0010}\u001a\u00020\u0006H\u0002¢\u0006\u0004\b~\u0010\u007fJ\u001b\u0010\u0081\u0001\u001a\u00020\u00102\u0007\u0010\u0080\u0001\u001a\u00020uH\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001JI\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00012\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00062\b\u0010\u0085\u0001\u001a\u00030\u0084\u00012\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010\u0088\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J(\u0010\u008d\u0001\u001a\u00020\u00102\b\u0010\u0085\u0001\u001a\u00030\u0084\u00012\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J=\u0010\u0091\u0001\u001a\u0002022\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00062\b\u0010\u0085\u0001\u001a\u00030\u0084\u00012\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J,\u0010\u0093\u0001\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u00108\u001a\u0002072\b\u0010[\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u0016\u0010\u0095\u0001\u001a\u000202*\u00020\u0003H\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0019\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0006*\u00030\u0097\u0001H\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0019\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0006*\u00030\u0097\u0001H\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u0099\u0001J\u0019\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0006*\u00030\u0097\u0001H\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u0099\u0001J\u0018\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u0006*\u00020BH\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0019\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0006*\u00030\u0097\u0001H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u0099\u0001J\u0018\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0006*\u00020BH\u0002¢\u0006\u0006\b\u009f\u0001\u0010\u009d\u0001J\u008e\u0001\u0010©\u0001\u001a\u00020\u0010*\u00030 \u00012\u0015\u0010£\u0001\u001a\u0010\u0012\u0005\u0012\u00030¢\u0001\u0012\u0004\u0012\u00020\u00100¡\u00012\u0017\b\u0004\u0010¥\u0001\u001a\u0010\u0012\u0005\u0012\u00030¤\u0001\u0012\u0004\u0012\u00020\u00100¡\u00012\u0017\b\u0004\u0010¦\u0001\u001a\u0010\u0012\u0005\u0012\u00030¤\u0001\u0012\u0004\u0012\u00020\u00100¡\u00012+\b\u0004\u0010¨\u0001\u001a$\u0012\b\u0012\u0006\u0012\u0002\b\u00030l\u0012\u0005\u0012\u00030¤\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030l\u0012\u0004\u0012\u00020\u00100§\u0001H\u0082\b¢\u0006\u0006\b©\u0001\u0010ª\u0001R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010«\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010¬\u0001R\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010\u00ad\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010®\u0001R\u0017\u0010¯\u0001\u001a\u0002078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0017\u0010±\u0001\u001a\u0002078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010°\u0001R\u0017\u0010²\u0001\u001a\u0002078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010°\u0001R\u0017\u0010³\u0001\u001a\u0002078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010°\u0001R\u0017\u0010´\u0001\u001a\u0002078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0001\u0010°\u0001R8\u0010·\u0001\u001a\u0005\u0018\u00010µ\u00012\n\u0010¶\u0001\u001a\u0005\u0018\u00010µ\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R\u001b\u0010½\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\u0018\u0010À\u0001\u001a\u00030¿\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R&\u0010Ã\u0001\u001a\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u0002070Â\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u001d\u0010Å\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060g8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u0019\u0010Ç\u0001\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R3\u0010Í\u0001\u001a\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060g\u0012\u0004\u0012\u00020\u00100¡\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001RG\u0010Ô\u0001\u001a)\u0012\u0005\u0012\u00030Î\u0001\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030Ï\u0001\u0012\u0005\u0012\u00030Ð\u00010C\u0012\u0004\u0012\u00020\u00100A8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÑ\u0001\u0010Ê\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001RO\u0010×\u0001\u001a:\u00125\u00123\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030Ï\u0001\u0012\u0005\u0012\u00030Ð\u0001 Ö\u0001*\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030Ï\u0001\u0012\u0005\u0012\u00030Ð\u0001\u0018\u00010C0C0Õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001RB\u0010Þ\u0001\u001a$\u0012\u001f\u0012\u001d\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030Ï\u0001\u0012\u0005\u0012\u00030Ð\u00010C0Ú\u00010Ù\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÛ\u0001\u0010Ê\u0001\u001a\u0006\bÜ\u0001\u0010Ý\u0001R&\u0010â\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060g8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bß\u0001\u0010Ê\u0001\u001a\u0006\bà\u0001\u0010á\u0001R!\u0010ç\u0001\u001a\u00030ã\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bä\u0001\u0010Ê\u0001\u001a\u0006\bå\u0001\u0010æ\u0001R&\u0010ê\u0001\u001a\b\u0012\u0004\u0012\u00020 0g8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bè\u0001\u0010Ê\u0001\u001a\u0006\bé\u0001\u0010á\u0001R!\u0010ï\u0001\u001a\u00030ë\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bì\u0001\u0010Ê\u0001\u001a\u0006\bí\u0001\u0010î\u0001R&\u0010ò\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060g8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bð\u0001\u0010Ê\u0001\u001a\u0006\bñ\u0001\u0010á\u0001R\u0018\u0010ô\u0001\u001a\u00030ó\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R\u001c\u0010÷\u0001\u001a\u0005\u0018\u00010ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R\u0018\u0010ú\u0001\u001a\u00030ù\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u0018\u0010ý\u0001\u001a\u00030ü\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001R\u0018\u0010\u0080\u0002\u001a\u00030ÿ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0081\u0002¨\u0006\u0086\u0002"}, m26487d2 = {"Lcom/apple/android/music/listennow/ListenNowEpoxyController;", "Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;", "", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;", "Lcom/apple/android/music/model/BaseCollectionItemView;", "Lcom/apple/android/music/listennow/b;", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/listennow/ListenNowViewModel;", "mViewModel", "Lkotlin/Function0;", "", "onShowLocationPicker", "LXa/b;", "mSocialBadging", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowViewModel;Loi/a;LXa/b;Landroidx/lifecycle/C;)V", "pauseMotion", "()V", "restartMotion", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "exception", "onExceptionSwallowed", "(Ljava/lang/RuntimeException;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "recommendations", "userProfile", "badgingMap", "idToInflectionPtsMap", "upsellBanner", "config", "buildModels", "(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/SocialProfile;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/model/BaseCollectionItemView;Lcom/apple/android/music/listennow/b;)V", "onListenNowTabShown", "reco", "Lcom/apple/android/music/common/S0;", "viewCtrl", "headerTitle", "", "includeBottomMargin", "LN8/c$b;", "addSectionHeader", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/S0;Ljava/lang/String;Z)LN8/c$b;", "", "index", "isMediaLibReady", "isMotionEnabled", "buildPowerSwoosh", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZZ)Z", "Lj8/B;", "concertLocationSnapshot", "buildStandardSwoosh", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZLj8/B;)Z", "Lkotlin/Function2;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lai/u;", "Lcom/airbnb/epoxy/l;", "modelCollector", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZLoi/p;)Z", "entity", "Landroidx/lifecycle/K;", "", "createMLArtworkObserver", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Landroidx/lifecycle/K;", "recommendation", "getInstanceCount", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "buildSuperHero", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Ljava/util/Map;ILcom/apple/android/music/common/S0;Z)V", "buildRecommendedFriendsSwoosh", "(Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/common/S0;)V", "buildFriendsUpsell", "buildCircleCoverShelf", "buildInContentConcertTooltip", "(Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/common/S0;Lj8/B;)V", "Lcom/apple/android/music/listennow/ListenNowEpoxyController$c;", "getConcertTooltipConfig", "(Lcom/apple/android/music/mediaapi/models/Recommendation;)Lcom/apple/android/music/listennow/ListenNowEpoxyController$c;", "hasLocationSet", "seeAllImpression", "buildConcertTooltip", "(Lcom/apple/android/music/mediaapi/models/Recommendation;ZILN8/c$b;)V", "handleTooltipDismiss", "ctx", "parent", "getViewController", "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;", "listenToMediaLibraryState", "Lkotlin/Pair;", "checkForLiveEvent", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)Lkotlin/Pair;", "", "ids", "lookupInflectionPoints", "(Ljava/util/Set;)V", "refreshInflectionPoints", "Lcom/airbnb/epoxy/w;", "T", "Landroidx/databinding/ViewDataBinding;", "S", "currentModel", "previouslyBoundModel", "binding", "checkToAnimateLiveBadging", "(Lcom/airbnb/epoxy/w;Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V", "Landroid/view/View;", "appearingView", "hiddenView", "animateLiveBadgingTransition", "(Landroid/view/View;Landroid/view/View;)V", "Landroid/widget/TextView;", "updateView", "previousValue", "currentValue", "animateLiveBadgingUpdate", "(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V", "expiredView", "animateLiveBadgingExpiration", "(Landroid/view/View;)V", "videoAssetUrl", "Landroid/view/TextureView;", "videoTexture", "cardTitle", "entityId", "eventLocationType", "Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;", "prepareVideoForCard", "(Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;", "compEvent", "cleanupVideoForCard", "(Landroid/view/TextureView;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;)V", "currentVideoAssetUrl", "previousVideoAssetUrl", "cardNeedsVideoPreparation", "(Ljava/lang/String;Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;)Z", "logRecommendationImpression", "(Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;)V", "hasExplanations", "(Lcom/apple/android/music/mediaapi/models/Recommendation;)Z", "Lcom/apple/android/music/mediaapi/models/Playlist;", "getChinTitle", "(Lcom/apple/android/music/mediaapi/models/Playlist;)Ljava/lang/String;", "getChinSubtitle", "getChinDescription", "getPowerSwooshSubtitle", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "getChinAccessibilitySubtitle", "getMetricsKind", "Lcom/airbnb/epoxy/X;", "Lkotlin/Function1;", "", "modelInitializer", "Lcom/airbnb/epoxy/l$a;", "handleViewAttached", "handleViewDetached", "Lkotlin/Function3;", "handleBind", "superHeroContainerA", "(Lcom/airbnb/epoxy/X;Loi/l;Loi/l;Loi/l;Loi/q;)V", "Landroid/content/Context;", "Lcom/apple/android/music/listennow/ListenNowViewModel;", "Loi/a;", "LXa/b;", "POWER_SWOOSH_ITEMS_ON_SCREEN", "I", "STANDARD_SWOOSH_ITEMS_ON_SCREEN", "endSpacing", "itemSpacing", "peek", "LN8/d;", "logger", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "mViewLifecycleOwner", "Landroidx/lifecycle/C;", "Lq8/W2;", "mBindingComp", "Lq8/W2;", "", "duplicateIds", "Ljava/util/Map;", "mInflectionPtsLookupIds", "Ljava/util/Set;", "mInflectionPtRefreshRequested", "Z", "debouncedLookupInflectionPoints$delegate", "Lai/k;", "getDebouncedLookupInflectionPoints", "()Loi/l;", "debouncedLookupInflectionPoints", "", "Lcom/apple/android/music/listennow/ListenNowEpoxyController$d;", "Ljava/util/Date;", "countDownToLiveEvent$delegate", "getCountDownToLiveEvent", "()Loi/p;", "countDownToLiveEvent", "Ljava/util/TreeSet;", "kotlin.jvm.PlatformType", "mUpcomingLiveEvents", "Ljava/util/TreeSet;", "Landroidx/lifecycle/MutableLiveData;", "Ljava/util/NavigableSet;", "mUpcomingEventsLiveData$delegate", "getMUpcomingEventsLiveData", "()Landroidx/lifecycle/MutableLiveData;", "mUpcomingEventsLiveData", "mRecommendationsToRefresh$delegate", "getMRecommendationsToRefresh", "()Ljava/util/Set;", "mRecommendationsToRefresh", "LAh/a;", "mCompDisposable$delegate", "getMCompDisposable", "()LAh/a;", "mCompDisposable", "mImpressionRecyclerViews$delegate", "getMImpressionRecyclerViews", "mImpressionRecyclerViews", "LXa/c;", "mSocialHelper$delegate", "getMSocialHelper", "()LXa/c;", "mSocialHelper", "mRemovedRecommendedFriendIds$delegate", "getMRemovedRecommendedFriendIds", "mRemovedRecommendedFriendIds", "com/apple/android/music/listennow/ListenNowEpoxyController$f0", "mRecyclerViewAttachStateChangeListener", "Lcom/apple/android/music/listennow/ListenNowEpoxyController$f0;", "Lcom/airbnb/epoxy/c0;", "mModelBuildLstnr", "Lcom/airbnb/epoxy/c0;", "LY7/b;", "mMotionMgrRegistry", "LY7/b;", "Lc8/c;", "mEpoxyVisRegistry", "Lc8/c;", "Lcom/airbnb/epoxy/M;", "mParentVisibilityTracker", "Lcom/airbnb/epoxy/M;", "Companion", "b", "c", "d", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ListenNowEpoxyController extends Typed6EpoxyController<List<? extends Recommendation>, SocialProfile, Map<String, ? extends List<? extends C15588t0<? extends String, SocialProfile>>>, Map<String, ? extends InflectionPoints>, BaseCollectionItemView, C13181b> {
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
    private final InterfaceC8534k countDownToLiveEvent;

    /* JADX INFO: renamed from: debouncedLookupInflectionPoints$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k debouncedLookupInflectionPoints;
    private final Map<String, Integer> duplicateIds;
    private final int endSpacing;
    private C3932d impressionLogger;
    private final int itemSpacing;
    private final C22245W2 mBindingComp;

    /* JADX INFO: renamed from: mCompDisposable$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mCompDisposable;
    private final Context mCtx;
    private final C10152c mEpoxyVisRegistry;

    /* JADX INFO: renamed from: mImpressionRecyclerViews$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mImpressionRecyclerViews;
    private boolean mInflectionPtRefreshRequested;
    private final Set<String> mInflectionPtsLookupIds;
    private InterfaceC10413c0 mModelBuildLstnr;
    private final C7943b mMotionMgrRegistry;
    private final C10395M mParentVisibilityTracker;

    /* JADX INFO: renamed from: mRecommendationsToRefresh$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mRecommendationsToRefresh;
    private final ViewOnAttachStateChangeListenerC13097f0 mRecyclerViewAttachStateChangeListener;

    /* JADX INFO: renamed from: mRemovedRecommendedFriendIds$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mRemovedRecommendedFriendIds;
    private final C7753b mSocialBadging;

    /* JADX INFO: renamed from: mSocialHelper$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mSocialHelper;

    /* JADX INFO: renamed from: mUpcomingEventsLiveData$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mUpcomingEventsLiveData;
    private final TreeSet<C8544u<String, EnumC13092d, Date>> mUpcomingLiveEvents;
    private InterfaceC9131C mViewLifecycleOwner;
    private final ListenNowViewModel mViewModel;
    private final InterfaceC21222a<Unit> onShowLocationPicker;
    private final int peek;

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$A */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13060A implements InterfaceC10427i0<C10581M0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity f46098b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Recommendation f46099c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f46100d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EditorialVideo f46101e;

        public C13060A(MediaEntity mediaEntity, Recommendation recommendation, String str, EditorialVideo editorialVideo) {
            this.f46098b = mediaEntity;
            this.f46099c = recommendation;
            this.f46100d = str;
            this.f46101e = editorialVideo;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            C3932d impressionLogger;
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22758zb abstractC22758zb = viewDataBinding instanceof AbstractC22758zb ? (AbstractC22758zb) viewDataBinding : null;
            if (abstractC22758zb != null) {
                CustomTextView explanation = abstractC22758zb.f75767a0;
                if (i10 == 0) {
                    C19981l.m26524f(explanation, "explanation");
                    if (explanation.getVisibility() == 0) {
                        PorterDuff.Mode mode = PorterDuff.Mode.ADD;
                        C13658f1.m17318k(explanation);
                        return;
                    }
                    return;
                }
                if (i10 == 1) {
                    C19981l.m26524f(explanation, "explanation");
                    if (explanation.getVisibility() == 0) {
                        C13658f1.m17312e(explanation);
                        return;
                    }
                    return;
                }
                ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
                MediaEntity mediaEntity = this.f46098b;
                Recommendation recommendation = this.f46099c;
                if (i10 != 5) {
                    if (i10 == 6 && (impressionLogger = listenNowEpoxyController.getImpressionLogger()) != null) {
                        impressionLogger.m6036i(mediaEntity, recommendation.getId());
                        return;
                    }
                    return;
                }
                listenNowEpoxyController.mSocialBadging.m10231a(mediaEntity);
                C3932d impressionLogger2 = listenNowEpoxyController.getImpressionLogger();
                C3931c c3931cM6031d = impressionLogger2 != null ? impressionLogger2.m6031d(mediaEntity, recommendation.getId()) : null;
                if (c3931cM6031d != null) {
                    c3931cM6031d.m6021a();
                    return;
                }
                Object tag = abstractC22758zb.f31017d.getTag(R.id.metrics_position_index);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22758zb.f31017d, num != null ? num.intValue() : -1, "PosterItem", recommendation.getId(), null, 96);
                bVarM16932c.f13410j = mediaEntity.getExplanation();
                bVarM16932c.f13411k = this.f46100d;
                EditorialVideo editorialVideo = this.f46101e;
                bVarM16932c.f13412l = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                C3932d impressionLogger3 = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger3 != null) {
                    impressionLogger3.m6038k(bVarM16932c.m6022a(), recommendation.getId());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$B */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13061B extends C10583N0 {

        /* JADX INFO: renamed from: f0 */
        public final /* synthetic */ C19964F<ComponentRenderEvent> f46102f0;

        /* JADX INFO: renamed from: g0 */
        public final /* synthetic */ ListenNowEpoxyController f46103g0;

        /* JADX INFO: renamed from: h0 */
        public final /* synthetic */ String f46104h0;

        /* JADX INFO: renamed from: i0 */
        public final /* synthetic */ String f46105i0;

        /* JADX INFO: renamed from: j0 */
        public final /* synthetic */ MediaEntity f46106j0;

        public C13061B(C19964F<ComponentRenderEvent> c19964f, ListenNowEpoxyController listenNowEpoxyController, String str, String str2, MediaEntity mediaEntity) {
            this.f46102f0 = c19964f;
            this.f46103g0 = listenNowEpoxyController;
            this.f46104h0 = str;
            this.f46105i0 = str2;
            this.f46106j0 = mediaEntity;
        }

        /* JADX WARN: Type inference failed for: r8v4, types: [T, com.apple.android.music.figarometrics.events.ComponentRenderEvent] */
        @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final void mo14691h(AbstractC10432l.a holder, AbstractC10469w<?> abstractC10469w) {
            String str;
            String str2;
            String str3;
            C19981l.m26525g(holder, "holder");
            super.mo14691h(holder, abstractC10469w);
            ViewDataBinding viewDataBinding = holder.f38088a;
            C19981l.m26522d(viewDataBinding);
            ListenNowEpoxyController listenNowEpoxyController = this.f46103g0;
            if ((abstractC10469w instanceof C10583N0) && (viewDataBinding instanceof AbstractC21898Bb)) {
                C10583N0 c10583n0 = (C10583N0) abstractC10469w;
                String str4 = c10583n0.f38744d0;
                if (str4 != null && str4.length() > 0 && this.f38742b0.booleanValue()) {
                    AbstractC21898Bb abstractC21898Bb = (AbstractC21898Bb) viewDataBinding;
                    AbstractC21924D3 abstractC21924D3 = abstractC21898Bb.f71350k0;
                    abstractC21924D3.f71464X.setText(c10583n0.f38744d0);
                    View liveBadge = abstractC21898Bb.f71346g0;
                    C19981l.m26524f(liveBadge, "liveBadge");
                    CustomTextView upcomingText = abstractC21924D3.f71464X;
                    C19981l.m26524f(upcomingText, "upcomingText");
                    listenNowEpoxyController.animateLiveBadgingTransition(liveBadge, upcomingText);
                } else if (c10583n0.f38742b0.booleanValue() && (str3 = this.f38744d0) != null && str3.length() > 0) {
                    AbstractC21898Bb abstractC21898Bb2 = (AbstractC21898Bb) viewDataBinding;
                    CustomTextView upcomingText2 = abstractC21898Bb2.f71350k0.f71464X;
                    C19981l.m26524f(upcomingText2, "upcomingText");
                    View liveBadge2 = abstractC21898Bb2.f71346g0;
                    C19981l.m26524f(liveBadge2, "liveBadge");
                    listenNowEpoxyController.animateLiveBadgingTransition(upcomingText2, liveBadge2);
                } else if (!c10583n0.f38742b0.booleanValue() || this.f38742b0.booleanValue()) {
                    String str5 = c10583n0.f38744d0;
                    if (str5 == null || str5.length() <= 0 || !((str2 = this.f38744d0) == null || str2.length() == 0)) {
                        String str6 = c10583n0.f38744d0;
                        if (str6 != null && (str = this.f38744d0) != null && !str6.equals(str)) {
                            CustomTextView upcomingText3 = ((AbstractC21898Bb) viewDataBinding).f71350k0.f71464X;
                            C19981l.m26524f(upcomingText3, "upcomingText");
                            String str7 = c10583n0.f38744d0;
                            C19981l.m26524f(str7, "upcomingTime(...)");
                            String str8 = this.f38744d0;
                            C19981l.m26524f(str8, "upcomingTime(...)");
                            listenNowEpoxyController.animateLiveBadgingUpdate(upcomingText3, str7, str8);
                        }
                    } else {
                        AbstractC21924D3 abstractC21924D4 = ((AbstractC21898Bb) viewDataBinding).f71350k0;
                        abstractC21924D4.f71464X.setText(c10583n0.f38744d0);
                        CustomTextView upcomingText4 = abstractC21924D4.f71464X;
                        C19981l.m26524f(upcomingText4, "upcomingText");
                        listenNowEpoxyController.animateLiveBadgingExpiration(upcomingText4);
                    }
                } else {
                    View liveBadge3 = ((AbstractC21898Bb) viewDataBinding).f71346g0;
                    C19981l.m26524f(liveBadge3, "liveBadge");
                    listenNowEpoxyController.animateLiveBadgingExpiration(liveBadge3);
                }
            } else {
                String unused = ListenNowEpoxyController.TAG;
                C19966H c19966h = C19965G.f64588a;
                c19966h.mo26494b(C13061B.class).mo26515i();
                c19966h.mo26494b(abstractC10469w.getClass()).mo26515i();
                c19966h.mo26494b(viewDataBinding.getClass()).mo26515i();
                new Throwable().fillInStackTrace();
            }
            if ((abstractC10469w instanceof C10583N0) && (viewDataBinding instanceof AbstractC21898Bb)) {
                String str9 = this.f38732M;
                String str10 = ((C10583N0) abstractC10469w).f38732M;
                TextureView videoTexture = ((AbstractC21898Bb) viewDataBinding).f71351l0;
                C19981l.m26524f(videoTexture, "videoTexture");
                String str11 = this.f46105i0;
                String str12 = this.f46104h0;
                if (listenNowEpoxyController.cardNeedsVideoPreparation(str9, str10, videoTexture, str12 == null ? str11 : str12)) {
                    String unused2 = ListenNowEpoxyController.TAG;
                    String str13 = this.f38732M;
                    if (str12 == null) {
                        str12 = str11;
                    }
                    this.f46102f0.f64587a = listenNowEpoxyController.prepareVideoForCard(str13, videoTexture, str12, this.f46106j0.getId(), "PosterItem");
                }
            }
        }

        /* JADX WARN: Type inference failed for: r7v7, types: [T, com.apple.android.music.figarometrics.events.ComponentRenderEvent] */
        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public final void mo2366u(AbstractC10432l.a vh2) {
            C19981l.m26525g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f38088a;
            AbstractC21898Bb abstractC21898Bb = viewDataBinding instanceof AbstractC21898Bb ? (AbstractC21898Bb) viewDataBinding : null;
            if (abstractC21898Bb != null) {
                String str = abstractC21898Bb.f71355p0;
                TextureView videoTexture = abstractC21898Bb.f71351l0;
                C19981l.m26524f(videoTexture, "videoTexture");
                String str2 = this.f46104h0;
                if (str2 == null) {
                    str2 = this.f46105i0;
                }
                this.f46102f0.f64587a = this.f46103g0.prepareVideoForCard(str, videoTexture, str2, this.f46106j0.getId(), "PosterItem");
            }
        }

        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public final void mo10216v(AbstractC10432l.a vh2) {
            C19981l.m26525g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f38088a;
            AbstractC21898Bb abstractC21898Bb = viewDataBinding instanceof AbstractC21898Bb ? (AbstractC21898Bb) viewDataBinding : null;
            if (abstractC21898Bb != null) {
                TextureView videoTexture = abstractC21898Bb.f71351l0;
                C19981l.m26524f(videoTexture, "videoTexture");
                this.f46103g0.cleanupVideoForCard(videoTexture, this.f46102f0.f64587a);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$C */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13062C implements InterfaceC10411b0<C10583N0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public Integer f46107a;

        /* JADX INFO: renamed from: b */
        public Integer f46108b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaEntity f46109c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ListenNowEpoxyController f46110d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Recommendation f46111e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ EditorialCard f46112f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ String f46113g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ String f46114h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ EditorialVideo f46115j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f46116k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ InterfaceC11585S0 f46117l;

        public C13062C(MediaEntity mediaEntity, ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation, EditorialCard editorialCard, String str, String str2, EditorialVideo editorialVideo, boolean z10, InterfaceC11585S0 interfaceC11585S0) {
            this.f46109c = mediaEntity;
            this.f46110d = listenNowEpoxyController;
            this.f46111e = recommendation;
            this.f46112f = editorialCard;
            this.f46113g = str;
            this.f46114h = str2;
            this.f46115j = editorialVideo;
            this.f46116k = z10;
            this.f46117l = interfaceC11585S0;
        }

        /* JADX INFO: renamed from: a */
        public final void m16814a(AbstractC21898Bb abstractC21898Bb) {
            int i10;
            Integer num = this.f46107a;
            if (num != null) {
                if (TextUtils.isEmpty(abstractC21898Bb.f71358s0)) {
                    i10 = 3;
                } else {
                    i10 = num.intValue() == 1 ? 2 : 1;
                }
                abstractC21898Bb.f71348i0.setMaxLines(i10);
            }
            Integer num2 = this.f46108b;
            if (num != null && num2 != null) {
                int iIntValue = num2.intValue() + num.intValue();
                CustomTextView customTextView = abstractC21898Bb.f71339Z;
                if (iIntValue == 1) {
                    customTextView.setMaxLines(2);
                } else if (iIntValue != 2) {
                    customTextView.setVisibility(8);
                } else {
                    customTextView.setMaxLines(1);
                }
            }
            this.f46107a = null;
            this.f46108b = null;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, final int i10) {
            final C10583N0 c10583n0 = (C10583N0) abstractC10469w;
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC21898Bb abstractC21898Bb = viewDataBinding instanceof AbstractC21898Bb ? (AbstractC21898Bb) viewDataBinding : null;
            if (abstractC21898Bb != null) {
                abstractC21898Bb.f71349j0.post(new RunnableC0518d(this, 2, abstractC21898Bb));
                RunnableC0520e runnableC0520e = new RunnableC0520e(this, 4, abstractC21898Bb);
                CustomTextView customTextView = abstractC21898Bb.f71348i0;
                customTextView.post(runnableC0520e);
                final MediaEntity mediaEntity = this.f46109c;
                boolean z10 = mediaEntity instanceof Playlist;
                final ListenNowEpoxyController listenNowEpoxyController = this.f46110d;
                customTextView.setContentDescription(z10 ? listenNowEpoxyController.getChinAccessibilitySubtitle((Playlist) mediaEntity) : mediaEntity.getSubtitle());
                final Bundle bundle = new Bundle();
                bundle.putSerializable("KEY_ARTWORK_FLAVOR", Artwork.EditorialFlavor.SUPER_HERO_TALL);
                bundle.putBoolean("KEY_IS_LIVE_NOW", this.f46116k);
                final InterfaceC11585S0 interfaceC11585S0 = this.f46117l;
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.listennow.u
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        view.setTag(R.id.metrics_target_type, ClickEvent.ClickTargetType.powerSwooshItem);
                        C10583N0 c10583n1 = c10583n0;
                        view.setTag(R.id.metrics_location_heading, c10583n1 != null ? c10583n1.f38749y : null);
                        view.setTag(R.id.metrics_location_description, c10583n1 != null ? c10583n1.f38733Q : null);
                        ListenNowEpoxyController listenNowEpoxyController2 = listenNowEpoxyController;
                        MediaEntity mediaEntity2 = mediaEntity;
                        view.setTag(R.id.metrics_kind, listenNowEpoxyController2.getMetricsKind(mediaEntity2));
                        interfaceC11585S0.mo2719j(mediaEntity2, view, i10, bundle);
                    }
                };
                ConstraintLayout constraintLayout = abstractC21898Bb.f71338Y;
                constraintLayout.setOnClickListener(onClickListener);
                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.listennow.v
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        C19981l.m26522d(view);
                        return interfaceC11585S0.mo2721q(mediaEntity, view, i10, bundle);
                    }
                });
                Recommendation recommendation = this.f46111e;
                C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC21898Bb.f31017d, i10, "PosterItem", recommendation.getId(), null, 96);
                String explanation = mediaEntity.getExplanation();
                if (explanation == null) {
                    EditorialCard editorialCard = this.f46112f;
                    explanation = editorialCard != null ? editorialCard.getExplanation() : null;
                }
                bVarM16932c.f13410j = explanation;
                String str = this.f46113g;
                if (str == null) {
                    str = this.f46114h;
                }
                bVarM16932c.f13411k = str;
                EditorialVideo editorialVideo = this.f46115j;
                bVarM16932c.f13412l = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                C3932d impressionLogger = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6038k(bVarM16932c.m6022a(), recommendation.getId());
                }
                abstractC21898Bb.f31017d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$D */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13063D implements InterfaceC10425h0<C10583N0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f46118a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Recommendation f46119b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ EditorialCard f46120c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f46121d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f46122e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ListenNowEpoxyController f46123f;

        public C13063D(MediaEntity mediaEntity, Recommendation recommendation, EditorialCard editorialCard, String str, String str2, ListenNowEpoxyController listenNowEpoxyController) {
            this.f46118a = mediaEntity;
            this.f46119b = recommendation;
            this.f46120c = editorialCard;
            this.f46121d = str;
            this.f46122e = str2;
            this.f46123f = listenNowEpoxyController;
        }

        @Override // com.airbnb.epoxy.InterfaceC10425h0
        /* JADX INFO: renamed from: a */
        public final void mo4045a(AbstractC10432l abstractC10432l, AbstractC10432l.a aVar, float f10, float f11, int i10, int i11) {
            String explanation = null;
            ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
            AbstractC21898Bb abstractC21898Bb = viewDataBinding instanceof AbstractC21898Bb ? (AbstractC21898Bb) viewDataBinding : null;
            if (abstractC21898Bb != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = abstractC21898Bb.f71351l0.getSurfaceTextureListener();
                if (abstractC21898Bb.f71355p0 == null || !(surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d)) {
                    return;
                }
                if (f11 == 100.0f || f11 == 0.0f) {
                    String unused = ListenNowEpoxyController.TAG;
                    ((TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener).mo7364c();
                }
                MediaEntity mediaEntity = this.f46118a;
                Recommendation recommendation = this.f46119b;
                ListenNowEpoxyController listenNowEpoxyController = this.f46123f;
                EditorialCard editorialCard = this.f46120c;
                String str = this.f46121d;
                String str2 = this.f46122e;
                if (f11 >= 60.0f && f10 >= 99.0f) {
                    TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
                    if (!textureViewSurfaceTextureListenerC7945d.mo7364c()) {
                        textureViewSurfaceTextureListenerC7945d.mo7363b();
                        C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC21898Bb.f31017d, -1, "PosterItem", recommendation.getId(), null, 96);
                        String explanation2 = mediaEntity.getExplanation();
                        if (explanation2 != null) {
                            explanation = explanation2;
                        } else if (editorialCard != null) {
                            explanation = editorialCard.getExplanation();
                        }
                        bVarM16932c.f13410j = explanation;
                        if (str == null) {
                            str = str2;
                        }
                        bVarM16932c.f13411k = str;
                        bVarM16932c.f13412l = true;
                        bVarM16932c.f13413m = true;
                        C3932d impressionLogger = listenNowEpoxyController.getImpressionLogger();
                        if (impressionLogger != null) {
                            impressionLogger.m6038k(bVarM16932c.m6022a(), recommendation.getId());
                            return;
                        }
                        return;
                    }
                }
                if (f11 < 60.0f || f10 < 99.0f) {
                    TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d2 = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
                    if (textureViewSurfaceTextureListenerC7945d2.mo7364c()) {
                        textureViewSurfaceTextureListenerC7945d2.mo7362a();
                        C3931c.b bVarM16932c2 = C13332c.m16932c(mediaEntity, abstractC21898Bb.f31017d, -1, "PosterItem", recommendation.getId(), null, 96);
                        String explanation3 = mediaEntity.getExplanation();
                        if (explanation3 != null) {
                            explanation = explanation3;
                        } else if (editorialCard != null) {
                            explanation = editorialCard.getExplanation();
                        }
                        bVarM16932c2.f13410j = explanation;
                        if (str == null) {
                            str = str2;
                        }
                        bVarM16932c2.f13411k = str;
                        bVarM16932c2.f13412l = true;
                        bVarM16932c2.f13413m = false;
                        C3932d impressionLogger2 = listenNowEpoxyController.getImpressionLogger();
                        if (impressionLogger2 != null) {
                            impressionLogger2.m6038k(bVarM16932c2.m6022a(), recommendation.getId());
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$E */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13064E implements InterfaceC10427i0<C10583N0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity f46125b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Recommendation f46126c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EditorialCard f46127d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f46128e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f46129f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ EditorialVideo f46130g;

        public C13064E(MediaEntity mediaEntity, Recommendation recommendation, EditorialCard editorialCard, String str, String str2, EditorialVideo editorialVideo) {
            this.f46125b = mediaEntity;
            this.f46126c = recommendation;
            this.f46127d = editorialCard;
            this.f46128e = str;
            this.f46129f = str2;
            this.f46130g = editorialVideo;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            C3932d impressionLogger;
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC21898Bb abstractC21898Bb = viewDataBinding instanceof AbstractC21898Bb ? (AbstractC21898Bb) viewDataBinding : null;
            if (abstractC21898Bb != null) {
                CustomTextView explanation = abstractC21898Bb.f71342c0;
                if (i10 == 0) {
                    C19981l.m26524f(explanation, "explanation");
                    if (explanation.getVisibility() == 0) {
                        PorterDuff.Mode mode = PorterDuff.Mode.ADD;
                        C13658f1.m17318k(explanation);
                        return;
                    }
                    return;
                }
                if (i10 == 1) {
                    C19981l.m26524f(explanation, "explanation");
                    if (explanation.getVisibility() == 0) {
                        C13658f1.m17312e(explanation);
                        return;
                    }
                    return;
                }
                ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
                MediaEntity mediaEntity = this.f46125b;
                Recommendation recommendation = this.f46126c;
                if (i10 != 5) {
                    if (i10 == 6 && (impressionLogger = listenNowEpoxyController.getImpressionLogger()) != null) {
                        impressionLogger.m6036i(mediaEntity, recommendation.getId());
                        return;
                    }
                    return;
                }
                listenNowEpoxyController.mSocialBadging.m10231a(mediaEntity);
                C3932d impressionLogger2 = listenNowEpoxyController.getImpressionLogger();
                C3931c c3931cM6031d = impressionLogger2 != null ? impressionLogger2.m6031d(mediaEntity, recommendation.getId()) : null;
                if (c3931cM6031d != null) {
                    c3931cM6031d.m6021a();
                    return;
                }
                Object tag = abstractC21898Bb.f31017d.getTag(R.id.metrics_position_index);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC21898Bb.f31017d, num != null ? num.intValue() : -1, "PosterItem", recommendation.getId(), null, 96);
                String explanation2 = mediaEntity.getExplanation();
                if (explanation2 == null) {
                    EditorialCard editorialCard = this.f46127d;
                    explanation2 = editorialCard != null ? editorialCard.getExplanation() : null;
                }
                bVarM16932c.f13410j = explanation2;
                String str = this.f46128e;
                if (str == null) {
                    str = this.f46129f;
                }
                bVarM16932c.f13411k = str;
                EditorialVideo editorialVideo = this.f46130g;
                bVarM16932c.f13412l = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                C3932d impressionLogger3 = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger3 != null) {
                    impressionLogger3.m6038k(bVarM16932c.m6022a(), recommendation.getId());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$F */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13065F extends C10150a {
        public C13065F() {
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: u */
        public final void mo2366u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            C3932d impressionLogger = listenNowEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6028a(view);
            } else {
                listenNowEpoxyController.getMImpressionRecyclerViews().add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: v */
        public final void mo10216v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            C3932d impressionLogger = listenNowEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6040m(view);
            } else {
                listenNowEpoxyController.getMImpressionRecyclerViews().remove(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$G */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13066G implements InterfaceC11571R0.a {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Recommendation f46133b;

        /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$G$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements InterfaceC10413c0 {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ListenNowEpoxyController f46134a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Recommendation f46135b;

            public a(ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation) {
                this.f46134a = listenNowEpoxyController;
                this.f46135b = recommendation;
            }

            @Override // com.airbnb.epoxy.InterfaceC10413c0
            /* JADX INFO: renamed from: a */
            public final void mo14940a(C10438o result) {
                C19981l.m26525g(result, "result");
                ListenNowEpoxyController listenNowEpoxyController = this.f46134a;
                listenNowEpoxyController.removeModelBuildListener(this);
                String id2 = this.f46135b.getId();
                if (id2 != null) {
                    String unused = ListenNowEpoxyController.TAG;
                    listenNowEpoxyController.getMRecommendationsToRefresh().add(id2);
                }
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$G$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC10413c0 {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ListenNowEpoxyController f46136a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Recommendation f46137b;

            public b(ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation) {
                this.f46136a = listenNowEpoxyController;
                this.f46137b = recommendation;
            }

            @Override // com.airbnb.epoxy.InterfaceC10413c0
            /* JADX INFO: renamed from: a */
            public final void mo14940a(C10438o result) {
                C19981l.m26525g(result, "result");
                ListenNowEpoxyController listenNowEpoxyController = this.f46136a;
                listenNowEpoxyController.removeModelBuildListener(this);
                String id2 = this.f46137b.getId();
                if (id2 != null) {
                    String unused = ListenNowEpoxyController.TAG;
                    listenNowEpoxyController.getMRecommendationsToRefresh().add(id2);
                }
            }
        }

        public C13066G(Recommendation recommendation) {
            this.f46133b = recommendation;
        }

        @Override // com.apple.android.music.common.InterfaceC11571R0.a
        /* JADX INFO: renamed from: c */
        public final PlayerMainFragment.EnumC13745l mo15849c() {
            return null;
        }

        @Override // com.apple.android.music.common.InterfaceC11571R0.a
        /* JADX INFO: renamed from: k */
        public final void mo15850k(int i10, CollectionItemView collectionItemView) {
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
            C7754c mSocialHelper = listenNowEpoxyController.getMSocialHelper();
            String id3 = collectionItemView.getId();
            mSocialHelper.getClass();
            C3747a c3747aM10238f = C7754c.m10238f(id3, "removeRecommendedFriend");
            C0001b c0001b = new C0001b();
            ListenNowEpoxyController.TAG.getClass();
            c3747aM10238f.m32295j(c0001b, new C11497D0().m15767a());
            Recommendation recommendation = this.f46133b;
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
                        C19981l.m26524f(id4, "getId(...)");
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

        @Override // com.apple.android.music.common.InterfaceC11571R0.a
        /* JADX INFO: renamed from: o */
        public final void mo15473o(int i10, CollectionItemView collectionItemView) {
            Relationship relationship;
            MediaEntity[] entities;
            String id2;
            Integer numValueOf = collectionItemView != null ? Integer.valueOf(collectionItemView.getContentType()) : null;
            if (numValueOf == null || numValueOf.intValue() != 37) {
                String unused = ListenNowEpoxyController.TAG;
                new Throwable().fillInStackTrace();
                return;
            }
            Recommendation recommendation = this.f46133b;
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

        @Override // com.apple.android.music.common.InterfaceC11571R0.a
        /* JADX INFO: renamed from: r */
        public final boolean mo15851r() {
            return false;
        }

        @Override // com.apple.android.music.common.InterfaceC11571R0.a
        /* JADX INFO: renamed from: v */
        public final boolean mo15852v() {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$H */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13067H implements InterfaceC10411b0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Recommendation f46139b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f46140c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3931c.b f46141d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C10151b f46142e;

        public C13067H(Recommendation recommendation, int i10, C3931c.b bVar, C10151b c10151b) {
            this.f46139b = recommendation;
            this.f46140c = i10;
            this.f46141d = bVar;
            this.f46142e = c10151b;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                C10151b c10151b = this.f46142e;
                c10151b.mo14697c(absolutePeekCarousel2);
                c10151b.mo14696a(absolutePeekCarousel2);
            }
            ListenNowEpoxyController.this.logRecommendationImpression(this.f46139b, this.f46140c, this.f46141d);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$I */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13068I implements InterfaceC10423g0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10151b f46143a;

        public C13068I(C10151b c10151b) {
            this.f46143a = c10151b;
        }

        @Override // com.airbnb.epoxy.InterfaceC10423g0
        /* JADX INFO: renamed from: d */
        public final void mo220d(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                this.f46143a.mo14697c(absolutePeekCarousel2);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$J */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13069J implements InterfaceC10427i0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Recommendation f46145b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f46146c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3931c.b f46147d;

        public C13069J(Recommendation recommendation, int i10, C3931c.b bVar) {
            this.f46145b = recommendation;
            this.f46146c = i10;
            this.f46147d = bVar;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            if (i10 == 0) {
                ListenNowEpoxyController.this.logRecommendationImpression(this.f46145b, this.f46146c, this.f46147d);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$K */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13070K implements InterfaceC10411b0<C10547B1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f46148a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Recommendation f46149b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ListenNowEpoxyController f46150c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC11585S0 f46151d;

        public C13070K(MediaEntity mediaEntity, Recommendation recommendation, ListenNowEpoxyController listenNowEpoxyController, InterfaceC11585S0 interfaceC11585S0) {
            this.f46148a = mediaEntity;
            this.f46149b = recommendation;
            this.f46150c = listenNowEpoxyController;
            this.f46151d = interfaceC11585S0;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, final int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            final AbstractC22326af abstractC22326af = viewDataBinding instanceof AbstractC22326af ? (AbstractC22326af) viewDataBinding : null;
            if (abstractC22326af != null) {
                abstractC22326af.f73573e0.post(new Runnable() { // from class: com.apple.android.music.listennow.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC22326af abstractC22326af2 = abstractC22326af;
                        abstractC22326af2.f73572d0.setMaxLines(abstractC22326af2.f73573e0.getLineCount() <= 1 ? 2 : 1);
                    }
                });
                final InterfaceC11585S0 interfaceC11585S0 = this.f46151d;
                final MediaEntity mediaEntity = this.f46148a;
                abstractC22326af.f73568Z.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.listennow.x
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C19981l.m26522d(view);
                        interfaceC11585S0.mo2719j(mediaEntity, view, i10, null);
                    }
                });
                abstractC22326af.f73569a0.setOnClickListener(new ViewOnClickListenerC13204y(i10, 0, interfaceC11585S0, mediaEntity));
                abstractC22326af.f73567Y.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.listennow.z
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C19981l.m26522d(view);
                        interfaceC11585S0.mo2722u(mediaEntity, view, i10);
                    }
                });
                abstractC22326af.f73566X.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.listennow.A
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C19981l.m26522d(view);
                        interfaceC11585S0.mo2718g(mediaEntity, view, i10);
                    }
                });
                Recommendation recommendation = this.f46149b;
                C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22326af.f31017d, i10, "ShelfItem", recommendation.getId(), null, 96);
                C3932d impressionLogger = this.f46150c.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6038k(bVarM16932c.m6022a(), recommendation.getId());
                }
                abstractC22326af.f31017d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$L */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13071L implements InterfaceC10427i0<C10547B1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f46152a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ListenNowEpoxyController f46153b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Recommendation f46154c;

        public C13071L(MediaEntity mediaEntity, ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation) {
            this.f46152a = mediaEntity;
            this.f46153b = listenNowEpoxyController;
            this.f46154c = recommendation;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            C3932d impressionLogger;
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22326af abstractC22326af = viewDataBinding instanceof AbstractC22326af ? (AbstractC22326af) viewDataBinding : null;
            if (abstractC22326af != null) {
                String unused = ListenNowEpoxyController.TAG;
                MediaEntity mediaEntity = this.f46152a;
                mediaEntity.getTitle();
                mediaEntity.getId();
                ListenNowEpoxyController listenNowEpoxyController = this.f46153b;
                Recommendation recommendation = this.f46154c;
                if (i10 != 5) {
                    if (i10 == 6 && (impressionLogger = listenNowEpoxyController.getImpressionLogger()) != null) {
                        impressionLogger.m6036i(mediaEntity, recommendation.getId());
                        return;
                    }
                    return;
                }
                C3932d impressionLogger2 = listenNowEpoxyController.getImpressionLogger();
                C3931c c3931cM6031d = impressionLogger2 != null ? impressionLogger2.m6031d(mediaEntity, recommendation.getId()) : null;
                if (c3931cM6031d != null) {
                    c3931cM6031d.m6021a();
                    return;
                }
                Object tag = abstractC22326af.f31017d.getTag(R.id.metrics_position_index);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22326af.f31017d, num != null ? num.intValue() : -1, "ShelfItem", recommendation.getId(), null, 96);
                C3932d impressionLogger3 = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger3 != null) {
                    impressionLogger3.m6038k(bVarM16932c.m6022a(), recommendation.getId());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$M */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13072M extends C10150a {
        public C13072M() {
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: u */
        public final void mo2366u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            C3932d impressionLogger = listenNowEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6028a(view);
            } else {
                listenNowEpoxyController.getMImpressionRecyclerViews().add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: v */
        public final void mo10216v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            C3932d impressionLogger = listenNowEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6040m(view);
            } else {
                listenNowEpoxyController.getMImpressionRecyclerViews().remove(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$N */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13073N implements InterfaceC10411b0<C15659y1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f46156a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Recommendation f46157b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ListenNowEpoxyController f46158c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC11585S0 f46159d;

        public C13073N(MediaEntity mediaEntity, Recommendation recommendation, ListenNowEpoxyController listenNowEpoxyController, InterfaceC11585S0 interfaceC11585S0) {
            this.f46156a = mediaEntity;
            this.f46157b = recommendation;
            this.f46158c = listenNowEpoxyController;
            this.f46159d = interfaceC11585S0;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22189Se abstractC22189Se = viewDataBinding instanceof AbstractC22189Se ? (AbstractC22189Se) viewDataBinding : null;
            if (abstractC22189Se != null) {
                MediaEntity mediaEntity = this.f46156a;
                Recommendation recommendation = this.f46157b;
                InterfaceC11585S0 interfaceC11585S0 = this.f46159d;
                ViewOnClickListenerC7726i viewOnClickListenerC7726i = new ViewOnClickListenerC7726i(interfaceC11585S0, mediaEntity, i10, recommendation, 1);
                ConstraintLayout constraintLayout = abstractC22189Se.f72832b0;
                constraintLayout.setOnClickListener(viewOnClickListenerC7726i);
                constraintLayout.setOnLongClickListener(new ViewOnLongClickListenerC13049B(i10, 0, interfaceC11585S0, mediaEntity));
                C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22189Se.f31017d, i10, "ShelfItem", recommendation.getId(), null, 96);
                C3932d impressionLogger = this.f46158c.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6038k(bVarM16932c.m6022a(), recommendation.getId());
                }
                abstractC22189Se.f31017d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$O */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13074O implements InterfaceC10423g0<C15659y1, AbstractC10432l.a> {
        public C13074O() {
        }

        @Override // com.airbnb.epoxy.InterfaceC10423g0
        /* JADX INFO: renamed from: d */
        public final void mo220d(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22189Se abstractC22189Se = viewDataBinding instanceof AbstractC22189Se ? (AbstractC22189Se) viewDataBinding : null;
            if (abstractC22189Se != null) {
                abstractC22189Se.f72832b0.getLayoutParams().height = ListenNowEpoxyController.this.mCtx.getResources().getInteger(R.integer.custom_wrap_content);
                abstractC22189Se.f72831a0.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$P */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13075P implements InterfaceC10427i0<C15659y1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f46161a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ListenNowEpoxyController f46162b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Recommendation f46163c;

        public C13075P(MediaEntity mediaEntity, ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation) {
            this.f46161a = mediaEntity;
            this.f46162b = listenNowEpoxyController;
            this.f46163c = recommendation;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            C3932d impressionLogger;
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22189Se abstractC22189Se = viewDataBinding instanceof AbstractC22189Se ? (AbstractC22189Se) viewDataBinding : null;
            if (abstractC22189Se != null) {
                String unused = ListenNowEpoxyController.TAG;
                MediaEntity mediaEntity = this.f46161a;
                mediaEntity.getTitle();
                mediaEntity.getId();
                ListenNowEpoxyController listenNowEpoxyController = this.f46162b;
                Recommendation recommendation = this.f46163c;
                if (i10 != 5) {
                    if (i10 == 6 && (impressionLogger = listenNowEpoxyController.getImpressionLogger()) != null) {
                        impressionLogger.m6036i(mediaEntity, recommendation.getId());
                        return;
                    }
                    return;
                }
                listenNowEpoxyController.mSocialBadging.m10231a(mediaEntity);
                C3932d impressionLogger2 = listenNowEpoxyController.getImpressionLogger();
                C3931c c3931cM6031d = impressionLogger2 != null ? impressionLogger2.m6031d(mediaEntity, recommendation.getId()) : null;
                if (c3931cM6031d != null) {
                    c3931cM6031d.m6021a();
                    return;
                }
                Object tag = abstractC22189Se.f31017d.getTag(R.id.metrics_position_index);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22189Se.f31017d, num != null ? num.intValue() : -1, "ShelfItem", recommendation.getId(), null, 96);
                C3932d impressionLogger3 = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger3 != null) {
                    impressionLogger3.m6038k(bVarM16932c.m6022a(), recommendation.getId());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$Q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13076Q implements InterfaceC10411b0<C15624w1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public Integer f46164a;

        /* JADX INFO: renamed from: b */
        public Integer f46165b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaEntity f46166c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Recommendation f46167d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ListenNowEpoxyController f46168e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ MutableLiveData<String[]> f46169f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC11585S0 f46170g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ InterfaceC9141K<String[]> f46171h;

        public C13076Q(MediaEntity mediaEntity, Recommendation recommendation, ListenNowEpoxyController listenNowEpoxyController, MutableLiveData<String[]> mutableLiveData, InterfaceC11585S0 interfaceC11585S0, InterfaceC9141K<String[]> interfaceC9141K) {
            this.f46166c = mediaEntity;
            this.f46167d = recommendation;
            this.f46168e = listenNowEpoxyController;
            this.f46169f = mutableLiveData;
            this.f46170g = interfaceC11585S0;
            this.f46171h = interfaceC9141K;
        }

        /* JADX INFO: renamed from: a */
        public final void m16815a(AbstractC22122Oe abstractC22122Oe) {
            String str;
            Integer num = this.f46164a;
            if (num != null) {
                abstractC22122Oe.f72476Z.setVisibility((num.intValue() <= 1 || !((str = abstractC22122Oe.f72486j0) == null || C1708A.m2860Q(str))) ? 0 : 8);
            }
            this.f46164a = null;
            this.f46165b = null;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, final int i10) {
            InterfaceC9141K<String[]> interfaceC9141K;
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            final AbstractC22122Oe abstractC22122Oe = viewDataBinding instanceof AbstractC22122Oe ? (AbstractC22122Oe) viewDataBinding : null;
            if (abstractC22122Oe != null) {
                abstractC22122Oe.f72478b0.post(new RunnableC0488B(this, 2, abstractC22122Oe));
                abstractC22122Oe.f72476Z.post(new Runnable() { // from class: com.apple.android.music.listennow.C
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC22122Oe abstractC22122Oe2 = abstractC22122Oe;
                        Integer numValueOf = Integer.valueOf(abstractC22122Oe2.f72476Z.getLineCount());
                        ListenNowEpoxyController.C13076Q c13076q = this.f46063a;
                        c13076q.f46165b = numValueOf;
                        if (c13076q.f46164a != null) {
                            c13076q.m16815a(abstractC22122Oe2);
                        }
                    }
                });
                ConstraintLayout constraintLayout = abstractC22122Oe.f72477a0;
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                ListenNowEpoxyController listenNowEpoxyController = this.f46168e;
                layoutParams.height = listenNowEpoxyController.mCtx.getResources().getInteger(R.integer.custom_match_parent);
                constraintLayout.setLayoutParams(layoutParams);
                final MediaEntity mediaEntity = this.f46166c;
                final InterfaceC11585S0 interfaceC11585S0 = this.f46170g;
                constraintLayout.setOnClickListener(new ViewOnClickListenerC13051D(interfaceC11585S0, mediaEntity, i10, 0));
                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.listennow.E
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        C19981l.m26522d(view);
                        return interfaceC11585S0.mo2721q(mediaEntity, view, i10, null);
                    }
                });
                Recommendation recommendation = this.f46167d;
                C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22122Oe.f31017d, i10, "ShelfItem", recommendation.getId(), null, 96);
                C3932d impressionLogger = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6038k(bVarM16932c.m6022a(), recommendation.getId());
                }
                abstractC22122Oe.f31017d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
                if (mediaEntity.getPersistentId() != null) {
                    MutableLiveData<String[]> mutableLiveData = this.f46169f;
                    if (mutableLiveData.getValue() == null) {
                        abstractC22122Oe.mo11685g0(listenNowEpoxyController.mViewLifecycleOwner);
                        InterfaceC9131C interfaceC9131C = listenNowEpoxyController.mViewLifecycleOwner;
                        if (interfaceC9131C != null && (interfaceC9141K = this.f46171h) != null) {
                            mutableLiveData.observe(interfaceC9131C, (InterfaceC9141K<? super String[]>) interfaceC9141K);
                        }
                        CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null, false);
                        if (collectionItemView != null) {
                            EnumC11551N.INSTANCE.m15830w(new DelegatingCollectionItemView(collectionItemView, mutableLiveData, false, 4, null));
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$R */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13077R implements InterfaceC10423g0<C15624w1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC9141K<String[]> f46172a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MutableLiveData<String[]> f46173b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ListenNowEpoxyController f46174c;

        public C13077R(InterfaceC9141K<String[]> interfaceC9141K, MutableLiveData<String[]> mutableLiveData, ListenNowEpoxyController listenNowEpoxyController) {
            this.f46172a = interfaceC9141K;
            this.f46173b = mutableLiveData;
            this.f46174c = listenNowEpoxyController;
        }

        @Override // com.airbnb.epoxy.InterfaceC10423g0
        /* JADX INFO: renamed from: d */
        public final void mo220d(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar) {
            AbstractC10432l.a aVar2 = aVar;
            InterfaceC9141K<String[]> interfaceC9141K = this.f46172a;
            if (interfaceC9141K != null) {
                this.f46173b.removeObserver(interfaceC9141K);
            }
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22122Oe abstractC22122Oe = viewDataBinding instanceof AbstractC22122Oe ? (AbstractC22122Oe) viewDataBinding : null;
            if (abstractC22122Oe != null) {
                abstractC22122Oe.f72477a0.getLayoutParams().height = this.f46174c.mCtx.getResources().getInteger(R.integer.custom_wrap_content);
                abstractC22122Oe.f72476Z.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$S */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13078S implements InterfaceC10427i0<C15624w1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f46175a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ListenNowEpoxyController f46176b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Recommendation f46177c;

        public C13078S(MediaEntity mediaEntity, ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation) {
            this.f46175a = mediaEntity;
            this.f46176b = listenNowEpoxyController;
            this.f46177c = recommendation;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            C3932d impressionLogger;
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22122Oe abstractC22122Oe = viewDataBinding instanceof AbstractC22122Oe ? (AbstractC22122Oe) viewDataBinding : null;
            if (abstractC22122Oe != null) {
                String unused = ListenNowEpoxyController.TAG;
                MediaEntity mediaEntity = this.f46175a;
                mediaEntity.getTitle();
                mediaEntity.getId();
                ListenNowEpoxyController listenNowEpoxyController = this.f46176b;
                Recommendation recommendation = this.f46177c;
                if (i10 != 5) {
                    if (i10 == 6 && (impressionLogger = listenNowEpoxyController.getImpressionLogger()) != null) {
                        impressionLogger.m6036i(mediaEntity, recommendation.getId());
                        return;
                    }
                    return;
                }
                listenNowEpoxyController.mSocialBadging.m10231a(mediaEntity);
                C3932d impressionLogger2 = listenNowEpoxyController.getImpressionLogger();
                C3931c c3931cM6031d = impressionLogger2 != null ? impressionLogger2.m6031d(mediaEntity, recommendation.getId()) : null;
                if (c3931cM6031d != null) {
                    c3931cM6031d.m6021a();
                    return;
                }
                Object tag = abstractC22122Oe.f31017d.getTag(R.id.metrics_position_index);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22122Oe.f31017d, num != null ? num.intValue() : -1, "ShelfItem", recommendation.getId(), null, 96);
                C3932d impressionLogger3 = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger3 != null) {
                    impressionLogger3.m6038k(bVarM16932c.m6022a(), recommendation.getId());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$T */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13079T implements InterfaceC10411b0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Recommendation f46179b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f46180c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3931c.b f46181d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C10151b f46182e;

        public C13079T(Recommendation recommendation, int i10, C3931c.b bVar, C10151b c10151b) {
            this.f46179b = recommendation;
            this.f46180c = i10;
            this.f46181d = bVar;
            this.f46182e = c10151b;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                C10151b c10151b = this.f46182e;
                c10151b.mo14697c(absolutePeekCarousel2);
                c10151b.mo14696a(absolutePeekCarousel2);
            }
            ListenNowEpoxyController.this.logRecommendationImpression(this.f46179b, this.f46180c, this.f46181d);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$U */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13080U implements InterfaceC10423g0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10151b f46183a;

        public C13080U(C10151b c10151b) {
            this.f46183a = c10151b;
        }

        @Override // com.airbnb.epoxy.InterfaceC10423g0
        /* JADX INFO: renamed from: d */
        public final void mo220d(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                this.f46183a.mo14697c(absolutePeekCarousel2);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$V */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13081V implements InterfaceC10427i0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Recommendation f46185b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f46186c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3931c.b f46187d;

        public C13081V(Recommendation recommendation, int i10, C3931c.b bVar) {
            this.f46185b = recommendation;
            this.f46186c = i10;
            this.f46187d = bVar;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            if (i10 == 0) {
                ListenNowEpoxyController.this.logRecommendationImpression(this.f46185b, this.f46186c, this.f46187d);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$W */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13082W extends C10150a {
        public C13082W() {
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: u */
        public final void mo2366u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            C3932d impressionLogger = listenNowEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6028a(view);
            } else {
                listenNowEpoxyController.getMImpressionRecyclerViews().add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: v */
        public final void mo10216v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            C3932d impressionLogger = listenNowEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6040m(view);
            } else {
                listenNowEpoxyController.getMImpressionRecyclerViews().remove(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$X */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13083X implements InterfaceC10411b0<C14181r1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f46189a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f46190b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Recommendation f46191c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ EditorialCard f46192d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EditorialVideo f46193e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ListenNowEpoxyController f46194f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ EditorialVideo.Flavor f46195g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ boolean f46196h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC11585S0 f46197j;

        public C13083X(MediaEntity mediaEntity, int i10, Recommendation recommendation, EditorialCard editorialCard, EditorialVideo editorialVideo, ListenNowEpoxyController listenNowEpoxyController, EditorialVideo.Flavor flavor, boolean z10, InterfaceC11585S0 interfaceC11585S0) {
            this.f46189a = mediaEntity;
            this.f46190b = i10;
            this.f46191c = recommendation;
            this.f46192d = editorialCard;
            this.f46193e = editorialVideo;
            this.f46194f = listenNowEpoxyController;
            this.f46195g = flavor;
            this.f46196h = z10;
            this.f46197j = interfaceC11585S0;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            final C14181r1 c14181r1 = (C14181r1) abstractC10469w;
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22625re abstractC22625re = viewDataBinding instanceof AbstractC22625re ? (AbstractC22625re) viewDataBinding : null;
            if (abstractC22625re != null) {
                final Bundle bundle = new Bundle();
                bundle.putSerializable("KEY_ARTWORK_FLAVOR", this.f46195g.getFallbackArt());
                bundle.putBoolean("KEY_IS_LIVE_NOW", this.f46196h);
                final ListenNowEpoxyController listenNowEpoxyController = this.f46194f;
                final MediaEntity mediaEntity = this.f46189a;
                final InterfaceC11585S0 interfaceC11585S0 = this.f46197j;
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.listennow.F
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        view.setTag(R.id.metrics_target_type, ClickEvent.ClickTargetType.posterItem);
                        C14181r1 c14181r2 = c14181r1;
                        view.setTag(R.id.metrics_location_description, c14181r2 != null ? c14181r2.f49285L : null);
                        ListenNowEpoxyController listenNowEpoxyController2 = listenNowEpoxyController;
                        MediaEntity mediaEntity2 = mediaEntity;
                        view.setTag(R.id.metrics_kind, listenNowEpoxyController2.getMetricsKind(mediaEntity2));
                        interfaceC11585S0.mo2719j(mediaEntity2, view, 0, bundle);
                    }
                };
                ConstraintLayout constraintLayout = abstractC22625re.f75099X;
                constraintLayout.setOnClickListener(onClickListener);
                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.listennow.G
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        C19981l.m26522d(view);
                        return interfaceC11585S0.mo2721q(mediaEntity, view, 0, bundle);
                    }
                });
                Recommendation recommendation = this.f46191c;
                C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22625re.f31017d, this.f46190b, "PosterItem", recommendation.getId(), null, 96);
                EditorialCard editorialCard = this.f46192d;
                String explanation = editorialCard.getExplanation();
                if (explanation == null) {
                    explanation = mediaEntity.getExplanation();
                }
                bVarM16932c.f13410j = explanation;
                bVarM16932c.f13411k = editorialCard.getCaption();
                EditorialVideo editorialVideo = this.f46193e;
                bVarM16932c.f13412l = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                bVarM16932c.f13414n = recommendation.getRecommendationId();
                C3932d impressionLogger = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6038k(bVarM16932c.m6022a(), recommendation.getId());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$Y */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13084Y implements InterfaceC10427i0<C14181r1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity f46199b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Recommendation f46200c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f46201d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EditorialCard f46202e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ EditorialVideo f46203f;

        public C13084Y(MediaEntity mediaEntity, Recommendation recommendation, int i10, EditorialCard editorialCard, EditorialVideo editorialVideo) {
            this.f46199b = mediaEntity;
            this.f46200c = recommendation;
            this.f46201d = i10;
            this.f46202e = editorialCard;
            this.f46203f = editorialVideo;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            MediaEntity mediaEntity = this.f46199b;
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            if (i10 == 0) {
                listenNowEpoxyController.mSocialBadging.m10231a(mediaEntity);
            }
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22625re abstractC22625re = viewDataBinding instanceof AbstractC22625re ? (AbstractC22625re) viewDataBinding : null;
            if (abstractC22625re != null) {
                String unused = ListenNowEpoxyController.TAG;
                mediaEntity.getTitle();
                mediaEntity.getId();
                TextureView.SurfaceTextureListener surfaceTextureListener = abstractC22625re.f75106e0.getSurfaceTextureListener();
                Recommendation recommendation = this.f46200c;
                EditorialCard editorialCard = this.f46202e;
                int i11 = this.f46201d;
                EditorialVideo editorialVideo = this.f46203f;
                if (i10 == 0) {
                    C3932d impressionLogger = listenNowEpoxyController.getImpressionLogger();
                    C3931c c3931cM6031d = impressionLogger != null ? impressionLogger.m6031d(mediaEntity, recommendation.getId()) : null;
                    if (c3931cM6031d != null) {
                        c3931cM6031d.f13396r = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                        c3931cM6031d.m6021a();
                        return;
                    }
                    C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22625re.f31017d, i11, "PosterItem", recommendation.getId(), null, 96);
                    String explanation = editorialCard.getExplanation();
                    if (explanation == null) {
                        explanation = mediaEntity.getExplanation();
                    }
                    bVarM16932c.f13410j = explanation;
                    bVarM16932c.f13411k = editorialCard.getCaption();
                    bVarM16932c.f13412l = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                    bVarM16932c.f13414n = recommendation.getRecommendationId();
                    C3932d impressionLogger2 = listenNowEpoxyController.getImpressionLogger();
                    if (impressionLogger2 != null) {
                        impressionLogger2.m6038k(bVarM16932c.m6022a(), recommendation.getId());
                        return;
                    }
                    return;
                }
                if (i10 == 1) {
                    String unused2 = ListenNowEpoxyController.TAG;
                    if (abstractC22625re.f75109h0 != null && (surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d)) {
                        TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
                        if (textureViewSurfaceTextureListenerC7945d.mo7364c()) {
                            textureViewSurfaceTextureListenerC7945d.mo7362a();
                        }
                    }
                    C3932d impressionLogger3 = listenNowEpoxyController.getImpressionLogger();
                    C3931c c3931cM6031d2 = impressionLogger3 != null ? impressionLogger3.m6031d(mediaEntity, recommendation.getId()) : null;
                    if (c3931cM6031d2 != null) {
                        c3931cM6031d2.f13396r = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                    }
                    if (c3931cM6031d2 != null) {
                        c3931cM6031d2.f13397s = false;
                    }
                    C3932d impressionLogger4 = listenNowEpoxyController.getImpressionLogger();
                    if (impressionLogger4 != null) {
                        impressionLogger4.m6036i(mediaEntity, recommendation.getId());
                        return;
                    }
                    return;
                }
                if (i10 == 2) {
                    if (abstractC22625re.f75109h0 == null || !(surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d)) {
                        return;
                    }
                    String unused3 = ListenNowEpoxyController.TAG;
                    TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d2 = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
                    if (textureViewSurfaceTextureListenerC7945d2.mo7364c()) {
                        return;
                    }
                    textureViewSurfaceTextureListenerC7945d2.mo7363b();
                    C3931c.b bVarM16932c2 = C13332c.m16932c(mediaEntity, abstractC22625re.f31017d, i11, "PosterItem", recommendation.getId(), null, 96);
                    String explanation2 = editorialCard.getExplanation();
                    if (explanation2 == null) {
                        explanation2 = mediaEntity.getExplanation();
                    }
                    bVarM16932c2.f13410j = explanation2;
                    bVarM16932c2.f13411k = editorialCard.getCaption();
                    bVarM16932c2.f13412l = true;
                    bVarM16932c2.f13413m = true;
                    bVarM16932c2.f13414n = recommendation.getRecommendationId();
                    C3932d impressionLogger5 = listenNowEpoxyController.getImpressionLogger();
                    if (impressionLogger5 != null) {
                        impressionLogger5.m6038k(bVarM16932c2.m6022a(), recommendation.getId());
                        return;
                    }
                    return;
                }
                if (i10 == 3 && abstractC22625re.f75109h0 != null && (surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d)) {
                    String unused4 = ListenNowEpoxyController.TAG;
                    TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d3 = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
                    if (textureViewSurfaceTextureListenerC7945d3.mo7364c()) {
                        textureViewSurfaceTextureListenerC7945d3.mo7362a();
                        C3931c.b bVarM16932c3 = C13332c.m16932c(mediaEntity, abstractC22625re.f31017d, i11, "PosterItem", recommendation.getId(), null, 96);
                        String explanation3 = editorialCard.getExplanation();
                        if (explanation3 == null) {
                            explanation3 = mediaEntity.getExplanation();
                        }
                        bVarM16932c3.f13410j = explanation3;
                        bVarM16932c3.f13411k = editorialCard.getCaption();
                        bVarM16932c3.f13412l = true;
                        bVarM16932c3.f13413m = false;
                        bVarM16932c3.f13414n = recommendation.getRecommendationId();
                        C3932d impressionLogger6 = listenNowEpoxyController.getImpressionLogger();
                        if (impressionLogger6 != null) {
                            impressionLogger6.m6038k(bVarM16932c3.m6022a(), recommendation.getId());
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$Z */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13085Z extends C14181r1 {

        /* JADX INFO: renamed from: W */
        public final /* synthetic */ C19964F f46204W;

        /* JADX INFO: renamed from: X */
        public final /* synthetic */ ListenNowEpoxyController f46205X;

        /* JADX INFO: renamed from: Y */
        public final /* synthetic */ EditorialCard f46206Y;

        /* JADX INFO: renamed from: Z */
        public final /* synthetic */ MediaEntity f46207Z;

        /* JADX INFO: renamed from: a0 */
        public final /* synthetic */ C19964F f46208a0;

        /* JADX INFO: renamed from: b0 */
        public final /* synthetic */ EditorialCard f46209b0;

        /* JADX INFO: renamed from: c0 */
        public final /* synthetic */ C19964F f46210c0;

        /* JADX INFO: renamed from: d0 */
        public final /* synthetic */ MediaEntity f46211d0;

        public C13085Z(C19964F c19964f, ListenNowEpoxyController listenNowEpoxyController, EditorialCard editorialCard, MediaEntity mediaEntity, C19964F c19964f2, EditorialCard editorialCard2, C19964F c19964f3, MediaEntity mediaEntity2) {
            this.f46204W = c19964f;
            this.f46205X = listenNowEpoxyController;
            this.f46206Y = editorialCard;
            this.f46207Z = mediaEntity;
            this.f46208a0 = c19964f2;
            this.f46209b0 = editorialCard2;
            this.f46210c0 = c19964f3;
            this.f46211d0 = mediaEntity2;
        }

        /* JADX WARN: Type inference failed for: r8v4, types: [T, com.apple.android.music.figarometrics.events.ComponentRenderEvent] */
        @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final void mo14691h(AbstractC10432l.a holder, AbstractC10469w<?> abstractC10469w) {
            String str;
            String str2;
            String str3;
            C19981l.m26525g(holder, "holder");
            super.mo14691h(holder, abstractC10469w);
            ViewDataBinding viewDataBinding = holder.f38088a;
            C19981l.m26522d(viewDataBinding);
            ListenNowEpoxyController listenNowEpoxyController = this.f46205X;
            if ((abstractC10469w instanceof C14181r1) && (viewDataBinding instanceof AbstractC22625re)) {
                C14181r1 c14181r1 = (C14181r1) abstractC10469w;
                String str4 = c14181r1.f49289U;
                if (str4 != null && str4.length() > 0 && this.f49288T.booleanValue()) {
                    AbstractC22625re abstractC22625re = (AbstractC22625re) viewDataBinding;
                    AbstractC21924D3 abstractC21924D3 = abstractC22625re.f75105d0;
                    abstractC21924D3.f71464X.setText(c14181r1.f49289U);
                    View liveBadge = abstractC22625re.f75102a0;
                    C19981l.m26524f(liveBadge, "liveBadge");
                    CustomTextView upcomingText = abstractC21924D3.f71464X;
                    C19981l.m26524f(upcomingText, "upcomingText");
                    listenNowEpoxyController.animateLiveBadgingTransition(liveBadge, upcomingText);
                } else if (c14181r1.f49288T.booleanValue() && (str3 = this.f49289U) != null && str3.length() > 0) {
                    AbstractC22625re abstractC22625re2 = (AbstractC22625re) viewDataBinding;
                    CustomTextView upcomingText2 = abstractC22625re2.f75105d0.f71464X;
                    C19981l.m26524f(upcomingText2, "upcomingText");
                    View liveBadge2 = abstractC22625re2.f75102a0;
                    C19981l.m26524f(liveBadge2, "liveBadge");
                    listenNowEpoxyController.animateLiveBadgingTransition(upcomingText2, liveBadge2);
                } else if (!c14181r1.f49288T.booleanValue() || this.f49288T.booleanValue()) {
                    String str5 = c14181r1.f49289U;
                    if (str5 == null || str5.length() <= 0 || !((str2 = this.f49289U) == null || str2.length() == 0)) {
                        String str6 = c14181r1.f49289U;
                        if (str6 != null && (str = this.f49289U) != null && !str6.equals(str)) {
                            CustomTextView upcomingText3 = ((AbstractC22625re) viewDataBinding).f75105d0.f71464X;
                            C19981l.m26524f(upcomingText3, "upcomingText");
                            String str7 = c14181r1.f49289U;
                            C19981l.m26524f(str7, "upcomingTime(...)");
                            String str8 = this.f49289U;
                            C19981l.m26524f(str8, "upcomingTime(...)");
                            listenNowEpoxyController.animateLiveBadgingUpdate(upcomingText3, str7, str8);
                        }
                    } else {
                        AbstractC21924D3 abstractC21924D4 = ((AbstractC22625re) viewDataBinding).f75105d0;
                        abstractC21924D4.f71464X.setText(c14181r1.f49289U);
                        CustomTextView upcomingText4 = abstractC21924D4.f71464X;
                        C19981l.m26524f(upcomingText4, "upcomingText");
                        listenNowEpoxyController.animateLiveBadgingExpiration(upcomingText4);
                    }
                } else {
                    View liveBadge3 = ((AbstractC22625re) viewDataBinding).f75102a0;
                    C19981l.m26524f(liveBadge3, "liveBadge");
                    listenNowEpoxyController.animateLiveBadgingExpiration(liveBadge3);
                }
            } else {
                String unused = ListenNowEpoxyController.TAG;
                C19966H c19966h = C19965G.f64588a;
                c19966h.mo26494b(C13085Z.class).mo26515i();
                c19966h.mo26494b(abstractC10469w.getClass()).mo26515i();
                c19966h.mo26494b(viewDataBinding.getClass()).mo26515i();
                new Throwable().fillInStackTrace();
            }
            if ((abstractC10469w instanceof C14181r1) && (viewDataBinding instanceof AbstractC22625re)) {
                String str9 = this.f49284H;
                String str10 = ((C14181r1) abstractC10469w).f49284H;
                TextureView videoTexture = ((AbstractC22625re) viewDataBinding).f75106e0;
                C19981l.m26524f(videoTexture, "videoTexture");
                EditorialCard editorialCard = this.f46209b0;
                if (listenNowEpoxyController.cardNeedsVideoPreparation(str9, str10, videoTexture, editorialCard.getCaption())) {
                    String unused2 = ListenNowEpoxyController.TAG;
                    editorialCard.getCaption();
                    this.f46210c0.f64587a = listenNowEpoxyController.prepareVideoForCard(this.f49284H, videoTexture, editorialCard.getCaption(), this.f46211d0.getId(), "PosterItem");
                }
            }
        }

        /* JADX WARN: Type inference failed for: r7v6, types: [T, com.apple.android.music.figarometrics.events.ComponentRenderEvent] */
        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public final void mo2366u(AbstractC10432l.a vh2) {
            C19981l.m26525g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f38088a;
            AbstractC22625re abstractC22625re = viewDataBinding instanceof AbstractC22625re ? (AbstractC22625re) viewDataBinding : null;
            if (abstractC22625re != null) {
                String str = abstractC22625re.f75109h0;
                TextureView videoTexture = abstractC22625re.f75106e0;
                C19981l.m26524f(videoTexture, "videoTexture");
                this.f46204W.f64587a = this.f46205X.prepareVideoForCard(str, videoTexture, this.f46206Y.getCaption(), this.f46207Z.getId(), "PosterItem");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public final void mo10216v(AbstractC10432l.a vh2) {
            C19981l.m26525g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f38088a;
            AbstractC22625re abstractC22625re = viewDataBinding instanceof AbstractC22625re ? (AbstractC22625re) viewDataBinding : null;
            if (abstractC22625re != null) {
                TextureView videoTexture = abstractC22625re.f75106e0;
                C19981l.m26524f(videoTexture, "videoTexture");
                this.f46205X.cleanupVideoForCard(videoTexture, (ComponentRenderEvent) this.f46208a0.f64587a);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13086a implements InterfaceC9130B {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC9131C f46212a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ListenNowEpoxyController f46213b;

        public C13086a(InterfaceC9131C interfaceC9131C, ListenNowEpoxyController listenNowEpoxyController) {
            this.f46212a = interfaceC9131C;
            this.f46213b = listenNowEpoxyController;
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_STOP)
        public final void executePendingRecommendationsRefresh() {
            Iterator it = this.f46213b.getMRecommendationsToRefresh().iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String unused = ListenNowEpoxyController.TAG;
                C8543t c8543t = RecommendationHelper.f46428c;
                RecommendationHelper.C13173b.m16859a().m16858c(str);
                it.remove();
            }
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_STOP)
        public final void pauseAllMotion() {
            this.f46213b.pauseMotion();
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_DESTROY)
        public final void removeSelf() {
            String unused = ListenNowEpoxyController.TAG;
            this.f46212a.getLifecycle().mo12772d(this);
            this.f46213b.mViewLifecycleOwner = null;
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_START)
        public final void requeryExpiredInflectionPoints() {
            String unused = ListenNowEpoxyController.TAG;
            this.f46213b.refreshInflectionPoints();
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_START)
        public final void restartMotionOnVisibleCards() {
            this.f46213b.restartMotion();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$a0 */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC13087a0 implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ListenNowEpoxyController f46214a;

        public ViewOnLayoutChangeListenerC13087a0(String str, String str2, ListenNowEpoxyController listenNowEpoxyController) {
            this.f46214a = listenNowEpoxyController;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            String unused = ListenNowEpoxyController.TAG;
            this.f46214a.mEpoxyVisRegistry.m14698a();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$b0 */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC13089b0 implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ TextureView.SurfaceTextureListener f46215a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ListenNowEpoxyController f46216b;

        public ViewOnLayoutChangeListenerC13089b0(TextureView.SurfaceTextureListener surfaceTextureListener, String str, String str2, ListenNowEpoxyController listenNowEpoxyController) {
            this.f46215a = surfaceTextureListener;
            this.f46216b = listenNowEpoxyController;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            String unused = ListenNowEpoxyController.TAG;
            Objects.toString(this.f46215a);
            this.f46216b.mEpoxyVisRegistry.m14698a();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13090c {

        /* JADX INFO: renamed from: a */
        public final String f46217a;

        /* JADX INFO: renamed from: b */
        public final String f46218b;

        /* JADX INFO: renamed from: c */
        public final String f46219c;

        /* JADX INFO: renamed from: d */
        public final String f46220d;

        public C13090c(String str, String title, String description, String actionButtonText) {
            C19981l.m26525g(title, "title");
            C19981l.m26525g(description, "description");
            C19981l.m26525g(actionButtonText, "actionButtonText");
            this.f46217a = str;
            this.f46218b = title;
            this.f46219c = description;
            this.f46220d = actionButtonText;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C13090c)) {
                return false;
            }
            C13090c c13090c = (C13090c) obj;
            return C19981l.m26521c(this.f46217a, c13090c.f46217a) && C19981l.m26521c(this.f46218b, c13090c.f46218b) && C19981l.m26521c(this.f46219c, c13090c.f46219c) && C19981l.m26521c(this.f46220d, c13090c.f46220d);
        }

        public final int hashCode() {
            String str = this.f46217a;
            return this.f46220d.hashCode() + C2448C.m3853a(C2448C.m3853a((str == null ? 0 : str.hashCode()) * 31, 31, this.f46218b), 31, this.f46219c);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ConcertTooltipConfig(locationCityName=");
            sb2.append(this.f46217a);
            sb2.append(", title=");
            sb2.append(this.f46218b);
            sb2.append(", description=");
            sb2.append(this.f46219c);
            sb2.append(", actionButtonText=");
            return C2446B.m3847a(sb2, this.f46220d, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$c0 */
    /* JADX INFO: compiled from: MusicApp */
    public static final class RunnableC13091c0 implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ListenNowEpoxyController f46221a;

        public RunnableC13091c0(TextureView textureView, String str, String str2, ListenNowEpoxyController listenNowEpoxyController) {
            this.f46221a = listenNowEpoxyController;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String unused = ListenNowEpoxyController.TAG;
            this.f46221a.mEpoxyVisRegistry.m14698a();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC13092d {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ EnumC13092d[] $VALUES;
        public static final EnumC13092d END;
        public static final EnumC13092d START;

        static {
            EnumC13092d enumC13092d = new EnumC13092d("START", 0);
            START = enumC13092d;
            EnumC13092d enumC13092d2 = new EnumC13092d("END", 1);
            END = enumC13092d2;
            EnumC13092d[] enumC13092dArr = {enumC13092d, enumC13092d2};
            $VALUES = enumC13092dArr;
            $ENTRIES = C17167h0.m21477e(enumC13092dArr);
        }

        public EnumC13092d() {
            throw null;
        }

        public static EnumC13092d valueOf(String str) {
            return (EnumC13092d) Enum.valueOf(EnumC13092d.class, str);
        }

        public static EnumC13092d[] values() {
            return (EnumC13092d[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$d0 */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C13093d0 extends C19980k implements InterfaceC21233l<Set<String>, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Set<String> set) {
            Set<String> p8 = set;
            C19981l.m26525g(p8, "p0");
            ((ListenNowEpoxyController) this.receiver).lookupInflectionPoints(p8);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13094e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f46222a;

        public C13094e(View view) {
            this.f46222a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            C19981l.m26525g(animation, "animation");
            View view = this.f46222a;
            view.setVisibility(8);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$e0 */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13095e0 extends AbstractC6205a<MediaLibrary.MediaLibraryState> {

        /* JADX INFO: renamed from: b */
        public boolean f46223b;

        public C13095e0() {
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            if (this.f46223b) {
                return;
            }
            String unused = ListenNowEpoxyController.TAG;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(Object obj) {
            MediaLibrary.MediaLibraryState state = (MediaLibrary.MediaLibraryState) obj;
            C19981l.m26525g(state, "state");
            if (state == MediaLibrary.MediaLibraryState.INITIALIZED) {
                this.f46223b = true;
                String unused = ListenNowEpoxyController.TAG;
                ListenNowEpoxyController.this.mViewModel.loadRecommendations(false);
                dispose();
            }
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable e10) {
            C19981l.m26525g(e10, "e");
            String unused = ListenNowEpoxyController.TAG;
            e10.getMessage();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13096f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f46225a;

        public C13096f(View view) {
            this.f46225a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            C19981l.m26525g(animation, "animation");
            View view = this.f46225a;
            view.setVisibility(8);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$f0 */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnAttachStateChangeListenerC13097f0 implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC13097f0() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View v9) {
            C19981l.m26525g(v9, "v");
            if (v9 instanceof RecyclerView) {
                ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
                C3932d impressionLogger = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6028a((RecyclerView) v9);
                } else {
                    listenNowEpoxyController.getMImpressionRecyclerViews().add(v9);
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View v9) {
            C19981l.m26525g(v9, "v");
            if (v9 instanceof RecyclerView) {
                ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
                C3932d impressionLogger = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6040m((RecyclerView) v9);
                } else {
                    listenNowEpoxyController.getMImpressionRecyclerViews().remove(v9);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13098g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f46227a;

        public C13098g(View view) {
            this.f46227a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            C19981l.m26525g(animation, "animation");
            this.f46227a.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$g0 */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13099g0 implements Comparator<C8544u<? extends String, ? extends EnumC13092d, ? extends Date>> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(C8544u<? extends String, ? extends EnumC13092d, ? extends Date> c8544u, C8544u<? extends String, ? extends EnumC13092d, ? extends Date> c8544u2) {
            C8544u<? extends String, ? extends EnumC13092d, ? extends Date> c8544u3 = c8544u;
            C8544u<? extends String, ? extends EnumC13092d, ? extends Date> c8544u4 = c8544u2;
            if (c8544u3 == null && c8544u4 == null) {
                return 0;
            }
            if (c8544u3 == null) {
                return -1;
            }
            if (c8544u4 == null) {
                return 1;
            }
            return ((Date) c8544u3.f29535c).compareTo((Date) c8544u4.f29535c);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13100h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f46228a;

        public C13100h(View view) {
            this.f46228a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            C19981l.m26525g(animation, "animation");
            View view = this.f46228a;
            view.setVisibility(8);
            view.setRotationX(0.0f);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$h0 */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13101h0 implements InterfaceC10413c0 {
        public C13101h0() {
        }

        @Override // com.airbnb.epoxy.InterfaceC10413c0
        /* JADX INFO: renamed from: a */
        public final void mo14940a(C10438o result) {
            C19981l.m26525g(result, "result");
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            listenNowEpoxyController.duplicateIds.clear();
            String unused = ListenNowEpoxyController.TAG;
            listenNowEpoxyController.mInflectionPtsLookupIds.size();
            C10083v.m14454j0(listenNowEpoxyController.mInflectionPtsLookupIds, null, null, null, null, 63);
            listenNowEpoxyController.getDebouncedLookupInflectionPoints().invoke(listenNowEpoxyController.mInflectionPtsLookupIds);
            listenNowEpoxyController.getMUpcomingEventsLiveData().setValue(listenNowEpoxyController.mUpcomingLiveEvents);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13102i extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ TextView f46230a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f46231b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ float f46232c;

        public C13102i(float f10, TextView textView, String str) {
            this.f46230a = textView;
            this.f46231b = str;
            this.f46232c = f10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            C19981l.m26525g(animation, "animation");
            TextView textView = this.f46230a;
            textView.setText(this.f46231b);
            textView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            textView.setPivotX(textView.getWidth() / 2.0f);
            textView.setPivotY(this.f46232c / 2.0f);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$i0 */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC13103i0 implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ TextureView f46233a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ TextureViewSurfaceTextureListenerC7945d f46234b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C6623G f46235c;

        public ViewOnLayoutChangeListenerC13103i0(TextureView textureView, TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d, C6623G c6623g) {
            this.f46233a = textureView;
            this.f46234b = textureViewSurfaceTextureListenerC7945d;
            this.f46235c = c6623g;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            if (this.f46233a.getSurfaceTextureListener() == this.f46234b) {
                this.f46235c.invoke(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13104j extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ TextView f46236a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f46237b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ float f46238c;

        public C13104j(float f10, TextView textView, String str) {
            this.f46236a = textView;
            this.f46237b = str;
            this.f46238c = f10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            C19981l.m26525g(animation, "animation");
            TextView textView = this.f46236a;
            textView.setText(this.f46237b);
            textView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            textView.setPivotX(textView.getMeasuredWidth() / 2.0f);
            textView.setPivotY(this.f46238c / 2.0f);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$j0 */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13105j0 extends C14181r1 {

        /* JADX INFO: renamed from: W */
        public final /* synthetic */ InterfaceC21233l<AbstractC10432l.a, Unit> f46239W;

        /* JADX INFO: renamed from: X */
        public final /* synthetic */ InterfaceC21233l<AbstractC10432l.a, Unit> f46240X;

        /* JADX INFO: renamed from: Y */
        public final /* synthetic */ InterfaceC21238q<AbstractC10469w<?>, AbstractC10432l.a, AbstractC10469w<?>, Unit> f46241Y;

        /* JADX WARN: Multi-variable type inference failed */
        public C13105j0(InterfaceC21233l<? super AbstractC10432l.a, Unit> interfaceC21233l, InterfaceC21233l<? super AbstractC10432l.a, Unit> interfaceC21233l2, InterfaceC21238q<? super AbstractC10469w<?>, ? super AbstractC10432l.a, ? super AbstractC10469w<?>, Unit> interfaceC21238q) {
            this.f46239W = interfaceC21233l;
            this.f46240X = interfaceC21233l2;
            this.f46241Y = interfaceC21238q;
        }

        @Override // com.airbnb.epoxy.AbstractC10382D
        /* JADX INFO: renamed from: E */
        public final void mo2366u(AbstractC10467u abstractC10467u) {
            AbstractC10432l.a vh2 = (AbstractC10432l.a) abstractC10467u;
            C19981l.m26525g(vh2, "vh");
            this.f46239W.invoke(vh2);
        }

        @Override // com.airbnb.epoxy.AbstractC10382D
        /* JADX INFO: renamed from: F */
        public final void mo10216v(AbstractC10467u abstractC10467u) {
            AbstractC10432l.a vh2 = (AbstractC10432l.a) abstractC10467u;
            C19981l.m26525g(vh2, "vh");
            this.f46240X.invoke(vh2);
        }

        @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: J */
        public final void mo14691h(AbstractC10432l.a holder, AbstractC10469w<?> abstractC10469w) {
            C19981l.m26525g(holder, "holder");
            super.mo14691h(holder, abstractC10469w);
            this.f46241Y.invoke(this, holder, abstractC10469w);
        }

        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: u */
        public final void mo2366u(Object obj) {
            AbstractC10432l.a vh2 = (AbstractC10432l.a) obj;
            C19981l.m26525g(vh2, "vh");
            this.f46239W.invoke(vh2);
        }

        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: v */
        public final void mo10216v(Object obj) {
            AbstractC10432l.a vh2 = (AbstractC10432l.a) obj;
            C19981l.m26525g(vh2, "vh");
            this.f46240X.invoke(vh2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13106k extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ TextView f46242a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ float f46243b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f46244c;

        public C13106k(float f10, TextView textView, String str) {
            this.f46242a = textView;
            this.f46243b = f10;
            this.f46244c = str;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            C19981l.m26525g(animation, "animation");
            TextView textView = this.f46242a;
            textView.setPivotY(this.f46243b);
            textView.setText(this.f46244c);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13107l extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ TextView f46245a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f46246b;

        public C13107l(TextView textView, String str) {
            this.f46245a = textView;
            this.f46246b = str;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            C19981l.m26525g(animation, "animation");
            TextView textView = this.f46245a;
            textView.setPivotY(0.0f);
            textView.setText(this.f46246b);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13108m implements InterfaceC10411b0<C15603v1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public Integer f46247a;

        /* JADX INFO: renamed from: b */
        public Integer f46248b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaEntity f46249c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Recommendation f46250d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ListenNowEpoxyController f46251e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC11585S0 f46252f;

        public C13108m(MediaEntity mediaEntity, Recommendation recommendation, ListenNowEpoxyController listenNowEpoxyController, InterfaceC11585S0 interfaceC11585S0) {
            this.f46249c = mediaEntity;
            this.f46250d = recommendation;
            this.f46251e = listenNowEpoxyController;
            this.f46252f = interfaceC11585S0;
        }

        /* JADX INFO: renamed from: a */
        public final void m16818a(AbstractC22088Me abstractC22088Me) {
            String str;
            Integer num = this.f46247a;
            if (num != null) {
                abstractC22088Me.f72293b0.setVisibility((num.intValue() <= 1 || !((str = abstractC22088Me.f72301j0) == null || C1708A.m2860Q(str))) ? 0 : 8);
            }
            this.f46247a = null;
            this.f46248b = null;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, final int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22088Me abstractC22088Me = viewDataBinding instanceof AbstractC22088Me ? (AbstractC22088Me) viewDataBinding : null;
            if (abstractC22088Me != null) {
                abstractC22088Me.f72295d0.post(new RunnableC5741h(this, 2, abstractC22088Me));
                abstractC22088Me.f72293b0.post(new RunnableC13190k(this, 0, abstractC22088Me));
                ConstraintLayout constraintLayout = abstractC22088Me.f72294c0;
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                ListenNowEpoxyController listenNowEpoxyController = this.f46251e;
                layoutParams.height = listenNowEpoxyController.mCtx.getResources().getInteger(R.integer.custom_match_parent);
                constraintLayout.setLayoutParams(layoutParams);
                final MediaEntity mediaEntity = this.f46249c;
                final InterfaceC11585S0 interfaceC11585S0 = this.f46252f;
                constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.listennow.l
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C19981l.m26522d(view);
                        interfaceC11585S0.mo2719j(mediaEntity, view, i10, null);
                    }
                });
                constraintLayout.setOnLongClickListener(new ViewOnLongClickListenerC7702S(interfaceC11585S0, mediaEntity, i10, 2));
                Recommendation recommendation = this.f46250d;
                C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22088Me.f31017d, i10, "ShelfItem", recommendation.getId(), null, 96);
                C3932d impressionLogger = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6038k(bVarM16932c.m6022a(), recommendation.getId());
                }
                abstractC22088Me.f31017d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13109n extends C10150a {
        public C13109n() {
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: u */
        public final void mo2366u(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            C3932d impressionLogger = listenNowEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6028a(view);
            } else {
                listenNowEpoxyController.getMImpressionRecyclerViews().add(view);
            }
        }

        @Override // com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: v */
        public final void mo10216v(AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel view = absolutePeekCarousel;
            C19981l.m26525g(view, "view");
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            C3932d impressionLogger = listenNowEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6040m(view);
            } else {
                listenNowEpoxyController.getMImpressionRecyclerViews().remove(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13110o implements InterfaceC10411b0<C10584O, AbstractC10432l.a> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Recommendation f46255b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f46256c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3931c.b f46257d;

        public C13110o(Recommendation recommendation, int i10, C3931c.b bVar) {
            this.f46255b = recommendation;
            this.f46256c = i10;
            this.f46257d = bVar;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22313a2 abstractC22313a2 = viewDataBinding instanceof AbstractC22313a2 ? (AbstractC22313a2) viewDataBinding : null;
            ListenNowEpoxyController listenNowEpoxyController = ListenNowEpoxyController.this;
            if (abstractC22313a2 != null) {
                abstractC22313a2.f73508b0.setOnClickListener(new ViewOnClickListenerC0825b(listenNowEpoxyController, 3));
                abstractC22313a2.f73509c0.setOnClickListener(new ViewOnClickListenerC13192m(listenNowEpoxyController, 0));
            }
            listenNowEpoxyController.logRecommendationImpression(this.f46255b, this.f46256c, this.f46257d);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13112q implements InterfaceC10411b0<C10576K1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f46259a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f46260b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Recommendation f46261c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ListenNowEpoxyController f46262d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC11585S0 f46263e;

        public C13112q(MediaEntity mediaEntity, int i10, Recommendation recommendation, ListenNowEpoxyController listenNowEpoxyController, InterfaceC11585S0 interfaceC11585S0) {
            this.f46259a = mediaEntity;
            this.f46260b = i10;
            this.f46261c = recommendation;
            this.f46262d = listenNowEpoxyController;
            this.f46263e = interfaceC11585S0;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, final int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22207Tf abstractC22207Tf = viewDataBinding instanceof AbstractC22207Tf ? (AbstractC22207Tf) viewDataBinding : null;
            if (abstractC22207Tf != null) {
                final InterfaceC11585S0 interfaceC11585S0 = this.f46263e;
                final MediaEntity mediaEntity = this.f46259a;
                abstractC22207Tf.f72910X.setOnClickListener(new ViewOnClickListenerC13193n(interfaceC11585S0, mediaEntity, i10));
                abstractC22207Tf.f72912Z.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.listennow.o
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C19981l.m26522d(view);
                        interfaceC11585S0.mo2718g(mediaEntity, view, i10);
                    }
                });
                Recommendation recommendation = this.f46261c;
                C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22207Tf.f31017d, this.f46260b, "EditorialHero", recommendation.getId(), null, 96);
                bVarM16932c.f13414n = recommendation.getRecommendationId();
                C3932d impressionLogger = this.f46262d.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6038k(bVarM16932c.m6022a(), recommendation.getId());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13113r implements InterfaceC10427i0<C10576K1, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f46264a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ListenNowEpoxyController f46265b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Recommendation f46266c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f46267d;

        public C13113r(MediaEntity mediaEntity, ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation, int i10) {
            this.f46264a = mediaEntity;
            this.f46265b = listenNowEpoxyController;
            this.f46266c = recommendation;
            this.f46267d = i10;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            C3932d impressionLogger;
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22207Tf abstractC22207Tf = viewDataBinding instanceof AbstractC22207Tf ? (AbstractC22207Tf) viewDataBinding : null;
            if (abstractC22207Tf != null) {
                String unused = ListenNowEpoxyController.TAG;
                MediaEntity mediaEntity = this.f46264a;
                mediaEntity.getTitle();
                mediaEntity.getId();
                ListenNowEpoxyController listenNowEpoxyController = this.f46265b;
                Recommendation recommendation = this.f46266c;
                if (i10 != 0) {
                    if (i10 == 1 && (impressionLogger = listenNowEpoxyController.getImpressionLogger()) != null) {
                        impressionLogger.m6036i(mediaEntity, recommendation.getId());
                        return;
                    }
                    return;
                }
                C3932d impressionLogger2 = listenNowEpoxyController.getImpressionLogger();
                C3931c c3931cM6031d = impressionLogger2 != null ? impressionLogger2.m6031d(mediaEntity, recommendation.getId()) : null;
                if (c3931cM6031d != null) {
                    c3931cM6031d.m6021a();
                    return;
                }
                C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22207Tf.f31017d, this.f46267d, "EditorialHero", recommendation.getId(), null, 96);
                bVarM16932c.f13414n = recommendation.getRecommendationId();
                C3932d impressionLogger3 = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger3 != null) {
                    impressionLogger3.m6038k(bVarM16932c.m6022a(), recommendation.getId());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$s */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13114s implements InterfaceC10411b0<C12561j0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC11585S0 f46268a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BaseCollectionItemView f46269b;

        public C13114s(InterfaceC11585S0 interfaceC11585S0, BaseCollectionItemView baseCollectionItemView) {
            this.f46268a = interfaceC11585S0;
            this.f46269b = baseCollectionItemView;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22426g7 abstractC22426g7 = viewDataBinding instanceof AbstractC22426g7 ? (AbstractC22426g7) viewDataBinding : null;
            if (abstractC22426g7 != null) {
                final BaseCollectionItemView baseCollectionItemView = this.f46269b;
                final InterfaceC11585S0 interfaceC11585S0 = this.f46268a;
                abstractC22426g7.f74131X.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.listennow.p
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        interfaceC11585S0.mo2737z(0, view, baseCollectionItemView);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$t */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13115t implements InterfaceC10411b0<C15655x0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ SocialProfile f46271b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f46272c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC11585S0 f46273d;

        public C13115t(SocialProfile socialProfile, boolean z10, InterfaceC11585S0 interfaceC11585S0) {
            this.f46271b = socialProfile;
            this.f46272c = z10;
            this.f46273d = interfaceC11585S0;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            final SocialProfile socialProfile;
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22183S8 abstractC22183S8 = viewDataBinding instanceof AbstractC22183S8 ? (AbstractC22183S8) viewDataBinding : null;
            if (abstractC22183S8 != null) {
                Context unused = ListenNowEpoxyController.this.mCtx;
                if (C7754c.m10237e() && (socialProfile = this.f46271b) != null) {
                    final InterfaceC11585S0 interfaceC11585S0 = this.f46273d;
                    abstractC22183S8.f72799a0.setOnClickListener(new ViewOnClickListenerC13196q(interfaceC11585S0, socialProfile, 0));
                    abstractC22183S8.f72800b0.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.listennow.r
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            C19981l.m26522d(view);
                            interfaceC11585S0.mo2716A(socialProfile, view);
                        }
                    });
                }
                if (this.f46272c) {
                    ConstraintLayout constraintLayout = abstractC22183S8.f72796X;
                    constraintLayout.setTag(R.id.original_height, Integer.valueOf(constraintLayout.getHeight()));
                    ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams.height = C15557f1.m19400d(abstractC22183S8.f31017d.getContext());
                    constraintLayout.setLayoutParams(layoutParams);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$u */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13116u implements InterfaceC10411b0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Recommendation f46275b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f46276c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3931c.b f46277d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C10151b f46278e;

        public C13116u(Recommendation recommendation, int i10, C3931c.b bVar, C10151b c10151b) {
            this.f46275b = recommendation;
            this.f46276c = i10;
            this.f46277d = bVar;
            this.f46278e = c10151b;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                C10151b c10151b = this.f46278e;
                c10151b.mo14697c(absolutePeekCarousel2);
                c10151b.mo14696a(absolutePeekCarousel2);
            }
            ListenNowEpoxyController.this.logRecommendationImpression(this.f46275b, this.f46276c, this.f46277d);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$v */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13117v implements InterfaceC10423g0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10151b f46279a;

        public C13117v(C10151b c10151b) {
            this.f46279a = c10151b;
        }

        @Override // com.airbnb.epoxy.InterfaceC10423g0
        /* JADX INFO: renamed from: d */
        public final void mo220d(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel) {
            AbsolutePeekCarousel absolutePeekCarousel2 = absolutePeekCarousel;
            if (absolutePeekCarousel2 != null) {
                this.f46279a.mo14697c(absolutePeekCarousel2);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$w */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13118w implements InterfaceC10427i0<C10150a, AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Recommendation f46281b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f46282c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C3931c.b f46283d;

        public C13118w(Recommendation recommendation, int i10, C3931c.b bVar) {
            this.f46281b = recommendation;
            this.f46282c = i10;
            this.f46283d = bVar;
        }

        @Override // com.airbnb.epoxy.InterfaceC10427i0
        /* JADX INFO: renamed from: g */
        public final void mo218g(AbstractC10469w abstractC10469w, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
            if (i10 == 0) {
                ListenNowEpoxyController.this.logRecommendationImpression(this.f46281b, this.f46282c, this.f46283d);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$x */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13119x extends C10581M0 {

        /* JADX INFO: renamed from: f0 */
        public final /* synthetic */ C19964F<ComponentRenderEvent> f46284f0;

        /* JADX INFO: renamed from: g0 */
        public final /* synthetic */ ListenNowEpoxyController f46285g0;

        /* JADX INFO: renamed from: h0 */
        public final /* synthetic */ String f46286h0;

        /* JADX INFO: renamed from: i0 */
        public final /* synthetic */ MediaEntity f46287i0;

        public C13119x(C19964F<ComponentRenderEvent> c19964f, ListenNowEpoxyController listenNowEpoxyController, String str, MediaEntity mediaEntity) {
            this.f46284f0 = c19964f;
            this.f46285g0 = listenNowEpoxyController;
            this.f46286h0 = str;
            this.f46287i0 = mediaEntity;
        }

        /* JADX WARN: Type inference failed for: r9v4, types: [T, com.apple.android.music.figarometrics.events.ComponentRenderEvent] */
        @Override // com.airbnb.epoxy.AbstractC10432l, com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: J */
        public final void mo14691h(AbstractC10432l.a holder, AbstractC10469w<?> abstractC10469w) {
            String str;
            String str2;
            String str3;
            C19981l.m26525g(holder, "holder");
            super.mo14691h(holder, abstractC10469w);
            ViewDataBinding viewDataBinding = holder.f38088a;
            C19981l.m26522d(viewDataBinding);
            boolean z10 = abstractC10469w instanceof C10581M0;
            ListenNowEpoxyController listenNowEpoxyController = this.f46285g0;
            if (z10 && (viewDataBinding instanceof AbstractC22758zb)) {
                C10581M0 c10581m0 = (C10581M0) abstractC10469w;
                String str4 = c10581m0.f38717d0;
                if (str4 != null && str4.length() > 0 && this.f38716c0) {
                    AbstractC22758zb abstractC22758zb = (AbstractC22758zb) viewDataBinding;
                    AbstractC21924D3 abstractC21924D3 = abstractC22758zb.f75774h0;
                    abstractC21924D3.f71464X.setText(c10581m0.f38717d0);
                    View liveBadge = abstractC22758zb.f75770d0;
                    C19981l.m26524f(liveBadge, "liveBadge");
                    CustomTextView upcomingText = abstractC21924D3.f71464X;
                    C19981l.m26524f(upcomingText, "upcomingText");
                    listenNowEpoxyController.animateLiveBadgingTransition(liveBadge, upcomingText);
                } else if (c10581m0.f38716c0 && (str3 = this.f38717d0) != null && str3.length() > 0) {
                    AbstractC22758zb abstractC22758zb2 = (AbstractC22758zb) viewDataBinding;
                    CustomTextView upcomingText2 = abstractC22758zb2.f75774h0.f71464X;
                    C19981l.m26524f(upcomingText2, "upcomingText");
                    View liveBadge2 = abstractC22758zb2.f75770d0;
                    C19981l.m26524f(liveBadge2, "liveBadge");
                    listenNowEpoxyController.animateLiveBadgingTransition(upcomingText2, liveBadge2);
                } else if (!c10581m0.f38716c0 || this.f38716c0) {
                    String str5 = c10581m0.f38717d0;
                    if (str5 == null || str5.length() <= 0 || !((str2 = this.f38717d0) == null || str2.length() == 0)) {
                        String str6 = c10581m0.f38717d0;
                        if (str6 != null && (str = this.f38717d0) != null && !str6.equals(str)) {
                            CustomTextView upcomingText3 = ((AbstractC22758zb) viewDataBinding).f75774h0.f71464X;
                            C19981l.m26524f(upcomingText3, "upcomingText");
                            String str7 = c10581m0.f38717d0;
                            C19981l.m26524f(str7, "upcomingTime(...)");
                            String str8 = this.f38717d0;
                            C19981l.m26524f(str8, "upcomingTime(...)");
                            listenNowEpoxyController.animateLiveBadgingUpdate(upcomingText3, str7, str8);
                        }
                    } else {
                        AbstractC21924D3 abstractC21924D4 = ((AbstractC22758zb) viewDataBinding).f75774h0;
                        abstractC21924D4.f71464X.setText(c10581m0.f38717d0);
                        CustomTextView upcomingText4 = abstractC21924D4.f71464X;
                        C19981l.m26524f(upcomingText4, "upcomingText");
                        listenNowEpoxyController.animateLiveBadgingExpiration(upcomingText4);
                    }
                } else {
                    View liveBadge3 = ((AbstractC22758zb) viewDataBinding).f75770d0;
                    C19981l.m26524f(liveBadge3, "liveBadge");
                    listenNowEpoxyController.animateLiveBadgingExpiration(liveBadge3);
                }
            } else {
                String unused = ListenNowEpoxyController.TAG;
                C19966H c19966h = C19965G.f64588a;
                c19966h.mo26494b(C13119x.class).mo26515i();
                c19966h.mo26494b(abstractC10469w.getClass()).mo26515i();
                c19966h.mo26494b(viewDataBinding.getClass()).mo26515i();
                new Throwable().fillInStackTrace();
            }
            if (z10 && (viewDataBinding instanceof AbstractC22758zb)) {
                MediaEntity mediaEntity = this.f46287i0;
                String explanation = this.f46286h0;
                if (explanation == null) {
                    explanation = mediaEntity.getExplanation();
                }
                String str9 = explanation;
                String str10 = this.f38709V;
                String str11 = ((C10581M0) abstractC10469w).f38709V;
                TextureView videoTexture = ((AbstractC22758zb) viewDataBinding).f75775i0;
                C19981l.m26524f(videoTexture, "videoTexture");
                if (listenNowEpoxyController.cardNeedsVideoPreparation(str10, str11, videoTexture, str9)) {
                    String unused2 = ListenNowEpoxyController.TAG;
                    this.f46284f0.f64587a = listenNowEpoxyController.prepareVideoForCard(this.f38709V, videoTexture, str9, mediaEntity.getId(), "PosterItem");
                }
            }
        }

        /* JADX WARN: Type inference failed for: r7v6, types: [T, com.apple.android.music.figarometrics.events.ComponentRenderEvent] */
        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public final void mo2366u(AbstractC10432l.a vh2) {
            C19981l.m26525g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f38088a;
            AbstractC22758zb abstractC22758zb = viewDataBinding instanceof AbstractC22758zb ? (AbstractC22758zb) viewDataBinding : null;
            if (abstractC22758zb != null) {
                String str = abstractC22758zb.f75782p0;
                TextureView videoTexture = abstractC22758zb.f75775i0;
                C19981l.m26524f(videoTexture, "videoTexture");
                String explanation = this.f46286h0;
                MediaEntity mediaEntity = this.f46287i0;
                if (explanation == null) {
                    explanation = mediaEntity.getExplanation();
                }
                this.f46284f0.f64587a = this.f46285g0.prepareVideoForCard(str, videoTexture, explanation, mediaEntity.getId(), "PosterItem");
            }
        }

        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public final void mo10216v(AbstractC10432l.a vh2) {
            C19981l.m26525g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f38088a;
            AbstractC22758zb abstractC22758zb = viewDataBinding instanceof AbstractC22758zb ? (AbstractC22758zb) viewDataBinding : null;
            if (abstractC22758zb != null) {
                TextureView videoTexture = abstractC22758zb.f75775i0;
                C19981l.m26524f(videoTexture, "videoTexture");
                this.f46285g0.cleanupVideoForCard(videoTexture, this.f46284f0.f64587a);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$y */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13120y implements InterfaceC10411b0<C10581M0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public Integer f46288a;

        /* JADX INFO: renamed from: b */
        public Integer f46289b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaEntity f46290c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ListenNowEpoxyController f46291d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Recommendation f46292e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f46293f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ EditorialVideo f46294g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ MutableLiveData<String[]> f46295h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f46296j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC11585S0 f46297k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ InterfaceC9141K<String[]> f46298l;

        public C13120y(MediaEntity mediaEntity, ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation, String str, EditorialVideo editorialVideo, MutableLiveData<String[]> mutableLiveData, boolean z10, InterfaceC11585S0 interfaceC11585S0, InterfaceC9141K<String[]> interfaceC9141K) {
            this.f46290c = mediaEntity;
            this.f46291d = listenNowEpoxyController;
            this.f46292e = recommendation;
            this.f46293f = str;
            this.f46294g = editorialVideo;
            this.f46295h = mutableLiveData;
            this.f46296j = z10;
            this.f46297k = interfaceC11585S0;
            this.f46298l = interfaceC9141K;
        }

        /* JADX INFO: renamed from: a */
        public final void m16821a(AbstractC22758zb abstractC22758zb) {
            int i10;
            Integer num = this.f46288a;
            if (num != null) {
                if (TextUtils.isEmpty(abstractC22758zb.f75783q0)) {
                    i10 = 3;
                } else {
                    i10 = num.intValue() == 1 ? 2 : 1;
                }
                abstractC22758zb.f75772f0.setMaxLines(i10);
            }
            Integer num2 = this.f46289b;
            if (num != null && num2 != null) {
                int iIntValue = num2.intValue() + num.intValue();
                CustomTextView customTextView = abstractC22758zb.f75766Z;
                if (iIntValue == 1) {
                    customTextView.setMaxLines(2);
                } else if (iIntValue != 2) {
                    customTextView.setVisibility(8);
                } else {
                    customTextView.setMaxLines(1);
                }
            }
            this.f46288a = null;
            this.f46289b = null;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, final int i10) {
            InterfaceC9141K<String[]> interfaceC9141K;
            final C10581M0 c10581m0 = (C10581M0) abstractC10469w;
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22758zb abstractC22758zb = viewDataBinding instanceof AbstractC22758zb ? (AbstractC22758zb) viewDataBinding : null;
            if (abstractC22758zb != null) {
                abstractC22758zb.f75773g0.post(new RunnableC2794v(this, 2, abstractC22758zb));
                RunnableC2800w runnableC2800w = new RunnableC2800w(this, 5, abstractC22758zb);
                CustomTextView customTextView = abstractC22758zb.f75772f0;
                customTextView.post(runnableC2800w);
                final MediaEntity mediaEntity = this.f46290c;
                boolean z10 = mediaEntity instanceof Playlist;
                ListenNowEpoxyController listenNowEpoxyController = this.f46291d;
                customTextView.setContentDescription(z10 ? listenNowEpoxyController.getChinAccessibilitySubtitle((Playlist) mediaEntity) : mediaEntity.getSubtitle());
                final Bundle bundle = new Bundle();
                bundle.putBoolean("KEY_IS_LIVE_NOW", this.f46296j);
                final InterfaceC11585S0 interfaceC11585S0 = this.f46297k;
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.listennow.s
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        String str;
                        view.setTag(R.id.metrics_target_type, ClickEvent.ClickTargetType.powerSwooshItem);
                        C10581M0 c10581m1 = c10581m0;
                        String str2 = null;
                        view.setTag(R.id.metrics_location_heading, c10581m1 != null ? c10581m1.f38703H : null);
                        if (c10581m1 != null && (str = c10581m1.f38711X) != null) {
                            str2 = str;
                        } else if (c10581m1 != null) {
                            str2 = c10581m1.f38712Y;
                        }
                        view.setTag(R.id.metrics_location_description, str2);
                        interfaceC11585S0.mo2719j(mediaEntity, view, i10, bundle);
                    }
                };
                ConstraintLayout constraintLayout = abstractC22758zb.f75765Y;
                constraintLayout.setOnClickListener(onClickListener);
                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.listennow.t
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        C19981l.m26522d(view);
                        return interfaceC11585S0.mo2721q(mediaEntity, view, i10, null);
                    }
                });
                Recommendation recommendation = this.f46292e;
                C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22758zb.f31017d, i10, "PosterItem", recommendation.getId(), null, 96);
                bVarM16932c.f13410j = mediaEntity.getExplanation();
                bVarM16932c.f13411k = this.f46293f;
                EditorialVideo editorialVideo = this.f46294g;
                bVarM16932c.f13412l = (editorialVideo != null ? editorialVideo.getVideo() : null) != null;
                C3932d impressionLogger = listenNowEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6038k(bVarM16932c.m6022a(), recommendation.getId());
                }
                abstractC22758zb.f31017d.setTag(R.id.metrics_position_index, Integer.valueOf(i10));
                if (mediaEntity.getPersistentId() != null) {
                    MutableLiveData<String[]> mutableLiveData = this.f46295h;
                    if (mutableLiveData.getValue() == null) {
                        abstractC22758zb.mo11685g0(listenNowEpoxyController.mViewLifecycleOwner);
                        InterfaceC9131C interfaceC9131C = listenNowEpoxyController.mViewLifecycleOwner;
                        if (interfaceC9131C != null && (interfaceC9141K = this.f46298l) != null) {
                            mutableLiveData.observe(interfaceC9131C, (InterfaceC9141K<? super String[]>) interfaceC9141K);
                        }
                        CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null, false);
                        if (collectionItemView != null) {
                            EnumC11551N.INSTANCE.m15830w(new DelegatingCollectionItemView(collectionItemView, mutableLiveData, false, 4, null));
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$z */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13121z implements InterfaceC10425h0<C10581M0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f46299a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Recommendation f46300b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f46301c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ListenNowEpoxyController f46302d;

        public C13121z(MediaEntity mediaEntity, Recommendation recommendation, String str, ListenNowEpoxyController listenNowEpoxyController) {
            this.f46299a = mediaEntity;
            this.f46300b = recommendation;
            this.f46301c = str;
            this.f46302d = listenNowEpoxyController;
        }

        @Override // com.airbnb.epoxy.InterfaceC10425h0
        /* JADX INFO: renamed from: a */
        public final void mo4045a(AbstractC10432l abstractC10432l, AbstractC10432l.a aVar, float f10, float f11, int i10, int i11) {
            ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
            AbstractC22758zb abstractC22758zb = viewDataBinding instanceof AbstractC22758zb ? (AbstractC22758zb) viewDataBinding : null;
            if (abstractC22758zb != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = abstractC22758zb.f75775i0.getSurfaceTextureListener();
                if (abstractC22758zb.f75782p0 == null || !(surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d)) {
                    return;
                }
                if (f11 == 100.0f || f11 == 0.0f) {
                    String unused = ListenNowEpoxyController.TAG;
                    ((TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener).mo7364c();
                }
                MediaEntity mediaEntity = this.f46299a;
                Recommendation recommendation = this.f46300b;
                ListenNowEpoxyController listenNowEpoxyController = this.f46302d;
                String str = this.f46301c;
                if (f11 >= 60.0f && f10 >= 99.0f) {
                    TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
                    if (!textureViewSurfaceTextureListenerC7945d.mo7364c()) {
                        textureViewSurfaceTextureListenerC7945d.mo7363b();
                        C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22758zb.f31017d, -1, "PosterItem", recommendation.getId(), null, 96);
                        bVarM16932c.f13410j = mediaEntity.getExplanation();
                        bVarM16932c.f13411k = str;
                        bVarM16932c.f13412l = true;
                        bVarM16932c.f13413m = true;
                        C3932d impressionLogger = listenNowEpoxyController.getImpressionLogger();
                        if (impressionLogger != null) {
                            impressionLogger.m6038k(bVarM16932c.m6022a(), recommendation.getId());
                            return;
                        }
                        return;
                    }
                }
                if (f11 < 60.0f || f10 < 99.0f) {
                    TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d2 = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
                    if (textureViewSurfaceTextureListenerC7945d2.mo7364c()) {
                        textureViewSurfaceTextureListenerC7945d2.mo7362a();
                        C3931c.b bVarM16932c2 = C13332c.m16932c(mediaEntity, abstractC22758zb.f31017d, -1, "PosterItem", recommendation.getId(), null, 96);
                        bVarM16932c2.f13410j = mediaEntity.getExplanation();
                        bVarM16932c2.f13411k = str;
                        bVarM16932c2.f13412l = true;
                        bVarM16932c2.f13413m = false;
                        C3932d impressionLogger2 = listenNowEpoxyController.getImpressionLogger();
                        if (impressionLogger2 != null) {
                            impressionLogger2.m6038k(bVarM16932c2.m6022a(), recommendation.getId());
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ListenNowEpoxyController(Context mCtx, ListenNowViewModel mViewModel, InterfaceC21222a<Unit> onShowLocationPicker, C7753b mSocialBadging, InterfaceC9131C viewLifecycleOwner) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        C19981l.m26525g(mCtx, "mCtx");
        C19981l.m26525g(mViewModel, "mViewModel");
        C19981l.m26525g(onShowLocationPicker, "onShowLocationPicker");
        C19981l.m26525g(mSocialBadging, "mSocialBadging");
        C19981l.m26525g(viewLifecycleOwner, "viewLifecycleOwner");
        this.mCtx = mCtx;
        this.mViewModel = mViewModel;
        this.onShowLocationPicker = onShowLocationPicker;
        this.mSocialBadging = mSocialBadging;
        this.POWER_SWOOSH_ITEMS_ON_SCREEN = mCtx.getResources().getInteger(R.integer.listen_now_power_swoosh_items_on_screen);
        this.STANDARD_SWOOSH_ITEMS_ON_SCREEN = mCtx.getResources().getInteger(R.integer.listen_now_standard_swoosh_items_on_screen);
        this.endSpacing = mCtx.getResources().getDimensionPixelSize(R.dimen.endMargin);
        this.itemSpacing = mCtx.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_item_spacing_gutter);
        this.peek = mCtx.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_peek);
        this.mViewLifecycleOwner = viewLifecycleOwner;
        this.mBindingComp = new C22245W2();
        this.duplicateIds = new LinkedHashMap();
        this.mInflectionPtsLookupIds = new LinkedHashSet();
        this.debouncedLookupInflectionPoints = C8535l.m11031b(new C9880d(viewLifecycleOwner, 1, this));
        this.countDownToLiveEvent = C8535l.m11031b(new C3791g(viewLifecycleOwner, 2, this));
        this.mUpcomingLiveEvents = new TreeSet<>(new C13099g0());
        this.mUpcomingEventsLiveData = C8535l.m11031b(new C9570n(viewLifecycleOwner, 2, this));
        this.mRecommendationsToRefresh = C8535l.m11031b(new C2946C0(2));
        this.mCompDisposable = C8535l.m11031b(new C5769F(2));
        this.mImpressionRecyclerViews = C8535l.m11031b(new C5770G(5));
        this.mSocialHelper = C8535l.m11031b(new C1326i(3));
        this.mRemovedRecommendedFriendIds = C8535l.m11031b(new C2058I0(2));
        this.mRecyclerViewAttachStateChangeListener = new ViewOnAttachStateChangeListenerC13097f0();
        this.mMotionMgrRegistry = new C7943b();
        C10152c c10152c = new C10152c();
        this.mEpoxyVisRegistry = c10152c;
        this.mParentVisibilityTracker = new C10151b(c10152c);
        viewLifecycleOwner.getLifecycle().mo12769a(new C13086a(viewLifecycleOwner, this));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ac  */
    private final C3931c.b addSectionHeader(Recommendation reco, InterfaceC11585S0 viewCtrl, String headerTitle, boolean includeBottomMargin) {
        boolean z10;
        String strM25809c;
        SpannableString spannableString;
        boolean zBooleanValue;
        Relationship relationship;
        MediaEntity[] entities;
        Attributes attributes = reco.getAttributes();
        if (!C19981l.m26521c(attributes != null ? attributes.getKind() : null, Recommendation.AttributeKind.CONCERTS_FOR_YOU)) {
            Attributes attributes2 = reco.getAttributes();
            if (!C19981l.m26521c(attributes2 != null ? attributes2.getKind() : null, Recommendation.DisplayKind.MUSIC_CONCERTS_EMPTY_SHELF)) {
                Map<String, Relationship> relationships = reco.getRelationships();
                MediaEntity mediaEntity = (relationships == null || (relationship = relationships.get(Relationship.PRIMARY_CONTENT)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities);
                C8543t c8543t = C19876d.f64268a;
                C19876d.a.m26333a(this, this.mCtx, this.mBindingComp, reco, mediaEntity, viewCtrl, headerTitle, reco.hasSeeAll(), includeBottomMargin);
                return null;
            }
        }
        String str = headerTitle;
        C8543t c8543t2 = C19876d.f64268a;
        Context ctx = this.mCtx;
        Boolean boolHasSeeAll = reco.hasSeeAll();
        C1330m c1330m = new C1330m(this, 7);
        C19981l.m26525g(ctx, "ctx");
        C19981l.m26525g(viewCtrl, "viewCtrl");
        Attributes attributes3 = reco.getAttributes();
        int i10 = 0;
        if (C19981l.m26521c(attributes3 != null ? attributes3.getKind() : null, Recommendation.AttributeKind.CONCERTS_FOR_YOU)) {
            z10 = true;
        } else {
            Attributes attributes4 = reco.getAttributes();
            if (C19981l.m26521c(attributes4 != null ? attributes4.getKind() : null, Recommendation.DisplayKind.MUSIC_CONCERTS_EMPTY_SHELF)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (z10) {
            strM25809c = C19458r.m25809c();
            if (strM25809c.length() <= 0) {
                strM25809c = null;
            }
            Boolean bool = C19458r.f62499o;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                synchronized (C19458r.f62485a) {
                    Boolean bool2 = C19458r.f62499o;
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        C7858c c7858c = C4087Y.f13770a;
                        Boolean bool3 = (Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new C19460s(2, null));
                        boolean zBooleanValue2 = bool3.booleanValue();
                        C19458r.f62499o = bool3;
                        zBooleanValue = zBooleanValue2;
                    }
                }
            }
            if (zBooleanValue) {
                C15564i.f52666a.getClass();
                if (C20117a.m26661a(ctx, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    i10 = R.drawable.concerts_sectionheader_locationfill;
                } else {
                    C19458r.m25812h(null, null);
                }
            } else {
                i10 = R.drawable.ic_location_on;
            }
        } else {
            strM25809c = null;
        }
        C10563G0 c10563g0 = new C10563G0();
        c10563g0.m14988p("recommendation:" + reco.getId() + ":title");
        Boolean bool4 = Boolean.TRUE;
        if (C19981l.m26521c(boolHasSeeAll, bool4)) {
            spannableString = C19876d.a.m26342j(ctx, str);
        } else {
            if (str == null) {
                str = " ";
            }
            spannableString = new SpannableString(str);
        }
        c10563g0.m14991t();
        c10563g0.f38608y = !includeBottomMargin;
        c10563g0.m14991t();
        c10563g0.f38606l = spannableString;
        String subtitle = reco.getSubtitle();
        c10563g0.m14991t();
        c10563g0.f38607x = subtitle;
        c10563g0.m14991t();
        c10563g0.f38603L = strM25809c;
        c10563g0.m14991t();
        c10563g0.f38604M = i10;
        C14735r c14735r = C19981l.m26521c(boolHasSeeAll, bool4) ? new C14735r(reco, viewCtrl, ctx) : null;
        c10563g0.m14991t();
        if (c14735r == null) {
            c10563g0.f38602H = null;
        } else {
            c10563g0.f38602H = new ViewOnClickListenerC10448q0(c14735r);
        }
        C19874b c19874b = new C19874b(boolHasSeeAll, reco, z10, c1330m);
        c10563g0.m14991t();
        c10563g0.f38605k = c19874b;
        add(c10563g0);
        return null;
    }

    public static /* synthetic */ C3931c.b addSectionHeader$default(ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation, InterfaceC11585S0 interfaceC11585S0, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = recommendation.getTitle();
        }
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        return listenNowEpoxyController.addSectionHeader(recommendation, interfaceC11585S0, str, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addSectionHeader$lambda$24(ListenNowEpoxyController listenNowEpoxyController) {
        listenNowEpoxyController.onShowLocationPicker.invoke();
        return Unit.f64582a;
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
        Unit unit = Unit.f64582a;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(expiredView, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) property2, 0.0f));
        objectAnimatorOfPropertyValuesHolder2.setInterpolator(new PathInterpolator(0.25f, 0.0f, 1.0f, 0.2f));
        objectAnimatorOfPropertyValuesHolder2.setDuration(250L);
        animatorSet.playSequentially(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder2);
        animatorSet.addListener(new C13094e(expiredView));
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animateLiveBadgingTransition(View appearingView, View hiddenView) {
        float dimension = this.mCtx.getResources().getDimension(R.dimen.entitled_live_badge_height);
        if (!C19422c.m25776b().equals(this.mCtx.getString(R.string.setting_anim_standard))) {
            hiddenView.setVisibility(0);
            hiddenView.setPivotY(dimension);
            appearingView.setPivotY(0.0f);
            appearingView.setRotationX(-90.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.ROTATION_X;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(hiddenView, (Property<View, Float>) property, 0.0f, -90.0f);
            objectAnimatorOfFloat.setDuration(1000L);
            objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
            Unit unit = Unit.f64582a;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(appearingView, (Property<View, Float>) property, appearingView.getRotationX(), 0.0f);
            objectAnimatorOfFloat2.setStartDelay(250L);
            objectAnimatorOfFloat2.setDuration(1000L);
            objectAnimatorOfFloat2.setInterpolator(new BounceInterpolator());
            animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.addListener(new C13100h(hiddenView));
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
        objectAnimatorOfPropertyValuesHolder.addListener(new C13096f(hiddenView));
        Unit unit2 = Unit.f64582a;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(appearingView, PropertyValuesHolder.ofFloat((Property<?, Float>) property2, 1.1f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) property3, 1.1f, 1.0f));
        objectAnimatorOfPropertyValuesHolder2.setInterpolator(new OvershootInterpolator(4.0f));
        objectAnimatorOfPropertyValuesHolder2.setDuration(325L);
        objectAnimatorOfPropertyValuesHolder2.addListener(new C13098g(appearingView));
        animatorSet2.playSequentially(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder2);
        animatorSet2.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animateLiveBadgingUpdate(TextView updateView, String previousValue, String currentValue) {
        float dimension = this.mCtx.getResources().getDimension(R.dimen.entitled_live_badge_height);
        if (!C19422c.m25776b().equals(this.mCtx.getString(R.string.setting_anim_standard))) {
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.ROTATION_X;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(updateView, (Property<TextView, Float>) property, 0.0f, -90.0f);
            objectAnimatorOfFloat.setDuration(1000L);
            objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
            objectAnimatorOfFloat.addListener(new C13106k(dimension, updateView, previousValue));
            Unit unit = Unit.f64582a;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(updateView, (Property<TextView, Float>) property, -90.0f, 0.0f);
            objectAnimatorOfFloat2.setStartDelay(250L);
            objectAnimatorOfFloat2.setDuration(1000L);
            objectAnimatorOfFloat2.setInterpolator(new BounceInterpolator());
            objectAnimatorOfFloat2.addListener(new C13107l(updateView, currentValue));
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
        objectAnimatorOfPropertyValuesHolder.addListener(new C13102i(dimension, updateView, previousValue));
        Unit unit2 = Unit.f64582a;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(updateView, PropertyValuesHolder.ofFloat((Property<?, Float>) property2, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) property3, 1.0f));
        objectAnimatorOfPropertyValuesHolder2.setInterpolator(new OvershootInterpolator(4.0f));
        objectAnimatorOfPropertyValuesHolder2.setDuration(325L);
        objectAnimatorOfPropertyValuesHolder2.addListener(new C13104j(dimension, updateView, currentValue));
        animatorSet2.playSequentially(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder2);
        animatorSet2.start();
    }

    private final void buildCircleCoverShelf(final Recommendation reco, final int index, InterfaceC11585S0 viewCtrl) {
        Relationship relationship;
        MediaEntity[] entities;
        C15603v1 c15603v1;
        final C3931c.b bVarAddSectionHeader$default = addSectionHeader$default(this, reco, viewCtrl, null, false, 12, null);
        Map<String, Relationship> relationships = reco.getRelationships();
        if (relationships == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) {
            return;
        }
        C13109n c13109n = new C13109n();
        c13109n.m14988p("recommendation:" + reco.getId() + ":carousel");
        c13109n.m14685G((float) this.mCtx.getResources().getInteger(R.integer.grid_c_column_count));
        c13109n.m14690L(this.peek);
        c13109n.m14689K(new Carousel.C10380b(this.endSpacing, this.mCtx.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top), this.endSpacing, this.mCtx.getResources().getDimensionPixelSize(R.dimen.listen_now_standard_swoosh_margin_bottom), this.itemSpacing));
        c13109n.m14683E(reco.getId());
        C10152c registry = this.mEpoxyVisRegistry;
        C19981l.m26525g(registry, "registry");
        final C10151b c10151b = new C10151b(registry);
        c10151b.f38019k = 20;
        c13109n.m14686H(new InterfaceC10411b0() { // from class: com.apple.android.music.listennow.d
            @Override // com.airbnb.epoxy.InterfaceC10411b0
            public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
                ListenNowEpoxyController listenNowEpoxyController = this.f46453a;
                Recommendation recommendation = reco;
                C10151b c10151b2 = c10151b;
                ListenNowEpoxyController.buildCircleCoverShelf$lambda$87$lambda$84$lambda$73(listenNowEpoxyController, recommendation, index, bVarAddSectionHeader$default, c10151b2, (C10150a) abstractC10469w, (AbsolutePeekCarousel) obj, i10);
            }
        });
        c13109n.m14687I(new C2307t(c10151b, 4));
        c13109n.m14688J(new InterfaceC10427i0() { // from class: com.apple.android.music.listennow.e
            @Override // com.airbnb.epoxy.InterfaceC10427i0
            /* JADX INFO: renamed from: g */
            public final void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
                ListenNowEpoxyController.buildCircleCoverShelf$lambda$87$lambda$84$lambda$76(this.f46458a, reco, index, bVarAddSectionHeader$default, (C10150a) abstractC10469w, (AbsolutePeekCarousel) obj, i10);
            }
        });
        reco.getId();
        reco.getTitle();
        ArrayList arrayList = new ArrayList();
        for (MediaEntity mediaEntity : entities) {
            if (mediaEntity.getAttributes() != null) {
                c15603v1 = new C15603v1();
                c15603v1.m14988p("recommendation:" + reco.getId() + ":relationship:" + mediaEntity.getId());
                String title = mediaEntity.getTitle();
                c15603v1.m14991t();
                c15603v1.f52896Q = title;
                boolean zIsExplicit = mediaEntity.isExplicit();
                c15603v1.m14991t();
                c15603v1.f52902Y = zIsExplicit;
                boolean zM15436g = C10746b.c.m15436g(mediaEntity);
                c15603v1.m14991t();
                c15603v1.f52903Z = zM15436g;
                String imageUrl = mediaEntity.getImageUrl();
                c15603v1.m14991t();
                c15603v1.f52911y = imageUrl;
                String artworkBGColor = mediaEntity.getArtworkBGColor();
                c15603v1.m14991t();
                c15603v1.f52893H = artworkBGColor;
                Integer numValueOf = Integer.valueOf(mediaEntity.getContentType());
                c15603v1.m14991t();
                c15603v1.f52899V = numValueOf;
                EnumC12444i0 enumC12444i0 = mediaEntity.getContentType() == 6 ? EnumC12444i0.CIRCLE : EnumC12444i0.SQUARE;
                c15603v1.m14991t();
                c15603v1.f52895M = enumC12444i0;
                float imageAspectRatio = mediaEntity.getImageAspectRatio();
                c15603v1.m14991t();
                c15603v1.f52900W = imageAspectRatio;
                C13108m c13108m = new C13108m(mediaEntity, reco, this, viewCtrl);
                c15603v1.m14991t();
                c15603v1.f52908k = c13108m;
                C1602w c1602w = new C1602w(this, 5);
                c15603v1.m14991t();
                c15603v1.f52909l = c1602w;
                C2634T0 c2634t0 = new C2634T0(mediaEntity, this, reco);
                c15603v1.m14991t();
                c15603v1.f52910x = c2634t0;
            } else {
                c15603v1 = null;
            }
            if (c15603v1 != null) {
                arrayList.add(c15603v1);
            }
        }
        c13109n.m14684F(arrayList);
        add(c13109n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildCircleCoverShelf$lambda$87$lambda$84$lambda$73(ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation, int i10, C3931c.b bVar, C10395M c10395m, C10150a c10150a, AbsolutePeekCarousel absolutePeekCarousel, int i11) {
        if (absolutePeekCarousel != null) {
            c10395m.mo14697c(absolutePeekCarousel);
            c10395m.mo14696a(absolutePeekCarousel);
        }
        listenNowEpoxyController.logRecommendationImpression(recommendation, i10, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildCircleCoverShelf$lambda$87$lambda$84$lambda$75(C10395M c10395m, C10150a c10150a, AbsolutePeekCarousel absolutePeekCarousel) {
        if (absolutePeekCarousel != null) {
            c10395m.mo14697c(absolutePeekCarousel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildCircleCoverShelf$lambda$87$lambda$84$lambda$76(ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation, int i10, C3931c.b bVar, C10150a c10150a, AbsolutePeekCarousel absolutePeekCarousel, int i11) {
        if (i11 == 0) {
            listenNowEpoxyController.logRecommendationImpression(recommendation, i10, bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildCircleCoverShelf$lambda$87$lambda$84$lambda$83$lambda$82$lambda$79 */
    public static final void m16786x62a5b000(ListenNowEpoxyController listenNowEpoxyController, C15603v1 c15603v1, AbstractC10432l.a aVar) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22088Me abstractC22088Me = viewDataBinding instanceof AbstractC22088Me ? (AbstractC22088Me) viewDataBinding : null;
        if (abstractC22088Me != null) {
            abstractC22088Me.f72294c0.getLayoutParams().height = listenNowEpoxyController.mCtx.getResources().getInteger(R.integer.custom_wrap_content);
            abstractC22088Me.f72293b0.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildCircleCoverShelf$lambda$87$lambda$84$lambda$83$lambda$82$lambda$81 */
    public static final void m16787x62a5b017(MediaEntity mediaEntity, ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation, C15603v1 c15603v1, AbstractC10432l.a aVar, int i10) {
        C3932d c3932d;
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22088Me abstractC22088Me = viewDataBinding instanceof AbstractC22088Me ? (AbstractC22088Me) viewDataBinding : null;
        if (abstractC22088Me != null) {
            mediaEntity.getTitle();
            mediaEntity.getId();
            if (i10 != 5) {
                if (i10 == 6 && (c3932d = listenNowEpoxyController.impressionLogger) != null) {
                    c3932d.m6036i(mediaEntity, recommendation.getId());
                    return;
                }
                return;
            }
            C3932d c3932d2 = listenNowEpoxyController.impressionLogger;
            C3931c c3931cM6031d = c3932d2 != null ? c3932d2.m6031d(mediaEntity, recommendation.getId()) : null;
            if (c3931cM6031d != null) {
                c3931cM6031d.m6021a();
                return;
            }
            Object tag = abstractC22088Me.f31017d.getTag(R.id.metrics_position_index);
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            C3931c.b bVarM16932c = C13332c.m16932c(mediaEntity, abstractC22088Me.f31017d, num != null ? num.intValue() : -1, "ShelfItem", recommendation.getId(), null, 96);
            C3932d c3932d3 = listenNowEpoxyController.impressionLogger;
            if (c3932d3 != null) {
                c3932d3.m6038k(bVarM16932c.m6022a(), recommendation.getId());
            }
        }
    }

    private final void buildConcertTooltip(Recommendation reco, boolean hasLocationSet, int index, C3931c.b seeAllImpression) {
        float dimensionPixelSize = this.mCtx.getResources().getDimensionPixelSize(R.dimen.endMargin);
        C13090c concertTooltipConfig = getConcertTooltipConfig(reco);
        if (concertTooltipConfig == null) {
            return;
        }
        C10584O c10584o = new C10584O();
        c10584o.m14988p("concert_tooltip_item");
        c10584o.m14991t();
        c10584o.f38757y = concertTooltipConfig.f46218b;
        c10584o.m14991t();
        c10584o.f38750H = concertTooltipConfig.f46219c;
        c10584o.m14991t();
        c10584o.f38751L = concertTooltipConfig.f46220d;
        Integer numValueOf = Integer.valueOf(this.mCtx.getColor(R.color.secondary_label_color));
        c10584o.m14991t();
        c10584o.f38756x = numValueOf;
        c10584o.m14991t();
        c10584o.f38752M = !hasLocationSet;
        int i10 = hasLocationSet ? 0 : R.drawable.ic_concerts_music_note_ticket;
        c10584o.m14991t();
        c10584o.f38753Q = i10;
        c10584o.m14991t();
        c10584o.f38755l = dimensionPixelSize;
        C13110o c13110o = new C13110o(reco, index, seeAllImpression);
        c10584o.m14991t();
        c10584o.f38754k = c13110o;
        add(c10584o);
    }

    private final void buildFriendsUpsell(Recommendation reco, int index, InterfaceC11585S0 viewCtrl) {
        Relationship relationship;
        MediaEntity[] entities;
        if (((Boolean) C19403T0.m25717e().m25679d(C19403T0.f62136d, Boolean.FALSE)).booleanValue()) {
            return;
        }
        viewCtrl.mo15843l(new C13111p());
        Map<String, Relationship> relationships = reco.getRelationships();
        if (relationships == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) {
            return;
        }
        reco.getId();
        reco.getTitle();
        MediaEntity mediaEntity = (MediaEntity) C10075n.m14359S(entities);
        if (mediaEntity == null || mediaEntity.getAttributes() == null) {
            return;
        }
        C10576K1 c10576k1 = new C10576K1();
        c10576k1.m14988p("recommendation:" + reco.getId() + ":relationship:" + mediaEntity.getId());
        String imageUrl = mediaEntity.getImageUrl();
        c10576k1.m14991t();
        c10576k1.f38670x = imageUrl;
        String title = mediaEntity.getTitle();
        c10576k1.m14991t();
        c10576k1.f38671y = title;
        String subtitle = mediaEntity.getSubtitle();
        c10576k1.m14991t();
        c10576k1.f38665H = subtitle;
        String action = mediaEntity.getAction();
        c10576k1.m14991t();
        c10576k1.f38666L = action;
        Integer numValueOf = Integer.valueOf(mediaEntity.getContentType());
        c10576k1.m14991t();
        c10576k1.f38667M = numValueOf;
        C13112q c13112q = new C13112q(mediaEntity, index, reco, this, viewCtrl);
        c10576k1.m14991t();
        c10576k1.f38668k = c13112q;
        C13113r c13113r = new C13113r(mediaEntity, this, reco, index);
        c10576k1.m14991t();
        c10576k1.f38669l = c13113r;
        add(c10576k1);
    }

    private final void buildInContentConcertTooltip(Recommendation reco, int index, InterfaceC11585S0 viewCtrl, C19328B concertLocationSnapshot) {
        boolean zBooleanValue;
        if (C19360w.m25663c()) {
            boolean z10 = concertLocationSnapshot != null;
            Boolean bool = C19458r.f62501q;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                synchronized (C19458r.f62485a) {
                    Boolean bool2 = C19458r.f62501q;
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        C7858c c7858c = C4087Y.f13770a;
                        Boolean bool3 = (Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new C19462t(2, null));
                        boolean zBooleanValue2 = bool3.booleanValue();
                        C19458r.f62501q = bool3;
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
    public static final void buildModels$lambda$22$lambda$17(boolean z10, C15655x0 c15655x0, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22183S8 abstractC22183S8 = viewDataBinding instanceof AbstractC22183S8 ? (AbstractC22183S8) viewDataBinding : null;
        if (abstractC22183S8 == null || !z10) {
            return;
        }
        ConstraintLayout headerPageCListenNowContainer = abstractC22183S8.f72796X;
        headerPageCListenNowContainer.setTag(R.id.original_height, Integer.valueOf(headerPageCListenNowContainer.getHeight()));
        C19981l.m26524f(headerPageCListenNowContainer, "headerPageCListenNowContainer");
        ViewGroup.LayoutParams layoutParams = headerPageCListenNowContainer.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = C15557f1.m19400d(abstractC22183S8.f31017d.getContext());
        headerPageCListenNowContainer.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$22$lambda$21(boolean z10, C15655x0 c15655x0, AbstractC10432l.a aVar) {
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22183S8 abstractC22183S8 = viewDataBinding instanceof AbstractC22183S8 ? (AbstractC22183S8) viewDataBinding : null;
        if (abstractC22183S8 == null || !z10) {
            return;
        }
        ConstraintLayout headerPageCListenNowContainer = abstractC22183S8.f72796X;
        Object tag = headerPageCListenNowContainer.getTag(R.id.original_height);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        if (num != null) {
            int iIntValue = num.intValue();
            C19981l.m26524f(headerPageCListenNowContainer, "headerPageCListenNowContainer");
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
    private final boolean buildPowerSwoosh(Recommendation reco, Map<String, ? extends List<C15588t0<String, SocialProfile>>> badgingMap, Map<String, InflectionPoints> idToInflectionPtsMap, int index, InterfaceC11585S0 viewCtrl, boolean isMediaLibReady, boolean isMotionEnabled) {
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
        C22245W2 c22245w2;
        Integer numValueOf2;
        String hlsVideoUrl;
        String strM2886q0;
        String str;
        boolean zHasGradient;
        String str2;
        Object obj;
        C13119x c13119x;
        String editorialArtworkImageUrl2;
        String str3;
        List<C8544u<String, String, String>> list;
        String str4;
        String editorialArtworkBGColor3;
        float f10;
        float fPow;
        float fPow2;
        float fPow3;
        float f11;
        float f12;
        float f13;
        C8544u c8544u;
        C15493F.a aVar;
        boolean zHasExplanations = hasExplanations(reco);
        C3931c.b bVarAddSectionHeader$default = addSectionHeader$default(this, reco, viewCtrl, null, true, 4, null);
        ListenNowEpoxyController listenNowEpoxyController = this;
        Map<String, Relationship> relationships = reco.getRelationships();
        if (relationships == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) {
            return false;
        }
        C13065F c13065f = listenNowEpoxyController.new C13065F();
        String str5 = "recommendation:";
        c13065f.m14988p("recommendation:" + reco.getId() + ":carousel");
        c13065f.m14685G((float) listenNowEpoxyController.POWER_SWOOSH_ITEMS_ON_SCREEN);
        int i11 = (listenNowEpoxyController.mCtx.getResources().getDisplayMetrics().widthPixels - listenNowEpoxyController.endSpacing) - listenNowEpoxyController.peek;
        int i12 = listenNowEpoxyController.STANDARD_SWOOSH_ITEMS_ON_SCREEN;
        int iM29134b = C22829a.m29134b((i11 - (listenNowEpoxyController.itemSpacing * i12)) / i12);
        TypedValue typedValue = new TypedValue();
        listenNowEpoxyController.mCtx.getResources().getValue(R.dimen.power_swoosh_peek_standard_items, typedValue, true);
        float f14 = typedValue.getFloat();
        TypedValue typedValue2 = new TypedValue();
        listenNowEpoxyController.mCtx.getResources().getValue(R.dimen.power_swoosh_peek_item_spacings, typedValue2, true);
        c13065f.m14690L(C22829a.m29134b((listenNowEpoxyController.itemSpacing * typedValue2.getFloat()) + (iM29134b * f14) + listenNowEpoxyController.peek));
        c13065f.m14689K(new Carousel.C10380b(listenNowEpoxyController.endSpacing, listenNowEpoxyController.mCtx.getResources().getDimensionPixelSize(R.dimen.power_swoosh_margin_top), listenNowEpoxyController.endSpacing, listenNowEpoxyController.mCtx.getResources().getDimensionPixelSize(R.dimen.power_swoosh_margin_bottom), listenNowEpoxyController.itemSpacing));
        c13065f.m14683E(reco.getId());
        C10152c registry = listenNowEpoxyController.mEpoxyVisRegistry;
        C19981l.m26525g(registry, "registry");
        C10151b c10151b = new C10151b(registry);
        c10151b.f38019k = 20;
        c13065f.m14686H(listenNowEpoxyController.new C13116u(reco, index, bVarAddSectionHeader$default, c10151b));
        c13065f.m14687I(new C13117v(c10151b));
        c13065f.m14688J(listenNowEpoxyController.new C13118w(reco, index, bVarAddSectionHeader$default));
        reco.getId();
        reco.getTitle();
        ArrayList arrayList = new ArrayList();
        int length = entities.length;
        int i13 = 0;
        boolean z14 = false;
        while (i13 < length) {
            MediaEntity mediaEntity = entities[i13];
            List<C8544u<String, String, String>> listM10232b = listenNowEpoxyController.mSocialBadging.m10232b(mediaEntity, badgingMap);
            Pair<Boolean, String> pairCheckForLiveEvent = listenNowEpoxyController.checkForLiveEvent(mediaEntity, idToInflectionPtsMap);
            Boolean first = pairCheckForLiveEvent.getFirst();
            MediaEntity[] mediaEntityArr = entities;
            boolean zBooleanValue = first.booleanValue();
            String second = pairCheckForLiveEvent.getSecond();
            C19964F c19964f = new C19964F();
            C13065F c13065f2 = c13065f;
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
                    if (editorialArtworkTextGradient$default != null || (str2 = (String) C10075n.m14359S(editorialArtworkTextGradient$default)) == null) {
                        numValueOf = null;
                    } else {
                        C15493F.f52463a.getClass();
                        numValueOf = Integer.valueOf(C15493F.m19328h(str2) ? -16777216 : -1);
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
                            c19964f = c19964f;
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
                                if (color != null || C1708A.m2860Q(color)) {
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
                        C13061B c13061b = new C13061B(c19964f, listenNowEpoxyController, str10, str9, mediaEntity);
                        c13061b.m14988p(str6 + reco.getId() + ":relationship:" + mediaEntity.getId());
                        c13061b.m14991t();
                        c13061b.f38739Y = z11;
                        explanation = mediaEntity.getExplanation();
                        if (explanation == null) {
                            if (editorialCard != null) {
                                explanation = editorialCard.getExplanation();
                            } else {
                                explanation = null;
                            }
                        }
                        c13061b.m14991t();
                        c13061b.f38749y = explanation;
                        c13061b.m14991t();
                        c13061b.f38731L = str8;
                        Integer numValueOf3 = Integer.valueOf(mediaEntity.getContentType());
                        c13061b.m14991t();
                        c13061b.f38738X = numValueOf3;
                        c13061b.m14991t();
                        c13061b.f38730H = str11;
                        c22245w2 = C8878g.f31039b;
                        if (c22245w2 == null) {
                            c22245w2 = null;
                        }
                        if (c22245w2 != null) {
                            numValueOf2 = Integer.valueOf(C22245W2.m28824O(mediaEntity, true));
                        } else {
                            numValueOf2 = null;
                        }
                        c13061b.m14991t();
                        c13061b.f38743c0 = numValueOf2;
                        if (isMotionEnabled || editorialVideo3 == null) {
                            hlsVideoUrl = null;
                        } else {
                            hlsVideoUrl = editorialVideo3.getVideo();
                        }
                        c13061b.m14991t();
                        c13061b.f38732M = hlsVideoUrl;
                        c13061b.m14991t();
                        c13061b.f38733Q = str10;
                        c13061b.m14991t();
                        c13061b.f38734T = str9;
                        if (description != null) {
                            strM2886q0 = C1709B.m2886q0(200, description);
                        } else {
                            strM2886q0 = null;
                        }
                        c13061b.m14991t();
                        c13061b.f38735U = strM2886q0;
                        boolean zIsExplicit = mediaEntity.isExplicit();
                        c13061b.m14991t();
                        c13061b.f38736V = zIsExplicit;
                        c13061b.m14991t();
                        c13061b.f38737W = numValueOf;
                        c13061b.m14991t();
                        c13061b.f38740Z = zBooleanValue2;
                        c13061b.m14991t();
                        c13061b.f38741a0 = str7;
                        c13061b.m14991t();
                        c13061b.f38742b0 = first;
                        c13061b.m14991t();
                        c13061b.f38744d0 = second;
                        c13061b.m14991t();
                        c13061b.f38745e0 = listM10232b;
                        C13061B c13061b2 = c13061b;
                        str = str6;
                        arrayList2 = arrayList2;
                        C13062C c13062c = new C13062C(mediaEntity, this, reco, editorialCard, str10, str9, editorialVideo3, zBooleanValue, viewCtrl);
                        c13061b2.m14991t();
                        c13061b2.f38746k = c13062c;
                        C13063D c13063d = new C13063D(mediaEntity, reco, editorialCard, str10, str9, this);
                        c13061b2.m14991t();
                        c13061b2.f38748x = c13063d;
                        listenNowEpoxyController = this;
                        C13064E c13064e = listenNowEpoxyController.new C13064E(mediaEntity, reco, editorialCard, str10, str9, editorialVideo3);
                        c13061b2.m14991t();
                        c13061b2.f38747l = c13064e;
                        obj = c13061b2;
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
                                zHasGradient = (color2 == null || C1708A.m2860Q(color2)) ? false : true;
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
                        C13061B c13061b3 = new C13061B(c19964f, listenNowEpoxyController, str15, str14, mediaEntity);
                        c13061b3.m14988p(str6 + reco.getId() + ":relationship:" + mediaEntity.getId());
                        c13061b3.m14991t();
                        c13061b3.f38739Y = z11;
                        explanation = mediaEntity.getExplanation();
                        if (explanation == null) {
                            if (editorialCard != null) {
                                explanation = editorialCard.getExplanation();
                            } else {
                                explanation = null;
                            }
                        }
                        c13061b3.m14991t();
                        c13061b3.f38749y = explanation;
                        c13061b3.m14991t();
                        c13061b3.f38731L = str13;
                        Integer numValueOf4 = Integer.valueOf(mediaEntity.getContentType());
                        c13061b3.m14991t();
                        c13061b3.f38738X = numValueOf4;
                        c13061b3.m14991t();
                        c13061b3.f38730H = str16;
                        c22245w2 = C8878g.f31039b;
                        if (c22245w2 == null) {
                            c22245w2 = null;
                        }
                        if (c22245w2 != null) {
                            numValueOf2 = Integer.valueOf(C22245W2.m28824O(mediaEntity, true));
                        } else {
                            numValueOf2 = null;
                        }
                        c13061b3.m14991t();
                        c13061b3.f38743c0 = numValueOf2;
                        if (isMotionEnabled) {
                            hlsVideoUrl = null;
                        } else {
                            hlsVideoUrl = null;
                        }
                        c13061b3.m14991t();
                        c13061b3.f38732M = hlsVideoUrl;
                        c13061b3.m14991t();
                        c13061b3.f38733Q = str15;
                        c13061b3.m14991t();
                        c13061b3.f38734T = str14;
                        if (description != null) {
                            strM2886q0 = C1709B.m2886q0(200, description);
                        } else {
                            strM2886q0 = null;
                        }
                        c13061b3.m14991t();
                        c13061b3.f38735U = strM2886q0;
                        boolean zIsExplicit2 = mediaEntity.isExplicit();
                        c13061b3.m14991t();
                        c13061b3.f38736V = zIsExplicit2;
                        c13061b3.m14991t();
                        c13061b3.f38737W = numValueOf;
                        c13061b3.m14991t();
                        c13061b3.f38740Z = zBooleanValue3;
                        c13061b3.m14991t();
                        c13061b3.f38741a0 = str12;
                        c13061b3.m14991t();
                        c13061b3.f38742b0 = first;
                        c13061b3.m14991t();
                        c13061b3.f38744d0 = second;
                        c13061b3.m14991t();
                        c13061b3.f38745e0 = listM10232b;
                        C13061B c13061b4 = c13061b3;
                        str = str6;
                        arrayList2 = arrayList2;
                        C13062C c13062c2 = new C13062C(mediaEntity, this, reco, editorialCard, str15, str14, editorialVideo4, zBooleanValue, viewCtrl);
                        c13061b4.m14991t();
                        c13061b4.f38746k = c13062c2;
                        C13063D c13063d2 = new C13063D(mediaEntity, reco, editorialCard, str15, str14, this);
                        c13061b4.m14991t();
                        c13061b4.f38748x = c13063d2;
                        listenNowEpoxyController = this;
                        C13064E c13064e2 = listenNowEpoxyController.new C13064E(mediaEntity, reco, editorialCard, str15, str14, editorialVideo4);
                        c13061b4.m14991t();
                        c13061b4.f38747l = c13064e2;
                        obj = c13061b4;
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
                    C13061B c13061b5 = new C13061B(c19964f, listenNowEpoxyController, str110, str19, mediaEntity);
                    c13061b5.m14988p(str6 + reco.getId() + ":relationship:" + mediaEntity.getId());
                    c13061b5.m14991t();
                    c13061b5.f38739Y = z11;
                    explanation = mediaEntity.getExplanation();
                    if (explanation == null) {
                        if (editorialCard != null) {
                            explanation = editorialCard.getExplanation();
                        } else {
                            explanation = null;
                        }
                    }
                    c13061b5.m14991t();
                    c13061b5.f38749y = explanation;
                    c13061b5.m14991t();
                    c13061b5.f38731L = str18;
                    Integer numValueOf5 = Integer.valueOf(mediaEntity.getContentType());
                    c13061b5.m14991t();
                    c13061b5.f38738X = numValueOf5;
                    c13061b5.m14991t();
                    c13061b5.f38730H = str111;
                    c22245w2 = C8878g.f31039b;
                    if (c22245w2 == null) {
                        c22245w2 = null;
                    }
                    if (c22245w2 != null) {
                        numValueOf2 = Integer.valueOf(C22245W2.m28824O(mediaEntity, true));
                    } else {
                        numValueOf2 = null;
                    }
                    c13061b5.m14991t();
                    c13061b5.f38743c0 = numValueOf2;
                    if (isMotionEnabled) {
                        hlsVideoUrl = null;
                    } else {
                        hlsVideoUrl = null;
                    }
                    c13061b5.m14991t();
                    c13061b5.f38732M = hlsVideoUrl;
                    c13061b5.m14991t();
                    c13061b5.f38733Q = str110;
                    c13061b5.m14991t();
                    c13061b5.f38734T = str19;
                    if (description != null) {
                        strM2886q0 = C1709B.m2886q0(200, description);
                    } else {
                        strM2886q0 = null;
                    }
                    c13061b5.m14991t();
                    c13061b5.f38735U = strM2886q0;
                    boolean zIsExplicit3 = mediaEntity.isExplicit();
                    c13061b5.m14991t();
                    c13061b5.f38736V = zIsExplicit3;
                    c13061b5.m14991t();
                    c13061b5.f38737W = numValueOf;
                    c13061b5.m14991t();
                    c13061b5.f38740Z = zBooleanValue4;
                    c13061b5.m14991t();
                    c13061b5.f38741a0 = str17;
                    c13061b5.m14991t();
                    c13061b5.f38742b0 = first;
                    c13061b5.m14991t();
                    c13061b5.f38744d0 = second;
                    c13061b5.m14991t();
                    c13061b5.f38745e0 = listM10232b;
                    C13061B c13061b6 = c13061b5;
                    str = str6;
                    arrayList2 = arrayList2;
                    C13062C c13062c3 = new C13062C(mediaEntity, this, reco, editorialCard, str110, str19, editorialVideo5, zBooleanValue, viewCtrl);
                    c13061b6.m14991t();
                    c13061b6.f38746k = c13062c3;
                    C13063D c13063d3 = new C13063D(mediaEntity, reco, editorialCard, str110, str19, this);
                    c13061b6.m14991t();
                    c13061b6.f38748x = c13063d3;
                    listenNowEpoxyController = this;
                    C13064E c13064e3 = listenNowEpoxyController.new C13064E(mediaEntity, reco, editorialCard, str110, str19, editorialVideo5);
                    c13061b6.m14991t();
                    c13061b6.f38747l = c13064e3;
                    obj = c13061b6;
                } else if (!C0584G.m1152j(mediaEntity) || isMediaLibReady) {
                    if (mediaEntity.getAttributes() == null || mediaEntity.isVideo()) {
                        i13 = i13;
                        str = str5;
                        z11 = zHasExplanations;
                        if (mediaEntity.isVideo()) {
                            reco.getTitle();
                            mediaEntity.getType();
                            mediaEntity.getId();
                        }
                        c13119x = null;
                    } else {
                        boolean z15 = mediaEntity instanceof Playlist;
                        String chinTitle = z15 ? listenNowEpoxyController.getChinTitle((Playlist) mediaEntity) : mediaEntity.getTitle();
                        String chinSubtitle = z15 ? listenNowEpoxyController.getChinSubtitle((Playlist) mediaEntity) : listenNowEpoxyController.getPowerSwooshSubtitle(mediaEntity);
                        String chinDescription = z15 ? listenNowEpoxyController.getChinDescription((Playlist) mediaEntity) : mediaEntity.getDescription();
                        String strM14368b0 = C10075n.m14368b0(new String[]{chinSubtitle, chinDescription}, " ", null, null, new C2993a0(8), 30);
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
                            Unit unit = Unit.f64582a;
                            str3 = chinDescription;
                            list = listM10232b;
                            str4 = strM14368b0;
                        } else {
                            if (mediaEntity.getPersistentId() != null) {
                                str4 = strM14368b0;
                                list = listM10232b;
                                str3 = chinDescription;
                                String[] strArr = listenNowEpoxyController.mViewModel.getLocalMLArtworkURLCache().get(new Pair(Integer.valueOf(mediaEntity.getContentType()), mediaEntity.getPersistentId()));
                                mediaEntity.getTitle();
                                mediaEntity.getContentType();
                                mediaEntity.getPersistentId();
                                if (strArr != null) {
                                    C10075n.m14368b0(strArr, null, null, null, null, 63);
                                }
                                if (strArr != null) {
                                    mutableLiveData.setValue(strArr);
                                }
                            } else {
                                str3 = chinDescription;
                                list = listM10232b;
                                str4 = strM14368b0;
                            }
                            Unit unit2 = Unit.f64582a;
                        }
                        InterfaceC9141K<String[]> interfaceC9141KCreateMLArtworkObserver = listenNowEpoxyController.createMLArtworkObserver(mediaEntity);
                        if (!isMotionEnabled || editorialVideo6 == null) {
                            editorialArtworkBGColor3 = mediaEntity.hasEditorialVideo(flavor2) ? mediaEntity.getEditorialArtworkBGColor(flavor2.getFallbackArt(), true) : mediaEntity.getArtworkBGColor();
                        } else {
                            editorialArtworkBGColor3 = editorialVideo6.getPreviewFrameArtworkBGColor();
                        }
                        C15493F.f52463a.getClass();
                        String strM19327g = editorialArtworkBGColor3 == null ? C15493F.m19327g(-1) : editorialArtworkBGColor3;
                        String strM2970B = C1732w.m2970B(strM19327g, "#", "");
                        String str20 = chinSubtitle;
                        if (strM2970B.length() == 3) {
                            ArrayList arrayList3 = new ArrayList(strM2970B.length());
                            int i14 = 0;
                            while (i14 < strM2970B.length()) {
                                char cCharAt = strM2970B.charAt(i14);
                                int i15 = i14;
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(cCharAt);
                                sb2.append(cCharAt);
                                arrayList3.add(sb2.toString());
                                i14 = i15 + 1;
                            }
                            strM2970B = C10083v.m14454j0(arrayList3, "", null, null, null, 62);
                        } else if (strM2970B.length() > 6) {
                            strM2970B = strM2970B.substring(strM2970B.length() - 6, strM2970B.length());
                            C19981l.m26524f(strM2970B, "substring(...)");
                        }
                        C1710a.m2894h(16);
                        int i16 = Integer.parseInt(strM2970B, 16);
                        int i17 = (i16 >> 16) & 255;
                        int i18 = (i16 >> 8) & 255;
                        int i19 = i16 & 255;
                        C15493F.e eVar = new C15493F.e(i17, i18, i19);
                        float f15 = i17 / 255.0f;
                        float f16 = i18 / 255.0f;
                        float f17 = i19 / 255.0f;
                        if (f15 <= 0.03928f) {
                            fPow = f15 / 12.92f;
                            f10 = f15;
                        } else {
                            f10 = f15;
                            double d10 = 2.4f;
                            fPow = ((float) Math.pow(f10 + 0.055f, d10)) / ((float) Math.pow(1.055f, d10));
                        }
                        if (f16 <= 0.03928f) {
                            fPow2 = f16 / 12.92f;
                        } else {
                            double d11 = f16 + 0.055f;
                            double d12 = 2.4f;
                            fPow2 = ((float) Math.pow(d11, d12)) / ((float) Math.pow(1.055f, d12));
                        }
                        if (f17 <= 0.03928f) {
                            fPow3 = f17 / 12.92f;
                        } else {
                            double d13 = 2.4f;
                            fPow3 = ((float) Math.pow(f17 + 0.055f, d13)) / ((float) Math.pow(1.055f, d13));
                        }
                        float f18 = 1.05f / (((fPow3 * 0.0722f) + ((fPow2 * 0.7152f) + (0.2126f * fPow))) + 0.05f);
                        C2060J0 c2060j0 = new C2060J0(4);
                        float fFloatValue = ((Number) c2060j0.invoke(Float.valueOf(f10))).floatValue();
                        float fFloatValue2 = ((Number) c2060j0.invoke(Float.valueOf(f16))).floatValue();
                        float fFloatValue3 = ((Number) c2060j0.invoke(Float.valueOf(f17))).floatValue();
                        float f19 = (0.1804375f * fFloatValue3) + (0.3575761f * fFloatValue2) + (0.4124564f * fFloatValue);
                        float f20 = (0.072175f * fFloatValue3) + (0.7151522f * fFloatValue2) + (0.2126729f * fFloatValue);
                        float f21 = ((fFloatValue3 * 0.9503041f) + ((fFloatValue2 * 0.119192f) + (fFloatValue * 0.0193339f))) / 1.08883f;
                        C4391x c4391x = new C4391x(7);
                        float fFloatValue4 = ((Number) c4391x.invoke(Float.valueOf(f19 / 0.95047f))).floatValue();
                        float fFloatValue5 = ((Number) c4391x.invoke(Float.valueOf(f20 / 1.0f))).floatValue();
                        float fFloatValue6 = ((Number) c4391x.invoke(Float.valueOf(f21))).floatValue();
                        float f22 = C13449BR.displayTextTitle;
                        float f23 = 16;
                        float f24 = (f22 * fFloatValue5) - f23;
                        float f25 = 500;
                        float f26 = (fFloatValue4 - fFloatValue5) * f25;
                        float f27 = 200;
                        float f28 = (fFloatValue5 - fFloatValue6) * f27;
                        float fSqrt = (float) Math.sqrt((f28 * f28) + (f26 * f26));
                        float fAtan2 = ((float) Math.atan2(f28, f26)) * 57.295776f;
                        if (fAtan2 < 0.0f) {
                            fAtan2 += C13449BR.repeatActionAllowed;
                        }
                        C15493F.c cVar = new C15493F.c(fAtan2, fSqrt, f24);
                        if (f18 >= 3) {
                            aVar = new C15493F.a(new C15493F.b(strM19327g, eVar, cVar), null);
                        } else {
                            float f29 = 65;
                            float f30 = (f29 / f24) * fSqrt;
                            C15493F.c cVar2 = new C15493F.c(fAtan2, f30, f29);
                            double d14 = (fAtan2 * 3.1415927f) / C13449BR.horizontalMargin;
                            float fCos = ((float) Math.cos(d14)) * f30;
                            float f31 = (f29 + f23) / f22;
                            float fSin = f31 - ((f30 * ((float) Math.sin(d14))) / f27);
                            C0620a c0620a = new C0620a(10);
                            float fFloatValue7 = ((Number) c0620a.invoke(Float.valueOf((fCos / f25) + f31))).floatValue() * 0.95047f;
                            float fFloatValue8 = ((Number) c0620a.invoke(Float.valueOf(f31))).floatValue() * 1.0f;
                            float fFloatValue9 = ((Number) c0620a.invoke(Float.valueOf(fSin))).floatValue() * 1.08883f;
                            C13908A0 c13908a0 = new C13908A0(2);
                            float fFloatValue10 = ((Number) c13908a0.invoke(Float.valueOf(((-0.4985314f) * fFloatValue9) + ((-1.5371385f) * fFloatValue8) + (3.2404542f * fFloatValue7)))).floatValue();
                            float fFloatValue11 = ((Number) c13908a0.invoke(Float.valueOf((0.041556f * fFloatValue9) + (1.8760108f * fFloatValue8) + ((-0.969266f) * fFloatValue7)))).floatValue();
                            float fFloatValue12 = ((Number) c13908a0.invoke(Float.valueOf((fFloatValue9 * 1.0572252f) + (fFloatValue8 * (-0.2040259f)) + (fFloatValue7 * 0.0556434f)))).floatValue();
                            float fMin = Math.min(Math.max(0.0f, fFloatValue10), 1.0f);
                            float f32 = 255;
                            float fM29134b = C22829a.m29134b(fMin * f32) / 255.0f;
                            float fM29134b2 = C22829a.m29134b(Math.min(Math.max(0.0f, fFloatValue11), 1.0f) * f32) / 255.0f;
                            float fM29134b3 = C22829a.m29134b(Math.min(Math.max(0.0f, fFloatValue12), 1.0f) * f32) / 255.0f;
                            float fMax = Math.max(fM29134b, Math.max(fM29134b2, fM29134b3));
                            float fMin2 = Math.min(fM29134b, Math.min(fM29134b2, fM29134b3));
                            float f33 = fMax + fMin2;
                            float f34 = 2;
                            float f35 = f33 / f34;
                            if (fMax == fMin2) {
                                f13 = 0.0f;
                                f11 = 0.0f;
                            } else {
                                float f36 = fMax - fMin2;
                                if (f35 > 0.5f) {
                                    f33 = (f34 - fMax) - fMin2;
                                }
                                f11 = f36 / f33;
                                if (fMax == fM29134b) {
                                    f12 = ((fM29134b2 - fM29134b3) / f36) + (fM29134b2 < fM29134b3 ? 6 : 0);
                                } else {
                                    if (fMax == fM29134b2) {
                                        f12 = ((fM29134b3 - fM29134b) / f36) + f34;
                                    } else {
                                        f12 = ((fM29134b - fM29134b2) / f36) + 4;
                                    }
                                    f13 = f12 * 60.0f;
                                }
                                f13 = f12 * 60.0f;
                            }
                            float fMin3 = Math.min((f11 * 100.0f) * 1.5f, 100.0f) / 100.0f;
                            float f37 = (f35 * 100.0f) / 100.0f;
                            float f38 = 1;
                            float fAbs = (f38 - Math.abs((f34 * f37) - f38)) * fMin3;
                            float fAbs2 = (f38 - Math.abs(((f13 / 60) % f34) - f38)) * fAbs;
                            float f39 = f37 - (fAbs / f34);
                            if (f13 < 60.0f) {
                                c8544u = new C8544u(Float.valueOf(fAbs), Float.valueOf(fAbs2), Float.valueOf(0.0f));
                            } else if (f13 < 120.0f) {
                                c8544u = new C8544u(Float.valueOf(fAbs2), Float.valueOf(fAbs), Float.valueOf(0.0f));
                            } else if (f13 < 180.0f) {
                                c8544u = new C8544u(Float.valueOf(0.0f), Float.valueOf(fAbs), Float.valueOf(fAbs2));
                            } else if (f13 < 240.0f) {
                                c8544u = new C8544u(Float.valueOf(0.0f), Float.valueOf(fAbs2), Float.valueOf(fAbs));
                            } else {
                                c8544u = f13 < 300.0f ? new C8544u(Float.valueOf(fAbs2), Float.valueOf(0.0f), Float.valueOf(fAbs)) : new C8544u(Float.valueOf(fAbs), Float.valueOf(0.0f), Float.valueOf(fAbs2));
                            }
                            float fFloatValue13 = ((Number) c8544u.f29533a).floatValue();
                            float fFloatValue14 = ((Number) c8544u.f29534b).floatValue();
                            float fFloatValue15 = ((Number) c8544u.f29535c).floatValue();
                            int iM29134b2 = C22829a.m29134b((fFloatValue13 + f39) * f32);
                            int iM29134b3 = C22829a.m29134b((fFloatValue14 + f39) * f32);
                            int iM29134b4 = C22829a.m29134b((fFloatValue15 + f39) * f32);
                            aVar = new C15493F.a(new C15493F.b(strM19327g, eVar, cVar), new C15493F.b(String.format("#%02X%02X%02X", Arrays.copyOf(new Object[]{Integer.valueOf(iM29134b2), Integer.valueOf(iM29134b3), Integer.valueOf(iM29134b4)}, 3)), new C15493F.e(iM29134b2, iM29134b3, iM29134b4), cVar2));
                        }
                        c13119x = new C13119x(c19964f, listenNowEpoxyController, chinTitle, mediaEntity);
                        String str21 = str5;
                        c13119x.m14988p(str21 + reco.getId() + ":relationship:" + mediaEntity.getId());
                        c13119x.m14991t();
                        z11 = zHasExplanations;
                        c13119x.f38715b0 = z11;
                        String explanation2 = mediaEntity.getExplanation();
                        c13119x.m14991t();
                        c13119x.f38703H = explanation2;
                        C15493F.b bVar = aVar.f52465b;
                        String str22 = bVar != null ? bVar.f52466a : aVar.f52464a.f52466a;
                        c13119x.m14991t();
                        c13119x.f38707T = str22;
                        c13119x.m14991t();
                        c13119x.f38708U = editorialArtworkBGColor3;
                        Integer numValueOf6 = Integer.valueOf(mediaEntity.getContentType());
                        c13119x.m14991t();
                        c13119x.f38714a0 = numValueOf6;
                        c13119x.m14991t();
                        c13119x.f38704L = mutableLiveData;
                        String hlsVideoUrl2 = (!isMotionEnabled || editorialVideo6 == null) ? null : editorialVideo6.getVideo();
                        c13119x.m14991t();
                        c13119x.f38709V = hlsVideoUrl2;
                        String strM15592a = UtilsKt.m15592a(mediaEntity);
                        c13119x.m14991t();
                        c13119x.f38705M = strM15592a;
                        boolean z16 = mediaEntity.getUniversalCloudLibraryId() != null;
                        c13119x.m14991t();
                        c13119x.f38706Q = z16;
                        c13119x.m14991t();
                        c13119x.f38716c0 = zBooleanValue;
                        c13119x.m14991t();
                        c13119x.f38717d0 = second;
                        c13119x.m14991t();
                        c13119x.f38710W = chinTitle;
                        c13119x.m14991t();
                        c13119x.f38711X = str20;
                        String strM2886q1 = str3 != null ? C1709B.m2886q0(200, str3) : null;
                        c13119x.m14991t();
                        c13119x.f38712Y = strM2886q1;
                        boolean zIsExplicit4 = mediaEntity.isExplicit();
                        c13119x.m14991t();
                        c13119x.f38713Z = zIsExplicit4;
                        c13119x.m14991t();
                        c13119x.f38718e0 = list;
                        ListenNowEpoxyController listenNowEpoxyController2 = listenNowEpoxyController;
                        str = str21;
                        String str23 = str4;
                        C13120y c13120y = new C13120y(mediaEntity, listenNowEpoxyController2, reco, str23, editorialVideo6, mutableLiveData, zBooleanValue, viewCtrl, interfaceC9141KCreateMLArtworkObserver);
                        listenNowEpoxyController = listenNowEpoxyController2;
                        c13119x.m14991t();
                        c13119x.f38719k = c13120y;
                        C1901b c1901b = new C1901b(interfaceC9141KCreateMLArtworkObserver, 5, mutableLiveData);
                        c13119x.m14991t();
                        c13119x.f38720l = c1901b;
                        C13121z c13121z = new C13121z(mediaEntity, reco, str23, listenNowEpoxyController);
                        c13119x.m14991t();
                        c13119x.f38722y = c13121z;
                        C13060A c13060a = listenNowEpoxyController.new C13060A(mediaEntity, reco, str23, editorialVideo6);
                        c13119x.m14991t();
                        c13119x.f38721x = c13060a;
                    }
                    obj = c13119x;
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
                c13065f = c13065f2;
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
                        c19964f = c19964f;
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
                    c19964f = c19964f;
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
                C13061B c13061b7 = new C13061B(c19964f, listenNowEpoxyController, str115, str114, mediaEntity);
                c13061b7.m14988p(str24 + reco.getId() + ":relationship:" + mediaEntity.getId());
                c13061b7.m14991t();
                c13061b7.f38739Y = z11;
                explanation = mediaEntity.getExplanation();
                if (explanation == null) {
                    if (editorialCard != null) {
                        explanation = editorialCard.getExplanation();
                    } else {
                        explanation = null;
                    }
                }
                c13061b7.m14991t();
                c13061b7.f38749y = explanation;
                c13061b7.m14991t();
                c13061b7.f38731L = str113;
                Integer numValueOf7 = Integer.valueOf(mediaEntity.getContentType());
                c13061b7.m14991t();
                c13061b7.f38738X = numValueOf7;
                c13061b7.m14991t();
                c13061b7.f38730H = str116;
                c22245w2 = C8878g.f31039b;
                if (c22245w2 == null) {
                    c22245w2 = null;
                }
                if (c22245w2 != null) {
                    numValueOf2 = Integer.valueOf(C22245W2.m28824O(mediaEntity, true));
                } else {
                    numValueOf2 = null;
                }
                c13061b7.m14991t();
                c13061b7.f38743c0 = numValueOf2;
                if (isMotionEnabled) {
                    hlsVideoUrl = null;
                } else {
                    hlsVideoUrl = null;
                }
                c13061b7.m14991t();
                c13061b7.f38732M = hlsVideoUrl;
                c13061b7.m14991t();
                c13061b7.f38733Q = str115;
                c13061b7.m14991t();
                c13061b7.f38734T = str114;
                if (description != null) {
                    strM2886q0 = C1709B.m2886q0(200, description);
                } else {
                    strM2886q0 = null;
                }
                c13061b7.m14991t();
                c13061b7.f38735U = strM2886q0;
                boolean zIsExplicit5 = mediaEntity.isExplicit();
                c13061b7.m14991t();
                c13061b7.f38736V = zIsExplicit5;
                c13061b7.m14991t();
                c13061b7.f38737W = numValueOf;
                c13061b7.m14991t();
                c13061b7.f38740Z = zBooleanValue5;
                c13061b7.m14991t();
                c13061b7.f38741a0 = str112;
                c13061b7.m14991t();
                c13061b7.f38742b0 = first;
                c13061b7.m14991t();
                c13061b7.f38744d0 = second;
                c13061b7.m14991t();
                c13061b7.f38745e0 = listM10232b;
                C13061B c13061b8 = c13061b7;
                str = str24;
                arrayList2 = arrayList2;
                C13062C c13062c4 = new C13062C(mediaEntity, this, reco, editorialCard, str115, str114, editorialVideo9, zBooleanValue, viewCtrl);
                c13061b8.m14991t();
                c13061b8.f38746k = c13062c4;
                C13063D c13063d4 = new C13063D(mediaEntity, reco, editorialCard, str115, str114, this);
                c13061b8.m14991t();
                c13061b8.f38748x = c13063d4;
                listenNowEpoxyController = this;
                C13064E c13064e4 = listenNowEpoxyController.new C13064E(mediaEntity, reco, editorialCard, str115, str114, editorialVideo9);
                c13061b8.m14991t();
                c13061b8.f38747l = c13064e4;
                obj = c13061b8;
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
                        c19964f = c19964f;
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
                    c19964f = c19964f;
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
                C13061B c13061b9 = new C13061B(c19964f, listenNowEpoxyController, str1110, str119, mediaEntity);
                c13061b9.m14988p(str25 + reco.getId() + ":relationship:" + mediaEntity.getId());
                c13061b9.m14991t();
                c13061b9.f38739Y = z11;
                explanation = mediaEntity.getExplanation();
                if (explanation == null) {
                    if (editorialCard != null) {
                        explanation = editorialCard.getExplanation();
                    } else {
                        explanation = null;
                    }
                }
                c13061b9.m14991t();
                c13061b9.f38749y = explanation;
                c13061b9.m14991t();
                c13061b9.f38731L = str118;
                Integer numValueOf8 = Integer.valueOf(mediaEntity.getContentType());
                c13061b9.m14991t();
                c13061b9.f38738X = numValueOf8;
                c13061b9.m14991t();
                c13061b9.f38730H = str1111;
                c22245w2 = C8878g.f31039b;
                if (c22245w2 == null) {
                    c22245w2 = null;
                }
                if (c22245w2 != null) {
                    numValueOf2 = Integer.valueOf(C22245W2.m28824O(mediaEntity, true));
                } else {
                    numValueOf2 = null;
                }
                c13061b9.m14991t();
                c13061b9.f38743c0 = numValueOf2;
                if (isMotionEnabled) {
                    hlsVideoUrl = null;
                } else {
                    hlsVideoUrl = null;
                }
                c13061b9.m14991t();
                c13061b9.f38732M = hlsVideoUrl;
                c13061b9.m14991t();
                c13061b9.f38733Q = str1110;
                c13061b9.m14991t();
                c13061b9.f38734T = str119;
                if (description != null) {
                    strM2886q0 = C1709B.m2886q0(200, description);
                } else {
                    strM2886q0 = null;
                }
                c13061b9.m14991t();
                c13061b9.f38735U = strM2886q0;
                boolean zIsExplicit6 = mediaEntity.isExplicit();
                c13061b9.m14991t();
                c13061b9.f38736V = zIsExplicit6;
                c13061b9.m14991t();
                c13061b9.f38737W = numValueOf;
                c13061b9.m14991t();
                c13061b9.f38740Z = zBooleanValue6;
                c13061b9.m14991t();
                c13061b9.f38741a0 = str117;
                c13061b9.m14991t();
                c13061b9.f38742b0 = first;
                c13061b9.m14991t();
                c13061b9.f38744d0 = second;
                c13061b9.m14991t();
                c13061b9.f38745e0 = listM10232b;
                C13061B c13061b10 = c13061b9;
                str = str25;
                arrayList2 = arrayList2;
                C13062C c13062c5 = new C13062C(mediaEntity, this, reco, editorialCard, str1110, str119, editorialVideo12, zBooleanValue, viewCtrl);
                c13061b10.m14991t();
                c13061b10.f38746k = c13062c5;
                C13063D c13063d5 = new C13063D(mediaEntity, reco, editorialCard, str1110, str119, this);
                c13061b10.m14991t();
                c13061b10.f38748x = c13063d5;
                listenNowEpoxyController = this;
                C13064E c13064e5 = listenNowEpoxyController.new C13064E(mediaEntity, reco, editorialCard, str1110, str119, editorialVideo12);
                c13061b10.m14991t();
                c13061b10.f38747l = c13064e5;
                obj = c13061b10;
            }
            if (obj != null) {
                arrayList2.add(obj);
            }
            i13++;
            c13065f = c13065f2;
            arrayList = arrayList2;
            zHasExplanations = z11;
            entities = mediaEntityArr;
            length = i10;
            str5 = str;
        }
        C13065F c13065f3 = c13065f;
        c13065f3.m14684F(arrayList);
        listenNowEpoxyController.add(c13065f3);
        Unit unit3 = Unit.f64582a;
        return z14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildPowerSwoosh$lambda$40$lambda$37$lambda$36$lambda$32(String str) {
        return (str == null || str.length() == 0) ? "" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildPowerSwoosh$lambda$40$lambda$37$lambda$36$lambda$35(InterfaceC9141K interfaceC9141K, MutableLiveData mutableLiveData, C10581M0 c10581m0, AbstractC10432l.a aVar) {
        if (interfaceC9141K != null) {
            mutableLiveData.removeObserver(interfaceC9141K);
        }
    }

    private final void buildRecommendedFriendsSwoosh(Recommendation reco, int index, InterfaceC11585S0 viewCtrl) {
        Relationship relationship;
        MediaEntity[] entities;
        viewCtrl.mo15843l(new C13066G(reco));
        C3931c.b bVarAddSectionHeader$default = addSectionHeader$default(this, reco, viewCtrl, null, false, 12, null);
        Map<String, Relationship> relationships = reco.getRelationships();
        if (relationships == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) {
            return;
        }
        C13072M c13072m = new C13072M();
        c13072m.m14988p("recommendation:" + reco.getId() + ":carousel");
        c13072m.m14685G((float) this.STANDARD_SWOOSH_ITEMS_ON_SCREEN);
        c13072m.m14690L(this.peek);
        c13072m.m14689K(new Carousel.C10380b(this.endSpacing, this.mCtx.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top), this.endSpacing, this.mCtx.getResources().getDimensionPixelSize(R.dimen.listen_now_standard_swoosh_margin_bottom), this.itemSpacing));
        c13072m.m14683E(reco.getId());
        C10152c registry = this.mEpoxyVisRegistry;
        C19981l.m26525g(registry, "registry");
        C10151b c10151b = new C10151b(registry);
        c10151b.f38019k = 20;
        c13072m.m14686H(new C13067H(reco, index, bVarAddSectionHeader$default, c10151b));
        c13072m.m14687I(new C13068I(c10151b));
        c13072m.m14688J(new C13069J(reco, index, bVarAddSectionHeader$default));
        reco.getId();
        reco.getTitle();
        ArrayList arrayList = new ArrayList();
        for (MediaEntity mediaEntity : entities) {
            C10547B1 c10547b1 = null;
            if (!C10083v.m14436T(getMRemovedRecommendedFriendIds(), mediaEntity.getId()) && mediaEntity.getAttributes() != null) {
                c10547b1 = new C10547B1();
                c10547b1.m14988p("recommendation:" + reco.getId() + ":relationship:" + mediaEntity.getId());
                String artworkBGColor = mediaEntity.getArtworkBGColor();
                c10547b1.m14991t();
                c10547b1.f38508y = artworkBGColor;
                Integer numValueOf = Integer.valueOf(mediaEntity.getContentType());
                c10547b1.m14991t();
                c10547b1.f38503Q = numValueOf;
                String imageUrl = mediaEntity.getImageUrl();
                c10547b1.m14991t();
                c10547b1.f38507x = imageUrl;
                String title = mediaEntity.getTitle();
                c10547b1.m14991t();
                c10547b1.f38500H = title;
                String subtitle = mediaEntity.getSubtitle();
                c10547b1.m14991t();
                c10547b1.f38501L = subtitle;
                SocialProfileStatus socialProfileFollowStatus = mediaEntity.getSocialProfileFollowStatus();
                c10547b1.m14991t();
                c10547b1.f38504T = socialProfileFollowStatus;
                String action = mediaEntity.getAction();
                c10547b1.m14991t();
                c10547b1.f38502M = action;
                C13070K c13070k = new C13070K(mediaEntity, reco, this, viewCtrl);
                c10547b1.m14991t();
                c10547b1.f38505k = c13070k;
                C13071L c13071l = new C13071L(mediaEntity, this, reco);
                c10547b1.m14991t();
                c10547b1.f38506l = c13071l;
            }
            if (c10547b1 != null) {
                arrayList.add(c10547b1);
            }
        }
        c13072m.m14684F(arrayList);
        add(c13072m);
    }

    private final boolean buildStandardSwoosh(final Recommendation reco, Map<String, ? extends List<C15588t0<String, SocialProfile>>> badgingMap, int index, final InterfaceC11585S0 viewCtrl, boolean isMediaLibReady, C19328B concertLocationSnapshot) {
        Relationship relationship;
        Attributes attributes = reco.getAttributes();
        MediaEntity[] entities = null;
        if (!C19981l.m26521c(attributes != null ? attributes.getKind() : null, Recommendation.AttributeKind.CONCERTS_FOR_YOU)) {
            return buildStandardSwoosh(reco, badgingMap, index, viewCtrl, isMediaLibReady, new InterfaceC21237p() { // from class: com.apple.android.music.listennow.j
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    return ListenNowEpoxyController.buildStandardSwoosh$lambda$44(this.f46470a, reco, viewCtrl, (MediaEntity) obj, (List) obj2);
                }
            });
        }
        Map<String, Relationship> relationships = reco.getRelationships();
        if (relationships != null && (relationship = relationships.get("contents")) != null) {
            entities = relationship.getEntities();
        }
        boolean z10 = entities == null || entities.length == 0;
        boolean z11 = concertLocationSnapshot != null;
        if (!z10 && C19360w.m25663c() && z11) {
            return buildStandardSwoosh(reco, badgingMap, index, viewCtrl, isMediaLibReady, new InterfaceC21237p() { // from class: com.apple.android.music.listennow.i
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    return ListenNowEpoxyController.buildStandardSwoosh$lambda$41(this.f46467a, reco, viewCtrl, (MediaEntity) obj, (List) obj2);
                }
            });
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC10432l buildStandardSwoosh$lambda$41(ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation, InterfaceC11585S0 interfaceC11585S0, MediaEntity entity, List list) {
        String title;
        MediaEntity venue;
        Month month;
        C19981l.m26525g(entity, "entity");
        String title2 = null;
        Concert concert = entity instanceof Concert ? (Concert) entity : null;
        MediaEntity artist = concert != null ? concert.getArtist() : null;
        String imageUrl = artist != null ? artist.getImageUrl() : null;
        LocalDateTime startLocalDateTime = concert != null ? concert.getStartLocalDateTime() : null;
        String displayName = (startLocalDateTime == null || (month = startLocalDateTime.getMonth()) == null) ? null : month.getDisplayName(TextStyle.SHORT_STANDALONE, Locale.getDefault());
        String str = startLocalDateTime != null ? NumberFormat.getInstance(Locale.getDefault()).format(Integer.valueOf(startLocalDateTime.getDayOfMonth())) : null;
        String title3 = (concert == null || (venue = concert.getVenue()) == null) ? null : venue.getTitle();
        String strM15431b = C10746b.c.m15431b(listenNowEpoxyController.mCtx, concert, false);
        entity.getTitle();
        if (artist != null) {
            artist.getArtworkBGColor();
        }
        C15659y1 c15659y1 = new C15659y1();
        c15659y1.m14988p("recommendation:" + recommendation.getId() + ":relationship:" + entity.getId());
        String artworkBGColor = artist != null ? artist.getArtworkBGColor() : null;
        c15659y1.m14991t();
        c15659y1.f53092H = artworkBGColor;
        Integer numValueOf = Integer.valueOf(entity.getContentType());
        c15659y1.m14991t();
        c15659y1.f53098V = numValueOf;
        c15659y1.m14991t();
        c15659y1.f53107y = imageUrl;
        float imageAspectRatio = entity.getImageAspectRatio();
        c15659y1.m14991t();
        c15659y1.f53099W = imageAspectRatio;
        Integer numValueOf2 = Integer.valueOf(R.drawable.placeholder_artist);
        c15659y1.m14991t();
        c15659y1.f53093L = numValueOf2;
        if (artist != null && (title = artist.getTitle()) != null) {
            title2 = title;
        } else if (concert != null) {
            title2 = concert.getTitle();
        }
        c15659y1.m14991t();
        c15659y1.f53095Q = title2;
        c15659y1.m14991t();
        c15659y1.f53103a0 = str;
        c15659y1.m14991t();
        c15659y1.f53102Z = displayName;
        c15659y1.m14991t();
        c15659y1.f53096T = title3;
        c15659y1.m14991t();
        c15659y1.f53097U = strM15431b;
        C13073N c13073n = new C13073N(entity, recommendation, listenNowEpoxyController, interfaceC11585S0);
        c15659y1.m14991t();
        c15659y1.f53104k = c13073n;
        C13074O c13074o = listenNowEpoxyController.new C13074O();
        c15659y1.m14991t();
        c15659y1.f53105l = c13074o;
        C13075P c13075p = new C13075P(entity, listenNowEpoxyController, recommendation);
        c15659y1.m14991t();
        c15659y1.f53106x = c13075p;
        return c15659y1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC10432l buildStandardSwoosh$lambda$44(ListenNowEpoxyController listenNowEpoxyController, Recommendation recommendation, InterfaceC11585S0 interfaceC11585S0, MediaEntity entity, List list) {
        C19981l.m26525g(entity, "entity");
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
                C10075n.m14368b0(strArr, null, null, null, null, 63);
            }
            if (strArr != null) {
                mutableLiveData.setValue(strArr);
            }
        }
        String string = entity.getContentType() == 9 ? listenNowEpoxyController.mCtx.getString(R.string.radio_station) : entity.getSubtitle();
        InterfaceC9141K<String[]> interfaceC9141KCreateMLArtworkObserver = listenNowEpoxyController.createMLArtworkObserver(entity);
        entity.getTitle();
        entity.isFavorite();
        entity.isExplicit();
        C15624w1 c15624w1 = new C15624w1();
        String id2 = recommendation.getId();
        String id3 = entity.getId();
        int instanceCount = listenNowEpoxyController.getInstanceCount(recommendation, entity);
        StringBuilder sbM226b = C0087m.m226b("recommendation:", id2, ":relationship:", id3, ":");
        sbM226b.append(instanceCount);
        c15624w1.m14988p(sbM226b.toString());
        String artworkBGColor = entity.getArtworkBGColor();
        c15624w1.m14991t();
        c15624w1.f52946M = artworkBGColor;
        Integer numValueOf = Integer.valueOf(entity.getContentType());
        c15624w1.m14991t();
        c15624w1.f52951W = numValueOf;
        c15624w1.m14991t();
        c15624w1.f52959y = mutableLiveData;
        float imageAspectRatio = entity.getImageAspectRatio();
        c15624w1.m14991t();
        c15624w1.f52952X = imageAspectRatio;
        Integer numValueOf2 = Integer.valueOf(listenNowEpoxyController.mBindingComp.mo16509b(entity.toCollectionItemView(null, false)));
        c15624w1.m14991t();
        c15624w1.f52947Q = numValueOf2;
        String strM15592a = UtilsKt.m15592a(entity);
        c15624w1.m14991t();
        c15624w1.f52944H = strM15592a;
        boolean z10 = entity.getUniversalCloudLibraryId() != null;
        c15624w1.m14991t();
        c15624w1.f52945L = z10;
        String title = entity.getTitle();
        c15624w1.m14991t();
        c15624w1.f52949U = title;
        boolean zIsExplicit = entity.isExplicit();
        c15624w1.m14991t();
        c15624w1.f52954Z = zIsExplicit;
        boolean zM15436g = C10746b.c.m15436g(entity);
        c15624w1.m14991t();
        c15624w1.f52953Y = zM15436g;
        c15624w1.m14991t();
        c15624w1.f52950V = string;
        c15624w1.m14991t();
        c15624w1.f52955a0 = list;
        C13076Q c13076q = new C13076Q(entity, recommendation, listenNowEpoxyController, mutableLiveData, interfaceC11585S0, interfaceC9141KCreateMLArtworkObserver);
        c15624w1.m14991t();
        c15624w1.f52956k = c13076q;
        C13077R c13077r = new C13077R(interfaceC9141KCreateMLArtworkObserver, mutableLiveData, listenNowEpoxyController);
        c15624w1.m14991t();
        c15624w1.f52957l = c13077r;
        C13078S c13078s = new C13078S(entity, listenNowEpoxyController, recommendation);
        c15624w1.m14991t();
        c15624w1.f52958x = c13078s;
        return c15624w1;
    }

    private final void buildSuperHero(Recommendation reco, Map<String, ? extends List<C15588t0<String, SocialProfile>>> badgingMap, Map<String, InflectionPoints> idToInflectionPtsMap, int index, InterfaceC11585S0 viewCtrl, boolean isMotionEnabled) {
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
        MediaEntity mediaEntity = (MediaEntity) C10075n.m14359S(entities);
        if (mediaEntity == null || (editorialCard = mediaEntity.getEditorialCard()) == null) {
            return;
        }
        String explanation = editorialCard.getExplanation();
        if (explanation == null) {
            explanation = reco.getTitle();
        }
        addSectionHeader$default(this, reco, viewCtrl, explanation, false, 8, null);
        EditorialVideo.Flavor flavor = this.mCtx.getResources().getBoolean(R.bool.listen_now_is_super_hero_tall) ? EditorialVideo.Flavor.TALL_3x4 : EditorialVideo.Flavor.WIDE_21x9;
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
            List<C8544u<String, String, String>> listM10232b = this.mSocialBadging.m10232b(mediaEntity, badgingMap);
            Pair<Boolean, String> pairCheckForLiveEvent = checkForLiveEvent(mediaEntity, idToInflectionPtsMap);
            Boolean first = pairCheckForLiveEvent.getFirst();
            boolean zBooleanValue = first.booleanValue();
            String second = pairCheckForLiveEvent.getSecond();
            C19964F c19964f = new C19964F();
            C13085Z c13085z = new C13085Z(c19964f, this, editorialCard, mediaEntity, c19964f, editorialCard, c19964f, mediaEntity);
            c13085z.m14988p("recommendation:" + reco.getId() + ":relationship:" + mediaEntity.getId());
            c13085z.m14991t();
            c13085z.f49294y = str;
            Integer numValueOf = Integer.valueOf(mediaEntity.getContentType());
            c13085z.m14991t();
            c13085z.f49286M = numValueOf;
            c13085z.m14991t();
            c13085z.f49293x = str2;
            hlsVideoUrl = null;
            if (isMotionEnabled && editorialVideo != null) {
                hlsVideoUrl = editorialVideo.getVideo();
            }
            c13085z.m14991t();
            c13085z.f49284H = hlsVideoUrl;
            String caption = editorialCard.getCaption();
            c13085z.m14991t();
            c13085z.f49285L = caption;
            boolean zHasGradient = editorialCard.hasGradient();
            c13085z.m14991t();
            c13085z.f49287Q = zHasGradient;
            c13085z.m14991t();
            c13085z.f49288T = first;
            c13085z.m14991t();
            c13085z.f49289U = second;
            c13085z.m14991t();
            c13085z.f49290V = listM10232b;
            C13083X c13083x = new C13083X(mediaEntity, index, reco, editorialCard, editorialVideo, this, flavor, zBooleanValue, viewCtrl);
            c13085z.m14991t();
            c13085z.f49291k = c13083x;
            C13084Y c13084y = new C13084Y(mediaEntity, reco, index, editorialCard, editorialVideo);
            c13085z.m14991t();
            c13085z.f49292l = c13084y;
            add(c13085z);
        }
        editorialArtworkBGColor = editorialVideo.getPreviewFrameArtworkBGColor();
        str = editorialArtworkBGColor;
        List<C8544u<String, String, String>> listM10232b2 = this.mSocialBadging.m10232b(mediaEntity, badgingMap);
        Pair<Boolean, String> pairCheckForLiveEvent2 = checkForLiveEvent(mediaEntity, idToInflectionPtsMap);
        Boolean first2 = pairCheckForLiveEvent2.getFirst();
        boolean zBooleanValue2 = first2.booleanValue();
        String second2 = pairCheckForLiveEvent2.getSecond();
        C19964F c19964f2 = new C19964F();
        C13085Z c13085z2 = new C13085Z(c19964f2, this, editorialCard, mediaEntity, c19964f2, editorialCard, c19964f2, mediaEntity);
        c13085z2.m14988p("recommendation:" + reco.getId() + ":relationship:" + mediaEntity.getId());
        c13085z2.m14991t();
        c13085z2.f49294y = str;
        Integer numValueOf2 = Integer.valueOf(mediaEntity.getContentType());
        c13085z2.m14991t();
        c13085z2.f49286M = numValueOf2;
        c13085z2.m14991t();
        c13085z2.f49293x = str2;
        hlsVideoUrl = null;
        if (isMotionEnabled) {
            hlsVideoUrl = editorialVideo.getVideo();
        }
        c13085z2.m14991t();
        c13085z2.f49284H = hlsVideoUrl;
        String caption2 = editorialCard.getCaption();
        c13085z2.m14991t();
        c13085z2.f49285L = caption2;
        boolean zHasGradient2 = editorialCard.hasGradient();
        c13085z2.m14991t();
        c13085z2.f49287Q = zHasGradient2;
        c13085z2.m14991t();
        c13085z2.f49288T = first2;
        c13085z2.m14991t();
        c13085z2.f49289U = second2;
        c13085z2.m14991t();
        c13085z2.f49290V = listM10232b2;
        C13083X c13083x2 = new C13083X(mediaEntity, index, reco, editorialCard, editorialVideo, this, flavor, zBooleanValue2, viewCtrl);
        c13085z2.m14991t();
        c13085z2.f49291k = c13083x2;
        C13084Y c13084y2 = new C13084Y(mediaEntity, reco, index, editorialCard, editorialVideo);
        c13085z2.m14991t();
        c13085z2.f49292l = c13084y2;
        add(c13085z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean cardNeedsVideoPreparation(String currentVideoAssetUrl, String previousVideoAssetUrl, TextureView videoTexture, String cardTitle) {
        if (currentVideoAssetUrl == null || previousVideoAssetUrl != null) {
            return false;
        }
        TextureView.SurfaceTextureListener surfaceTextureListener = videoTexture.getSurfaceTextureListener();
        if (!(surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d)) {
            videoTexture.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC13089b0(surfaceTextureListener, cardTitle, currentVideoAssetUrl, this));
            return true;
        }
        TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
        if (currentVideoAssetUrl.equals(textureViewSurfaceTextureListenerC7945d.f27156a)) {
            videoTexture.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC13087a0(cardTitle, currentVideoAssetUrl, this));
            return false;
        }
        SurfaceTexture surfaceTexture = videoTexture.getSurfaceTexture();
        if (surfaceTexture != null) {
            textureViewSurfaceTextureListenerC7945d.onSurfaceTextureDestroyed(surfaceTexture);
        }
        cleanupVideoForCard(videoTexture, textureViewSurfaceTextureListenerC7945d.f27158c);
        ViewTreeObserverOnPreDrawListenerC24898t.m31047a(videoTexture, new RunnableC13091c0(videoTexture, cardTitle, currentVideoAssetUrl, this));
        return true;
    }

    private final Pair<Boolean, String> checkForLiveEvent(MediaEntity entity, Map<String, InflectionPoints> idToInflectionPtsMap) {
        InflectionPoints inflectionPoints;
        C15501J.a aVar;
        AirTime airTime;
        Attributes attributes = entity.getAttributes();
        String strM19355s = null;
        boolean z10 = false;
        if (attributes == null || (airTime = attributes.getAirTime()) == null) {
            inflectionPoints = null;
        } else {
            Attributes attributes2 = entity.getAttributes();
            if (!(attributes2 != null ? C19981l.m26521c(attributes2.getSupportsAirTimeUpdates(), Boolean.TRUE) : false)) {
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
                        this.mUpcomingLiveEvents.add(new C8544u<>(id4, EnumC13092d.END, endTime));
                        this.mUpcomingLiveEvents.size();
                        C10083v.m14454j0(this.mUpcomingLiveEvents, null, null, null, null, 63);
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
                    aVar = C15501J.a.SHORT_TIME;
                } else {
                    if (1 <= days && days < 8) {
                        aVar = C15501J.a.SHORT_DAY_AND_TIME;
                    } else {
                        if (8 > days || days > Long.MAX_VALUE) {
                            z11 = false;
                        }
                        aVar = z11 ? C15501J.a.MONTH_AND_DAY : null;
                    }
                }
                strM19355s = aVar != null ? C15501J.m19355s(this.mCtx, startTime, aVar, null) : null;
                String id5 = entity.getId();
                if (id5 != null) {
                    this.mUpcomingLiveEvents.add(new C8544u<>(id5, EnumC13092d.START, startTime));
                    this.mUpcomingLiveEvents.add(new C8544u<>(id5, EnumC13092d.END, endTime));
                    this.mUpcomingLiveEvents.size();
                    C10083v.m14454j0(this.mUpcomingLiveEvents, null, null, null, null, 63);
                }
            } else {
                entity.getId();
                this.mUpcomingLiveEvents.size();
                C10083v.m14454j0(this.mUpcomingLiveEvents, null, null, null, null, 63);
                inflectionPoints.invalidate();
            }
        } catch (Exception unused2) {
        }
        return new Pair<>(Boolean.valueOf(z10), strM19355s);
    }

    private final <T extends AbstractC10469w<?>, S extends ViewDataBinding> void checkToAnimateLiveBadging(T currentModel, T previouslyBoundModel, S binding) {
        C14181r1 c14181r1;
        String str;
        String str2;
        String str3;
        C10583N0 c10583n0;
        String str4;
        String str5;
        String str6;
        C10581M0 c10581m0;
        String str7;
        String str8;
        String str9;
        if ((currentModel instanceof C10581M0) && (previouslyBoundModel instanceof C10581M0) && (binding instanceof AbstractC22758zb)) {
            C10581M0 c10581m1 = (C10581M0) previouslyBoundModel;
            String str10 = c10581m1.f38717d0;
            if (str10 != null && str10.length() > 0 && ((C10581M0) currentModel).f38716c0) {
                AbstractC22758zb abstractC22758zb = (AbstractC22758zb) binding;
                abstractC22758zb.f75774h0.f71464X.setText(c10581m1.f38717d0);
                View liveBadge = abstractC22758zb.f75770d0;
                C19981l.m26524f(liveBadge, "liveBadge");
                CustomTextView upcomingText = abstractC22758zb.f75774h0.f71464X;
                C19981l.m26524f(upcomingText, "upcomingText");
                animateLiveBadgingTransition(liveBadge, upcomingText);
                return;
            }
            if (c10581m1.f38716c0 && (str9 = ((C10581M0) currentModel).f38717d0) != null && str9.length() > 0) {
                AbstractC22758zb abstractC22758zb2 = (AbstractC22758zb) binding;
                CustomTextView upcomingText2 = abstractC22758zb2.f75774h0.f71464X;
                C19981l.m26524f(upcomingText2, "upcomingText");
                View liveBadge2 = abstractC22758zb2.f75770d0;
                C19981l.m26524f(liveBadge2, "liveBadge");
                animateLiveBadgingTransition(upcomingText2, liveBadge2);
                return;
            }
            if (c10581m1.f38716c0 && !((C10581M0) currentModel).f38716c0) {
                View liveBadge3 = ((AbstractC22758zb) binding).f75770d0;
                C19981l.m26524f(liveBadge3, "liveBadge");
                animateLiveBadgingExpiration(liveBadge3);
                return;
            }
            String str11 = c10581m1.f38717d0;
            if (str11 != null && str11.length() > 0 && ((str8 = ((C10581M0) currentModel).f38717d0) == null || str8.length() == 0)) {
                AbstractC22758zb abstractC22758zb3 = (AbstractC22758zb) binding;
                abstractC22758zb3.f75774h0.f71464X.setText(c10581m1.f38717d0);
                CustomTextView upcomingText3 = abstractC22758zb3.f75774h0.f71464X;
                C19981l.m26524f(upcomingText3, "upcomingText");
                animateLiveBadgingExpiration(upcomingText3);
                return;
            }
            String str12 = c10581m1.f38717d0;
            if (str12 == null || (str7 = (c10581m0 = (C10581M0) currentModel).f38717d0) == null || str12.equals(str7)) {
                return;
            }
            CustomTextView upcomingText4 = ((AbstractC22758zb) binding).f75774h0.f71464X;
            C19981l.m26524f(upcomingText4, "upcomingText");
            String str13 = c10581m1.f38717d0;
            C19981l.m26524f(str13, "upcomingTime(...)");
            String str14 = c10581m0.f38717d0;
            C19981l.m26524f(str14, "upcomingTime(...)");
            animateLiveBadgingUpdate(upcomingText4, str13, str14);
            return;
        }
        if ((currentModel instanceof C10583N0) && (previouslyBoundModel instanceof C10583N0) && (binding instanceof AbstractC21898Bb)) {
            C10583N0 c10583n1 = (C10583N0) previouslyBoundModel;
            String str15 = c10583n1.f38744d0;
            if (str15 != null && str15.length() > 0 && ((C10583N0) currentModel).f38742b0.booleanValue()) {
                AbstractC21898Bb abstractC21898Bb = (AbstractC21898Bb) binding;
                abstractC21898Bb.f71350k0.f71464X.setText(c10583n1.f38744d0);
                View liveBadge4 = abstractC21898Bb.f71346g0;
                C19981l.m26524f(liveBadge4, "liveBadge");
                CustomTextView upcomingText5 = abstractC21898Bb.f71350k0.f71464X;
                C19981l.m26524f(upcomingText5, "upcomingText");
                animateLiveBadgingTransition(liveBadge4, upcomingText5);
                return;
            }
            if (c10583n1.f38742b0.booleanValue() && (str6 = ((C10583N0) currentModel).f38744d0) != null && str6.length() > 0) {
                AbstractC21898Bb abstractC21898Bb2 = (AbstractC21898Bb) binding;
                CustomTextView upcomingText6 = abstractC21898Bb2.f71350k0.f71464X;
                C19981l.m26524f(upcomingText6, "upcomingText");
                View liveBadge5 = abstractC21898Bb2.f71346g0;
                C19981l.m26524f(liveBadge5, "liveBadge");
                animateLiveBadgingTransition(upcomingText6, liveBadge5);
                return;
            }
            if (c10583n1.f38742b0.booleanValue() && !((C10583N0) currentModel).f38742b0.booleanValue()) {
                View liveBadge6 = ((AbstractC21898Bb) binding).f71346g0;
                C19981l.m26524f(liveBadge6, "liveBadge");
                animateLiveBadgingExpiration(liveBadge6);
                return;
            }
            String str16 = c10583n1.f38744d0;
            if (str16 != null && str16.length() > 0 && ((str5 = ((C10583N0) currentModel).f38744d0) == null || str5.length() == 0)) {
                AbstractC21898Bb abstractC21898Bb3 = (AbstractC21898Bb) binding;
                abstractC21898Bb3.f71350k0.f71464X.setText(c10583n1.f38744d0);
                CustomTextView upcomingText7 = abstractC21898Bb3.f71350k0.f71464X;
                C19981l.m26524f(upcomingText7, "upcomingText");
                animateLiveBadgingExpiration(upcomingText7);
                return;
            }
            String str17 = c10583n1.f38744d0;
            if (str17 == null || (str4 = (c10583n0 = (C10583N0) currentModel).f38744d0) == null || str17.equals(str4)) {
                return;
            }
            CustomTextView upcomingText8 = ((AbstractC21898Bb) binding).f71350k0.f71464X;
            C19981l.m26524f(upcomingText8, "upcomingText");
            String str18 = c10583n1.f38744d0;
            C19981l.m26524f(str18, "upcomingTime(...)");
            String str19 = c10583n0.f38744d0;
            C19981l.m26524f(str19, "upcomingTime(...)");
            animateLiveBadgingUpdate(upcomingText8, str18, str19);
            return;
        }
        if (!(currentModel instanceof C14181r1) || !(previouslyBoundModel instanceof C14181r1) || !(binding instanceof AbstractC22625re)) {
            String unused = TAG;
            Class<?> cls = currentModel.getClass();
            C19966H c19966h = C19965G.f64588a;
            c19966h.mo26494b(cls).mo26515i();
            c19966h.mo26494b(previouslyBoundModel.getClass()).mo26515i();
            c19966h.mo26494b(binding.getClass()).mo26515i();
            new Throwable().fillInStackTrace();
            return;
        }
        C14181r1 c14181r2 = (C14181r1) previouslyBoundModel;
        String str20 = c14181r2.f49289U;
        if (str20 != null && str20.length() > 0 && ((C14181r1) currentModel).f49288T.booleanValue()) {
            AbstractC22625re abstractC22625re = (AbstractC22625re) binding;
            abstractC22625re.f75105d0.f71464X.setText(c14181r2.f49289U);
            View liveBadge7 = abstractC22625re.f75102a0;
            C19981l.m26524f(liveBadge7, "liveBadge");
            CustomTextView upcomingText9 = abstractC22625re.f75105d0.f71464X;
            C19981l.m26524f(upcomingText9, "upcomingText");
            animateLiveBadgingTransition(liveBadge7, upcomingText9);
            return;
        }
        if (c14181r2.f49288T.booleanValue() && (str3 = ((C14181r1) currentModel).f49289U) != null && str3.length() > 0) {
            AbstractC22625re abstractC22625re2 = (AbstractC22625re) binding;
            CustomTextView upcomingText10 = abstractC22625re2.f75105d0.f71464X;
            C19981l.m26524f(upcomingText10, "upcomingText");
            View liveBadge8 = abstractC22625re2.f75102a0;
            C19981l.m26524f(liveBadge8, "liveBadge");
            animateLiveBadgingTransition(upcomingText10, liveBadge8);
            return;
        }
        if (c14181r2.f49288T.booleanValue() && !((C14181r1) currentModel).f49288T.booleanValue()) {
            View liveBadge9 = ((AbstractC22625re) binding).f75102a0;
            C19981l.m26524f(liveBadge9, "liveBadge");
            animateLiveBadgingExpiration(liveBadge9);
            return;
        }
        String str21 = c14181r2.f49289U;
        if (str21 != null && str21.length() > 0 && ((str2 = ((C14181r1) currentModel).f49289U) == null || str2.length() == 0)) {
            AbstractC22625re abstractC22625re3 = (AbstractC22625re) binding;
            abstractC22625re3.f75105d0.f71464X.setText(c14181r2.f49289U);
            CustomTextView upcomingText11 = abstractC22625re3.f75105d0.f71464X;
            C19981l.m26524f(upcomingText11, "upcomingText");
            animateLiveBadgingExpiration(upcomingText11);
            return;
        }
        String str22 = c14181r2.f49289U;
        if (str22 == null || (str = (c14181r1 = (C14181r1) currentModel).f49289U) == null || str22.equals(str)) {
            return;
        }
        CustomTextView upcomingText12 = ((AbstractC22625re) binding).f75105d0.f71464X;
        C19981l.m26524f(upcomingText12, "upcomingText");
        String str23 = c14181r2.f49289U;
        C19981l.m26524f(str23, "upcomingTime(...)");
        String str24 = c14181r1.f49289U;
        C19981l.m26524f(str24, "upcomingTime(...)");
        animateLiveBadgingUpdate(upcomingText12, str23, str24);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cleanupVideoForCard(TextureView videoTexture, ComponentRenderEvent compEvent) {
        TextureView.SurfaceTextureListener surfaceTextureListener = videoTexture.getSurfaceTextureListener();
        TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d ? (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener : null;
        if (textureViewSurfaceTextureListenerC7945d != null) {
            textureViewSurfaceTextureListenerC7945d.m10406e();
            videoTexture.setSurfaceTextureListener(null);
            if (compEvent != null) {
                EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                compEvent.collectData();
                C13335f.m16940f().m6046d(compEvent);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC21237p countDownToLiveEvent_delegate$lambda$2(InterfaceC9131C interfaceC9131C, ListenNowEpoxyController listenNowEpoxyController) {
        return new C15535X0(new C19964F(), C0911a.m1575g(interfaceC9131C), new C1335r(listenNowEpoxyController, 9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit countDownToLiveEvent_delegate$lambda$2$lambda$1(ListenNowEpoxyController listenNowEpoxyController, C8544u event) {
        C19981l.m26525g(event, "event");
        EnumC13092d enumC13092d = EnumC13092d.END;
        B b10 = event.f29534b;
        if (b10 == enumC13092d) {
            Objects.toString(b10);
            event.toString();
            listenNowEpoxyController.mViewModel.invalidateLiveEventInflectionPoints((String) event.f29533a);
        }
        Objects.toString(b10);
        event.toString();
        listenNowEpoxyController.mViewModel.notifyRecommendationsUpdated();
        return Unit.f64582a;
    }

    private final InterfaceC9141K<String[]> createMLArtworkObserver(final MediaEntity entity) {
        if (entity.getPersistentId() != null) {
            return new InterfaceC9141K() { // from class: com.apple.android.music.listennow.g
                @Override // androidx.lifecycle.InterfaceC9141K
                public final void onChanged(Object obj) {
                    ListenNowEpoxyController.createMLArtworkObserver$lambda$51(this.f46464a, entity, (String[]) obj);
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
    public static final InterfaceC21233l debouncedLookupInflectionPoints_delegate$lambda$0(InterfaceC9131C interfaceC9131C, ListenNowEpoxyController listenNowEpoxyController) {
        return new C15531V0(new C19964F(), C0911a.m1575g(interfaceC9131C), AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS, new C13093d0(1, listenNowEpoxyController, ListenNowEpoxyController.class, "lookupInflectionPoints", "lookupInflectionPoints(Ljava/util/Set;)V", 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getChinAccessibilitySubtitle(Playlist playlist) {
        Attributes attributes = playlist.getAttributes();
        if (!"personal-mix".equals(attributes != null ? attributes.getPlaylistType() : null)) {
            Attributes attributes2 = playlist.getAttributes();
            if (!Link.FEATURE_REPLAY.equals(attributes2 != null ? attributes2.getPlaylistType() : null)) {
                Attributes attributes3 = playlist.getAttributes();
                if (!(attributes3 != null ? C19981l.m26521c(attributes3.getIsChart(), Boolean.TRUE) : false)) {
                    return getChinSubtitle(playlist);
                }
            }
        }
        return C10075n.m14368b0(new String[]{playlist.getTitle(), getChinSubtitle(playlist)}, " ", null, null, new C4042B(5), 30);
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
        if (attributes3 != null ? C19981l.m26521c(attributes3.getIsChart(), Boolean.TRUE) : false) {
            return null;
        }
        return playlist.getTitle();
    }

    private final C13090c getConcertTooltipConfig(Recommendation recommendation) {
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity mediaEntity;
        Attributes attributes;
        C8543t c8543t = C19876d.f64268a;
        String strM25809c = C19458r.m25809c();
        if (strM25809c.length() <= 0) {
            strM25809c = null;
        }
        Map<String, Relationship> relationships = recommendation.getRelationships();
        EditorialNotes editorialNotes = (relationships == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null || (mediaEntity = (MediaEntity) C10075n.m14359S(entities)) == null || (attributes = mediaEntity.getAttributes()) == null) ? null : attributes.getEditorialNotes();
        if (editorialNotes == null) {
            return null;
        }
        String name = editorialNotes.getName();
        String str = editorialNotes.getShort();
        String tagline = editorialNotes.getTagline();
        if (name == null || C1708A.m2860Q(name) || str == null || C1708A.m2860Q(str) || tagline == null || C1708A.m2860Q(tagline)) {
            return null;
        }
        return new C13090c(strM25809c, name, str, tagline);
    }

    private final InterfaceC21237p<Long, C8544u<String, ? extends EnumC13092d, ? extends Date>, Unit> getCountDownToLiveEvent() {
        return (InterfaceC21237p) this.countDownToLiveEvent.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC21233l<Set<String>, Unit> getDebouncedLookupInflectionPoints() {
        return (InterfaceC21233l) this.debouncedLookupInflectionPoints.getValue();
    }

    private final int getInstanceCount(MediaEntity recommendation, MediaEntity entity) {
        String strM10d = C0002c.m10d(recommendation.getId(), entity.getId());
        Integer num = this.duplicateIds.get(strM10d);
        if (num == null) {
            num = 0;
        }
        int iIntValue = num.intValue() + 1;
        this.duplicateIds.put(strM10d, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    private final C0135a getMCompDisposable() {
        return (C0135a) this.mCompDisposable.getValue();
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
    public final C7754c getMSocialHelper() {
        return (C7754c) this.mSocialHelper.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<NavigableSet<C8544u<String, EnumC13092d, Date>>> getMUpcomingEventsLiveData() {
        return (MutableLiveData) this.mUpcomingEventsLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getMetricsKind(MediaEntity mediaEntity) {
        if (mediaEntity.getContentType() != 30) {
            return mediaEntity.getKind();
        }
        C3931c.c cVar = C3931c.Companion;
        int contentType = mediaEntity.getContentType();
        cVar.getClass();
        return C3931c.c.m6024a(contentType);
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

    private final InterfaceC11585S0 getViewController(Context ctx, MediaEntity parent) {
        C11950t0 c11950t0 = new C11950t0(ctx, null);
        c11950t0.f42965W = parent;
        return c11950t0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleTooltipDismiss() {
        Boolean bool;
        synchronized (C19458r.f62485a) {
            bool = Boolean.TRUE;
            C19458r.f62501q = bool;
            Unit unit = Unit.f64582a;
        }
        C19458r.m25810f().m25683h(C19458r.f62498n, bool);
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
        getMCompDisposable().m317d();
        C13095e0 c13095e0 = new C13095e0();
        String str = TAG;
        C3334o c3334oM2315l = C1369o.m2315l(null, c13095e0);
        C2452E c2452e = new C2452E(4);
        str.getClass();
        C1976i c1976iM32279j = c3334oM2315l.m32279j(c2452e, new C11497D0().m15767a());
        getMCompDisposable().mo316c(c13095e0);
        getMCompDisposable().mo316c(c1976iM32279j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logRecommendationImpression(Recommendation reco, int index, C3931c.b seeAllImpression) {
        C3932d c3932d;
        C3931c.b bVarM16932c = C13332c.m16932c(reco, null, index, "shelf", null, null, 112);
        bVarM16932c.f13414n = reco.getRecommendationId();
        C3932d c3932d2 = this.impressionLogger;
        if (c3932d2 != null) {
            c3932d2.m6038k(bVarM16932c.m6022a(), null);
        }
        if (seeAllImpression == null || (c3932d = this.impressionLogger) == null) {
            return;
        }
        c3932d.m6038k(seeAllImpression.m6022a(), reco.getId());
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
        C10083v.m14454j0(set2, null, null, null, null, 63);
        C11590T0<Map<String, InflectionPoints>> value = this.mViewModel.getLiveEventInflectionPointsLiveResult().getValue();
        if (value != null && (map = value.f41892c) != null) {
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
        C10083v.m14454j0(set2, null, null, null, null, 63);
        this.mViewModel.lookupInflectionPoints(C10083v.m14433R0(set2));
        ids.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0135a mCompDisposable_delegate$lambda$8() {
        return new C0135a();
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
    public static final C7754c mSocialHelper_delegate$lambda$10() {
        return new C7754c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData mUpcomingEventsLiveData_delegate$lambda$6(InterfaceC9131C interfaceC9131C, final ListenNowEpoxyController listenNowEpoxyController) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.observe(interfaceC9131C, new InterfaceC9141K() { // from class: com.apple.android.music.listennow.h
            @Override // androidx.lifecycle.InterfaceC9141K
            public final void onChanged(Object obj) {
                ListenNowEpoxyController.mUpcomingEventsLiveData_delegate$lambda$6$lambda$5$lambda$4(this.f46466a, (NavigableSet) obj);
            }
        });
        return mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void mUpcomingEventsLiveData_delegate$lambda$6$lambda$5$lambda$4(ListenNowEpoxyController listenNowEpoxyController, NavigableSet updatedSet) {
        C19981l.m26525g(updatedSet, "updatedSet");
        boolean z10 = false;
        while (!z10) {
            C8544u<String, ? extends EnumC13092d, ? extends Date> c8544u = (C8544u) updatedSet.pollFirst();
            if (c8544u == null) {
                return;
            }
            long time = ((Date) c8544u.f29535c).getTime() - System.currentTimeMillis();
            long j10 = time / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            timeUnit.toMinutes(time);
            Objects.toString(c8544u.f29534b);
            c8544u.toString();
            updatedSet.size();
            NavigableSet navigableSet = updatedSet;
            C10083v.m14454j0(navigableSet, null, null, null, null, 63);
            if (time >= 0) {
                listenNowEpoxyController.getCountDownToLiveEvent().invoke(Long.valueOf(time), c8544u);
                z10 = true;
            } else {
                timeUnit.toMinutes(time);
                c8544u.toString();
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
        TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = new TextureViewSurfaceTextureListenerC7945d(videoAssetUrl, this.mMotionMgrRegistry, componentRenderEvent, cardTitle, 48);
        C6623G c6623g = new C6623G(textureViewSurfaceTextureListenerC7945d, 4);
        if (videoTexture.getWidth() > 0 && videoTexture.getHeight() > 0) {
            c6623g.invoke(videoTexture);
        } else if (!videoTexture.isLaidOut() || videoTexture.isLayoutRequested()) {
            videoTexture.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC13103i0(videoTexture, textureViewSurfaceTextureListenerC7945d, c6623g));
        } else if (videoTexture.getSurfaceTextureListener() == textureViewSurfaceTextureListenerC7945d) {
            c6623g.invoke(videoTexture);
        }
        videoTexture.setSurfaceTextureListener(textureViewSurfaceTextureListenerC7945d);
        SurfaceTexture surfaceTexture = videoTexture.getSurfaceTexture();
        if (surfaceTexture != null) {
            textureViewSurfaceTextureListenerC7945d.m10405d(surfaceTexture);
        }
        return componentRenderEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepareVideoForCard$lambda$131$lambda$128(TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d, View view) {
        C19981l.m26525g(view, "<this>");
        textureViewSurfaceTextureListenerC7945d.m10407f(view.getWidth(), view.getHeight());
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshInflectionPoints() {
        Map<String, InflectionPoints> map;
        this.mInflectionPtRefreshRequested = true;
        C11590T0<Map<String, InflectionPoints>> value = this.mViewModel.getLiveEventInflectionPointsLiveResult().getValue();
        if (value == null || (map = value.f41892c) == null) {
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
            C10083v.m14454j0(linkedHashSet, null, null, null, null, 63);
            getDebouncedLookupInflectionPoints().invoke(linkedHashSet);
        }
    }

    private final void superHeroContainerA(InterfaceC10405X interfaceC10405X, InterfaceC21233l<Object, Unit> interfaceC21233l, InterfaceC21233l<? super AbstractC10432l.a, Unit> interfaceC21233l2, InterfaceC21233l<? super AbstractC10432l.a, Unit> interfaceC21233l3, InterfaceC21238q<? super AbstractC10469w<?>, ? super AbstractC10432l.a, ? super AbstractC10469w<?>, Unit> interfaceC21238q) {
        C13105j0 c13105j0 = new C13105j0(interfaceC21233l2, interfaceC21233l3, interfaceC21238q);
        interfaceC21233l.invoke(c13105j0);
        interfaceC10405X.add(c13105j0);
    }

    @Override // com.apple.android.music.common.recyclerview.Typed6EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(List<? extends Recommendation> list, SocialProfile socialProfile, Map<String, ? extends List<? extends C15588t0<? extends String, SocialProfile>>> map, Map<String, ? extends InflectionPoints> map2, BaseCollectionItemView baseCollectionItemView, C13181b c13181b) {
        buildModels2(list, socialProfile, (Map<String, ? extends List<C15588t0<String, SocialProfile>>>) map, (Map<String, InflectionPoints>) map2, baseCollectionItemView, c13181b);
    }

    public final C3932d getImpressionLogger() {
        return this.impressionLogger;
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        removeModelBuildListener(this.mModelBuildLstnr);
        C13101h0 c13101h0 = new C13101h0();
        addModelBuildListener(c13101h0);
        this.mModelBuildLstnr = c13101h0;
        this.mParentVisibilityTracker.mo14697c(recyclerView);
        this.mParentVisibilityTracker.mo14696a(recyclerView);
        C3932d c3932d = this.impressionLogger;
        if (c3932d != null) {
            c3932d.m6028a(recyclerView);
        } else {
            getMImpressionRecyclerViews().add(recyclerView);
        }
        recyclerView.removeOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
        recyclerView.addOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
        RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.f33596b0 = true;
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        removeModelBuildListener(this.mModelBuildLstnr);
        this.mModelBuildLstnr = null;
        this.mParentVisibilityTracker.mo14697c(recyclerView);
        getMCompDisposable().m317d();
        C3932d c3932d = this.impressionLogger;
        if (c3932d != null) {
            c3932d.m6040m(recyclerView);
        } else {
            getMImpressionRecyclerViews().remove(recyclerView);
        }
        recyclerView.removeOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onExceptionSwallowed(RuntimeException exception) {
        C19981l.m26525g(exception, "exception");
        super.onExceptionSwallowed(exception);
    }

    public final void onListenNowTabShown() {
        refreshInflectionPoints();
    }

    public final void pauseMotion() {
        this.mMotionMgrRegistry.mo10403c();
    }

    public final void restartMotion() {
        this.mEpoxyVisRegistry.m14698a();
    }

    public final void setImpressionLogger(C3932d c3932d) {
        this.impressionLogger = c3932d;
        Iterator<RecyclerView> it = getMImpressionRecyclerViews().iterator();
        while (it.hasNext()) {
            if (c3932d != null) {
                c3932d.m6028a(it.next());
            }
            it.remove();
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0102  */
    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(List<? extends Recommendation> recommendations, SocialProfile userProfile, Map<String, ? extends List<C15588t0<String, SocialProfile>>> badgingMap, Map<String, InflectionPoints> idToInflectionPtsMap, BaseCollectionItemView upsellBanner, C13181b config) {
        InterfaceC11585S0 interfaceC11585S0;
        boolean zBuildStandardSwoosh;
        String artworkBGColor;
        this = this;
        InterfaceC11585S0 viewController = this.getViewController(this.mCtx, null);
        if (upsellBanner != null) {
            C12561j0 c12561j0 = new C12561j0();
            c12561j0.m14988p("banner");
            c12561j0.m14991t();
            c12561j0.f44811l = upsellBanner;
            C13114s c13114s = new C13114s(viewController, upsellBanner);
            c12561j0.m14991t();
            c12561j0.f44810k = c13114s;
            this.add(c12561j0);
        }
        final boolean z10 = this.mCtx.getResources().getBoolean(R.bool.is_tablet);
        C15655x0 c15655x0 = new C15655x0();
        c15655x0.m14988p("header");
        String string = !z10 ? this.mCtx.getString(R.string.listen_now) : null;
        c15655x0.m14991t();
        c15655x0.f53076y = string;
        if (this.mCtx.getResources().getBoolean(R.bool.listen_now_show_user_profile_badge)) {
            String imageUrl = userProfile != null ? userProfile.getImageUrl() : null;
            c15655x0.m14991t();
            c15655x0.f53069H = imageUrl;
            if (userProfile == null || (artworkBGColor = userProfile.getArtworkBGColor()) == null) {
                artworkBGColor = "#00000000";
            }
            c15655x0.m14991t();
            c15655x0.f53070L = artworkBGColor;
            String title = userProfile != null ? userProfile.getTitle() : null;
            c15655x0.m14991t();
            c15655x0.f53071M = title;
            C13115t c13115t = this.new C13115t(userProfile, z10, viewController);
            c15655x0.m14991t();
            c15655x0.f53073k = c13115t;
        } else {
            InterfaceC10411b0<C15655x0, AbstractC10432l.a> interfaceC10411b0 = new InterfaceC10411b0() { // from class: com.apple.android.music.listennow.c
                @Override // com.airbnb.epoxy.InterfaceC10411b0
                public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
                    ListenNowEpoxyController.buildModels$lambda$22$lambda$17(z10, (C15655x0) abstractC10469w, (AbstractC10432l.a) obj, i10);
                }
            };
            c15655x0.m14991t();
            c15655x0.f53073k = interfaceC10411b0;
        }
        C13185f c13185f = new C13185f(z10, 0);
        c15655x0.m14991t();
        c15655x0.f53074l = c13185f;
        this.add(c15655x0);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        boolean z11 = false;
        boolean zMo15094r = mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).mo15094r() : false;
        this.mInflectionPtsLookupIds.clear();
        this.mUpcomingLiveEvents.clear();
        if (recommendations != null) {
            int i10 = 0;
            boolean z12 = false;
            for (Object obj : recommendations) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                Recommendation recommendation = (Recommendation) obj;
                String displayKind = recommendation.getDisplayKind();
                InterfaceC11585S0 viewController2 = this.getViewController(this.mCtx, recommendation);
                recommendation.getTitle();
                String str = "ShelfItem";
                if (displayKind != null) {
                    switch (displayKind.hashCode()) {
                        case -1597259960:
                            zMo15094r = zMo15094r;
                            interfaceC11585S0 = viewController2;
                            if (displayKind.equals(Recommendation.DisplayKind.MUSIC_SOCIAL_CARD_SHELF)) {
                                this.buildRecommendedFriendsSwoosh(recommendation, i10, interfaceC11585S0);
                            }
                            zBuildStandardSwoosh = false;
                            break;
                        case -480924520:
                            zMo15094r = zMo15094r;
                            interfaceC11585S0 = viewController2;
                            if (displayKind.equals(Recommendation.DisplayKind.MUSIC_COVER_SHELF)) {
                                zBuildStandardSwoosh = this.buildStandardSwoosh(recommendation, badgingMap, i10, interfaceC11585S0, zMo15094r, config != null ? config.f46451b : null);
                                zMo15094r = zMo15094r;
                                interfaceC11585S0 = interfaceC11585S0;
                                i10 = i10;
                            } else {
                                zBuildStandardSwoosh = false;
                            }
                            break;
                        case 7863855:
                            zMo15094r = zMo15094r;
                            interfaceC11585S0 = viewController2;
                            if (displayKind.equals(Recommendation.DisplayKind.MUSIC_CONCERTS_EMPTY_SHELF)) {
                                this.buildInContentConcertTooltip(recommendation, i10, interfaceC11585S0, config != null ? config.f46451b : null);
                            }
                            zBuildStandardSwoosh = false;
                            break;
                        case 588101240:
                            zMo15094r = zMo15094r;
                            interfaceC11585S0 = viewController2;
                            if (displayKind.equals(Recommendation.DisplayKind.MUSIC_UPSELL_SHELF)) {
                                this.buildFriendsUpsell(recommendation, i10, interfaceC11585S0);
                                str = "EditorialHero";
                            }
                            zBuildStandardSwoosh = false;
                            break;
                        case 1335902664:
                            zMo15094r = zMo15094r;
                            interfaceC11585S0 = viewController2;
                            if (displayKind.equals(Recommendation.DisplayKind.MUSIC_CIRCLE_COVER_SHELF)) {
                                this.buildCircleCoverShelf(recommendation, i10, interfaceC11585S0);
                            }
                            zBuildStandardSwoosh = false;
                            break;
                        case 1428345466:
                            zMo15094r = zMo15094r;
                            interfaceC11585S0 = viewController2;
                            if (displayKind.equals(Recommendation.DisplayKind.MUSIC_SUPER_HERO_SHELF)) {
                                buildSuperHero(recommendation, badgingMap, idToInflectionPtsMap, i10, interfaceC11585S0, config != null && config.f46450a);
                                zBuildStandardSwoosh = false;
                                str = "PosterItem";
                            } else {
                                this = this;
                                zBuildStandardSwoosh = false;
                            }
                            break;
                        case 1741406708:
                            if (displayKind.equals(Recommendation.DisplayKind.MUSIC_NOTES_HERO_SHELF)) {
                                interfaceC11585S0 = viewController2;
                                boolean zBuildPowerSwoosh = this.buildPowerSwoosh(recommendation, badgingMap, idToInflectionPtsMap, i10, interfaceC11585S0, zMo15094r, config != null && config.f46450a);
                                this = this;
                                zMo15094r = zMo15094r;
                                zBuildStandardSwoosh = zBuildPowerSwoosh;
                                str = "PosterItem";
                            } else {
                                this = this;
                                interfaceC11585S0 = viewController2;
                                zBuildStandardSwoosh = false;
                            }
                            break;
                        default:
                            interfaceC11585S0 = viewController2;
                            zBuildStandardSwoosh = false;
                            break;
                    }
                } else {
                    interfaceC11585S0 = viewController2;
                    zBuildStandardSwoosh = false;
                }
                interfaceC11585S0.mo2717a(str);
                interfaceC11585S0.mo15845p(C13332c.m16933d(recommendation, i10));
                z12 = z12 || zBuildStandardSwoosh;
                i10 = i11;
                zMo15094r = zMo15094r;
            }
            z11 = z12;
        }
        if (z11) {
            this.listenToMediaLibraryState();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ef A[SYNTHETIC] */
    private final boolean buildStandardSwoosh(Recommendation reco, Map<String, ? extends List<C15588t0<String, SocialProfile>>> badgingMap, int index, InterfaceC11585S0 viewCtrl, boolean isMediaLibReady, InterfaceC21237p<? super MediaEntity, ? super List<C8544u<String, String, String>>, ? extends AbstractC10432l> modelCollector) {
        Relationship relationship;
        MediaEntity[] entities;
        AbstractC10432l abstractC10432lInvoke;
        C3931c.b bVarAddSectionHeader$default = addSectionHeader$default(this, reco, viewCtrl, null, false, 12, null);
        Map<String, Relationship> relationships = reco.getRelationships();
        if (relationships == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) {
            return false;
        }
        C13082W c13082w = new C13082W();
        c13082w.m14988p("recommendation:" + reco.getId() + ":carousel");
        c13082w.m14685G((float) this.STANDARD_SWOOSH_ITEMS_ON_SCREEN);
        c13082w.m14690L(this.peek);
        c13082w.m14689K(new Carousel.C10380b(this.endSpacing, this.mCtx.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top), this.endSpacing, this.mCtx.getResources().getDimensionPixelSize(R.dimen.listen_now_standard_swoosh_margin_bottom), this.itemSpacing));
        c13082w.m14683E(reco.getId());
        C10152c registry = this.mEpoxyVisRegistry;
        C19981l.m26525g(registry, "registry");
        C10151b c10151b = new C10151b(registry);
        c10151b.f38019k = 20;
        c13082w.m14686H(new C13079T(reco, index, bVarAddSectionHeader$default, c10151b));
        c13082w.m14687I(new C13080U(c10151b));
        c13082w.m14688J(new C13081V(reco, index, bVarAddSectionHeader$default));
        reco.getId();
        reco.getTitle();
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        for (MediaEntity mediaEntity : entities) {
            List<C8544u<String, String, String>> listM10232b = this.mSocialBadging.m10232b(mediaEntity, badgingMap);
            if (!C0584G.m1152j(mediaEntity) || isMediaLibReady) {
                abstractC10432lInvoke = mediaEntity.getAttributes() != null ? modelCollector.invoke(mediaEntity, listM10232b) : null;
                if (abstractC10432lInvoke != null) {
                    arrayList.add(abstractC10432lInvoke);
                }
            } else {
                z10 = true;
            }
            if (abstractC10432lInvoke != null) {
                arrayList.add(abstractC10432lInvoke);
            }
        }
        c13082w.m14684F(arrayList);
        add(c13082w);
        return z10;
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13111p implements InterfaceC11571R0.a {
        public C13111p() {
        }

        @Override // com.apple.android.music.common.InterfaceC11571R0.a
        /* JADX INFO: renamed from: c */
        public final PlayerMainFragment.EnumC13745l mo15849c() {
            return null;
        }

        @Override // com.apple.android.music.common.InterfaceC11571R0.a
        /* JADX INFO: renamed from: k */
        public final void mo15850k(int i10, CollectionItemView collectionItemView) {
            if (collectionItemView instanceof C8470d) {
                C19403T0.m25723k(true);
                ListenNowEpoxyController.this.mViewModel.notifyRecommendationsUpdated();
            }
        }

        @Override // com.apple.android.music.common.InterfaceC11571R0.a
        /* JADX INFO: renamed from: r */
        public final boolean mo15851r() {
            return false;
        }

        @Override // com.apple.android.music.common.InterfaceC11571R0.a
        /* JADX INFO: renamed from: v */
        public final boolean mo15852v() {
            return false;
        }

        @Override // com.apple.android.music.common.InterfaceC11571R0.a
        /* JADX INFO: renamed from: o */
        public final void mo15473o(int i10, CollectionItemView collectionItemView) {
        }
    }
}
