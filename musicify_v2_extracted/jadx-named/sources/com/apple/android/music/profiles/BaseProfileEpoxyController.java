package com.apple.android.music.profiles;

import ai.C8535l;
import ai.C8543t;
import ai.InterfaceC8534k;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10056H;
import bi.C10075n;
import bi.C10083v;
import bi.C10085x;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10395M;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10419e0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.airbnb.epoxy.Typed3EpoxyController;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.music.C10533A1;
import com.apple.android.music.C10560F0;
import com.apple.android.music.C10582N;
import com.apple.android.music.C10608a0;
import com.apple.android.music.C13213m0;
import com.apple.android.music.C13214m1;
import com.apple.android.music.C14615s1;
import com.apple.android.music.C15603v1;
import com.apple.android.music.C15659y1;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.SwipingPageHeaderActionButton;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.listennow.ViewOnClickListenerC13193n;
import com.apple.android.music.listennow.ViewOnClickListenerC13196q;
import com.apple.android.music.mediaapi.models.Artist;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RecordLabel;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.StructuredAddress;
import com.apple.android.music.mediaapi.repository.MediaApiPage;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.room2.PathRoomFragment;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.text.DateFormat;
import java.text.Format;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0293P;
import p035Bd.C0354c;
import p041Bj.C0433a;
import p075D9.C0836m;
import p075D9.ViewOnClickListenerC0825b;
import p118F9.C1358d;
import p118F9.C1361g;
import p145Gf.ViewOnClickListenerC1696x;
import p149Gj.C1708A;
import p169Hj.C2038d;
import p195J3.C2456G;
import p195J3.C2501h;
import p195J3.C2519q;
import p196J4.C2599M;
import p196J4.C2604N;
import p201J9.InterfaceC2854a;
import p262M9.C3671p;
import p282N8.C3931c;
import p282N8.C3932d;
import p298O4.C4360Q;
import p485X8.C7698N;
import p524Z6.InterfaceC8239f;
import p579c8.C10150a;
import p733ka.C19876d;
import p758m2.C20565g;
import p803oi.InterfaceC21241t;
import p814p7.C21528a;
import p829q8.AbstractC22088Me;
import p829q8.AbstractC22149Q7;
import p829q8.AbstractC22189Se;
import p829q8.AbstractC22257We;
import p829q8.AbstractC22278Y1;
import p829q8.AbstractC22351c4;
import p829q8.AbstractC22433ge;
import p829q8.AbstractC22672ua;
import p829q8.AbstractC22744ye;
import p829q8.C21972G0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b$\b\u0017\u0018\u0000 Ç\u00012\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00012\u00020\u0006:\u0004È\u0001É\u0001B/\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ3\u0010 \u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0004¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0014H\u0004¢\u0006\u0004\b\"\u0010\u001eJ\u001f\u0010$\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*H\u0014¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*H\u0014¢\u0006\u0004\b.\u0010-J\u0017\u00101\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u0004\u0018\u00010/¢\u0006\u0004\b3\u00104J\u001f\u00108\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u000b2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u0019\u0010;\u001a\u00020\u00032\b\u0010:\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b;\u0010<J1\u0010=\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b=\u0010!J\u0019\u0010>\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010A\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0002H\u0016¢\u0006\u0004\bA\u0010BJ\u0019\u0010C\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bC\u0010?J\u0017\u0010D\u001a\u00020\u00142\u0006\u0010:\u001a\u00020\u0002H\u0016¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bF\u0010?J\u0017\u0010G\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bG\u0010HJA\u0010L\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\u000b2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\bN\u0010OJ\u001f\u0010Q\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u0018H\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\u00032\u0006\u0010P\u001a\u00020\u0018H\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u000bH\u0002¢\u0006\u0004\bU\u0010VJ3\u0010W\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\bW\u0010!J\u001f\u0010[\u001a\u00020\u00142\u0006\u0010Y\u001a\u00020X2\u0006\u0010Z\u001a\u00020\u0005H\u0002¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020\u00142\u0006\u0010]\u001a\u00020XH\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020\u00142\u0006\u0010]\u001a\u00020XH\u0002¢\u0006\u0004\b`\u0010_J\u0017\u0010a\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u0005H\u0002¢\u0006\u0004\ba\u0010bJ9\u0010f\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u00052\u0006\u0010c\u001a\u00020\u00182\u0006\u0010d\u001a\u0002062\b\b\u0002\u0010e\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bf\u0010gJ\u001f\u0010i\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010h\u001a\u00020\u000bH\u0002¢\u0006\u0004\bi\u0010jJI\u0010l\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\u0006\u0010k\u001a\u00020\u000b2\u0006\u0010e\u001a\u00020\u000b2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bl\u0010mJC\u0010n\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\b\b\u0002\u0010e\u001a\u00020\u000b2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bn\u0010MJ\u001b\u0010q\u001a\u0004\u0018\u00010\u00052\b\u0010p\u001a\u0004\u0018\u00010oH\u0002¢\u0006\u0004\bq\u0010rJ7\u0010s\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\b\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bs\u0010tJ7\u0010u\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\b\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bu\u0010tJ7\u0010v\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\b\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bv\u0010tJ7\u0010w\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\b\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bw\u0010tJ\u001f\u0010x\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0002H\u0002¢\u0006\u0004\bx\u0010BJA\u0010{\u001a\u00020\u00142\u0006\u0010y\u001a\u00020\u00052\u0006\u0010Y\u001a\u00020X2\u0006\u0010:\u001a\u00020\u00022\u0006\u0010z\u001a\u00020\u000b2\b\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b{\u0010|J \u0010\u007f\u001a\u00020\u00142\u0006\u0010}\u001a\u00020\u00022\u0006\u0010~\u001a\u00020\u0003H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0019\u0010\u0081\u0001\u001a\u00020\u00032\u0006\u0010}\u001a\u00020\u0002H\u0002¢\u0006\u0005\b\u0081\u0001\u0010<J,\u0010\u0084\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0005\u0012\u00030\u0083\u0001\u0018\u00010\u0082\u00012\b\u0010J\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0015\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J4\u0010\u0089\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u00010\u0082\u00012\b\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010z\u001a\u00020\u000bH\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001d\u0010\b\u001a\u00020\u00078\u0004X\u0084\u0004¢\u0006\u000f\n\u0005\b\b\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R)\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\n\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R&\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\f\u0010\u0093\u0001\u001a\u0005\b\u0094\u0001\u0010V\"\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001f\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0004X\u0084\u0004¢\u0006\u000f\n\u0005\b\u000e\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0017\u0010\u009a\u0001\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0093\u0001R\u0019\u0010\u009b\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0093\u0001R\u001f\u0010\u009c\u0001\u001a\u0002068\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001b\u0010 \u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001b\u0010¢\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001b\u0010¤\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0018\u0010§\u0001\u001a\u00030¦\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R \u0010\u00ad\u0001\u001a\u00020'8DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001R(\u0010®\u0001\u001a\u00020\u00028\u0004@\u0004X\u0084.¢\u0006\u0017\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001\"\u0005\b²\u0001\u0010ER/\u0010\u0012\u001a\u00020\u00032\u0007\u0010³\u0001\u001a\u00020\u00038\u0004@DX\u0084\u000e¢\u0006\u0016\n\u0005\b\u0012\u0010´\u0001\u001a\u0005\b\u0012\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R-\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\b\u0013\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R*\u0010½\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b½\u0001\u0010£\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0005\bÀ\u0001\u0010?R\u0017\u0010Á\u0001\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0001\u0010\u0093\u0001R\u0017\u0010Â\u0001\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010\u0093\u0001R(\u0010Ã\u0001\u001a\u00020\u000b8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bÃ\u0001\u0010\u0093\u0001\u001a\u0005\bÄ\u0001\u0010V\"\u0006\bÅ\u0001\u0010\u0096\u0001R\u0019\u0010Æ\u0001\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010´\u0001¨\u0006Ê\u0001"}, m26487d2 = {"Lcom/apple/android/music/profiles/BaseProfileEpoxyController;", "Lcom/airbnb/epoxy/Typed3EpoxyController;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "", "", "Lcom/apple/android/music/profiles/X;", "Landroid/content/Context;", "ctx", "LJ9/a;", "editSession", "", "numOfFragmentsToPop", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;", "controllerCallbacks", "<init>", "(Landroid/content/Context;LJ9/a;ILcom/apple/android/music/profiles/BaseProfileEpoxyController$b;)V", "data", "isAddMusicMode", "selectedItemIds", "", "buildModels", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLjava/util/Set;)V", "key", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationship", "shelfIndex", "populateViews", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;I)V", "addAboutSection", "()V", "titleToOverride", "configureHeaderImpressions", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;)V", "configureAboutImpression", "id", "onOptionSelectedToolbar", "(ILcom/apple/android/music/mediaapi/models/MediaEntity;)V", "context", "Lcom/apple/android/music/common/t0;", "getViewController", "(Landroid/content/Context;)Lcom/apple/android/music/common/t0;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "LN8/d;", "metricImpressionLogger", "setImpressionLogger", "(LN8/d;)V", "getImpressionLogger", "()LN8/d;", "targetViewId", "", "percentage", "onTitleScrolled", "(IF)V", "entity", "isActionbarOverlay", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "onConfigureHeaderImpressions", "onLogItemDurationOnScreenById", "(Ljava/lang/String;)V", "relationshipKey", "onConfigureImpressions", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "onAddToCurrentlyVisibleIds", "onLogItemDurationOnScreen", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "onRemoveFromCurrentlyVisibleIds", "getConcertItemsToDisplay", "(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "itemIndex", "relationshipTitle", "Lcom/airbnb/epoxy/w;", "addConcertModel", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)Lcom/airbnb/epoxy/w;", "showViewHeader", "(Ljava/lang/String;)Z", "relationships", "isChevronVisible", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z", "hasMoreConcertsThanDisplayLimit", "(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z", "getMaxConcertDisplayCount", "()I", "addViewHeader", "Landroid/view/View;", "view", "roomUrl", "onConcertHeaderClicked", "(Landroid/view/View;Ljava/lang/String;)V", "v", "adjustForSimilarArtistHeader", "(Landroid/view/View;)V", "undoSimilarArtistHeaderAdjustments", "bottomPadding", "(Ljava/lang/String;)I", "relationshipValue", "numViewsToShowOnScreen", "numRows", "addAbsolutePeekCarousel", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;FII)V", "endSpacing", "getPeek", "(Ljava/lang/String;I)I", "index", "addSwipingChartItemA2", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;IILjava/lang/String;I)Lcom/airbnb/epoxy/w;", "addLargeListD3BindingModel", "", "durationInMilliseconds", "getVideoDuration", "(Ljava/lang/Long;)Ljava/lang/String;", "addStackedGridFVideoBindingModel", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;I)Lcom/airbnb/epoxy/w;", "addSwipingGridACatalogOnlyModel", "addSwipingGridBBindingModel", "addFeatureBindingModel", "configureImpressions", "relationShipKey", "position", "setOnClickListeners", "(Ljava/lang/String;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V", LookupType.ITEM, "isAdded", "addItemToEditSession", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V", "isItemInEditSession", "", "", "getActionDetails", "(Ljava/lang/String;)Ljava/util/Map;", "LZ6/f;", "getTopSongsDataSource", "()LZ6/f;", "getParentLocationMetrics", "(Ljava/lang/String;I)Ljava/util/Map;", "Landroid/content/Context;", "getCtx", "()Landroid/content/Context;", "LJ9/a;", "getEditSession", "()LJ9/a;", "setEditSession", "(LJ9/a;)V", "I", "getNumOfFragmentsToPop", "setNumOfFragmentsToPop", "(I)V", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;", "getControllerCallbacks", "()Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;", "numberOfColumnWideForAboutSection", "standardSwooshItemCountOnScreen", "widthRatio", "F", "getWidthRatio", "()F", "latestReleaseRelationship", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "latestReleaseKey", "Ljava/lang/String;", "impressionLogger", "LN8/d;", "Ljava/text/Format;", "RELEASE_YEAR_FORMAT", "Ljava/text/Format;", "profilePageViewController$delegate", "Lai/k;", "getProfilePageViewController", "()Lcom/apple/android/music/common/t0;", "profilePageViewController", "currentData", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getCurrentData", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setCurrentData", "value", "Z", "()Z", "setAddMusicMode", "(Z)V", "Ljava/util/Set;", "getSelectedItemIds", "()Ljava/util/Set;", "setSelectedItemIds", "(Ljava/util/Set;)V", "recommendationId", "getRecommendationId", "()Ljava/lang/String;", "setRecommendationId", "itemSpacing", "peek", "firstConcertShelfEpoxyIndex", "getFirstConcertShelfEpoxyIndex", "setFirstConcertShelfEpoxyIndex", "firstConcertShelfIsReached", "Companion", "b", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class BaseProfileEpoxyController extends Typed3EpoxyController<MediaEntity, Boolean, Set<String>> implements InterfaceC14075X {
    public static final int $stable = 8;
    public static final String ABOUT_SECTION_IMPRESSION_METRIC_ID = "notes";
    public static final String ALL_UPCOMING_CONCERTS = "all-upcoming-concerts";
    public static final String APPEARS_ON_ALBUMS = "appears-on-albums";
    public static final int ARTISTS_TOP_SONGS_VIEW_LIMIT = 24;
    public static final String COMPILATION_ALBUMS = "compilation-albums";
    public static final String FEATURED_ALBUMS = "featured-albums";
    public static final String FEATURED_PLAYLISTS = "featured-playlists";
    public static final String FEATURED_RELEASE = "featured-release";
    public static final String FULL_ALBUMS = "full-albums";
    public static final String LATEST_RELEASE = "latest-release";
    public static final String LIVE_ALBUMS = "live-albums";
    public static final String MORE_TO_HEAR = "more-to-hear";
    public static final String MORE_TO_SEE = "more-to-see";
    public static final String MUSIC_VIDEOS = "music-videos";
    public static final String NEARBY_UPCOMING_CONCERTS = "nearby-upcoming-concerts";
    public static final int PHONE_LAYOUT_CONCERTS_PER_ROW = 5;
    public static final String PLAYLISTS = "playlists";
    private static final int PLAYLIST_FLOW_TRACK_SWOOSH_COLUMNS_ON_SCREEN = 1;
    public static final String RADIO_SHOWS = "radio-shows";
    public static final String RL_LATEST_RELEASES = "latest-releases";
    public static final String RL_TOP_RELEASES = "top-releases";
    public static final String SIMILAR_ARTISTS = "similar-artists";
    public static final String SINGLES = "singles";
    public static final int TABLET_LAYOUT_CONCERTS_PER_ROW = 4;
    private static final String TAG = "BaseProfileEpoxyController";
    public static final String TOP_MUSIC_VIDEOS = "top-music-videos";
    public static final String TOP_SONGS = "top-songs";
    private final Format RELEASE_YEAR_FORMAT;
    private final InterfaceC14029b controllerCallbacks;
    private final Context ctx;
    protected MediaEntity currentData;
    private InterfaceC2854a editSession;
    private int firstConcertShelfEpoxyIndex;
    private boolean firstConcertShelfIsReached;
    private C3932d impressionLogger;
    private boolean isAddMusicMode;
    private final int itemSpacing;
    private String latestReleaseKey;
    private Relationship latestReleaseRelationship;
    private int numOfFragmentsToPop;
    private final int numberOfColumnWideForAboutSection;
    private final int peek;

    /* JADX INFO: renamed from: profilePageViewController$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k profilePageViewController;
    private String recommendationId;
    private Set<String> selectedItemIds;
    private int standardSwooshItemCountOnScreen;
    private final float widthRatio;

    /* JADX INFO: renamed from: com.apple.android.music.profiles.BaseProfileEpoxyController$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC14029b {
        /* JADX INFO: renamed from: A */
        void mo17601A(int i10);
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.BaseProfileEpoxyController$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14030c extends C19980k implements InterfaceC21241t<String, View, MediaEntity, Integer, String, Integer, Unit> {
        /* JADX INFO: renamed from: g */
        public final Object m17602g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            String p8 = (String) obj;
            View p10 = (View) obj2;
            MediaEntity p11 = (MediaEntity) obj3;
            int iIntValue = ((Number) obj6).intValue();
            C19981l.m26525g(p8, "p0");
            C19981l.m26525g(p10, "p1");
            C19981l.m26525g(p11, "p2");
            ((BaseProfileEpoxyController) this.receiver).setOnClickListeners(p8, p10, p11, ((Number) obj4).intValue(), (String) obj5, iIntValue);
            return Unit.f64582a;
        }
    }

    public /* synthetic */ BaseProfileEpoxyController(Context context, InterfaceC2854a interfaceC2854a, int i10, InterfaceC14029b interfaceC14029b, int i11, C19976g c19976g) {
        this(context, (i11 & 2) != 0 ? null : interfaceC2854a, (i11 & 4) != 0 ? 0 : i10, interfaceC14029b);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01c3, code lost:
    
        if (r21.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.ALL_UPCOMING_CONCERTS) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01e0, code lost:
    
        if (r21.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01e4, code lost:
    
        r19 = r8;
        r8 = r4;
        r2 = r0.addConcertModel(r21, r2, r3, r22.getTitle(), r5);
        r0 = r20;
        r5 = r25;
        r13 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0225, code lost:
    
        if (r21.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.RADIO_SHOWS) == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0232, code lost:
    
        if (r21.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.FEATURED_ALBUMS) == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x012b, code lost:
    
        if (r21.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.SINGLES) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0134, code lost:
    
        if (r21.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.FEATURED_PLAYLISTS) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0154, code lost:
    
        if (r21.equals(r6) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0157, code lost:
    
        r13 = r6;
        r19 = r8;
        r8 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0163, code lost:
    
        if (r21.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.FULL_ALBUMS) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x016c, code lost:
    
        if (r21.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.LIVE_ALBUMS) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0175, code lost:
    
        if (r21.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.SIMILAR_ARTISTS) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x017e, code lost:
    
        if (r21.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.APPEARS_ON_ALBUMS) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0187, code lost:
    
        if (r21.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.MUSIC_VIDEOS) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0190, code lost:
    
        if (r21.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.RL_LATEST_RELEASES) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0199, code lost:
    
        if (r21.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.MORE_TO_HEAR) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01a2, code lost:
    
        if (r21.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.COMPILATION_ALBUMS) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01a6, code lost:
    
        r2 = r0.addSwipingGridBBindingModel(r21, r2, r22.getTitle(), r5);
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:55:0x011a. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void addAbsolutePeekCarousel(String relationshipKey, Relationship relationshipValue, float numViewsToShowOnScreen, int numRows, int shelfIndex) {
        String str;
        String str2;
        boolean z10;
        Object obj;
        AbstractC10469w<?> abstractC10469wAddSwipingChartItemA2;
        BaseProfileEpoxyController baseProfileEpoxyController = this;
        int i10 = shelfIndex;
        int i11 = 0;
        boolean z11 = true;
        if (!baseProfileEpoxyController.firstConcertShelfIsReached) {
            baseProfileEpoxyController.firstConcertShelfEpoxyIndex++;
        }
        if (C19981l.m26521c(relationshipKey, NEARBY_UPCOMING_CONCERTS) || C19981l.m26521c(relationshipKey, ALL_UPCOMING_CONCERTS)) {
            baseProfileEpoxyController.firstConcertShelfIsReached = true;
        }
        MediaEntity[] entities = relationshipValue.getEntities();
        if (entities == null || entities.length == 0) {
            return;
        }
        C10150a c10150a = new C10150a();
        c10150a.m14989q("abs", relationshipKey);
        c10150a.m14683E(relationshipKey);
        c10150a.m14686H(new C0836m(relationshipKey, baseProfileEpoxyController));
        c10150a.m14687I(new C2501h());
        int dimensionPixelSize = baseProfileEpoxyController.ctx.getResources().getDimensionPixelSize(baseProfileEpoxyController.isAddMusicMode ? R.dimen.playlist_item_margin_horizontal : R.dimen.endMargin);
        String str3 = TOP_SONGS;
        int i12 = (C19981l.m26521c(relationshipKey, TOP_SONGS) || C19981l.m26521c(relationshipKey, NEARBY_UPCOMING_CONCERTS) || C19981l.m26521c(relationshipKey, ALL_UPCOMING_CONCERTS)) ? 0 : baseProfileEpoxyController.itemSpacing;
        String str4 = LATEST_RELEASE;
        int dimensionPixelSize2 = (C19981l.m26521c(relationshipKey, LATEST_RELEASE) || C19981l.m26521c(relationshipKey, FEATURED_RELEASE)) ? baseProfileEpoxyController.ctx.getResources().getDimensionPixelSize(R.dimen.default_padding) : baseProfileEpoxyController.ctx.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top);
        int iHashCode = relationshipKey.hashCode();
        int dimensionPixelSize3 = (iHashCode == -1653939864 ? relationshipKey.equals(FEATURED_RELEASE) : iHashCode == -1313771642 ? relationshipKey.equals(TOP_SONGS) : iHashCode == 1401299905 && relationshipKey.equals(LATEST_RELEASE)) ? dimensionPixelSize - baseProfileEpoxyController.ctx.getResources().getDimensionPixelSize(R.dimen.favorite_icon_width_16) : dimensionPixelSize;
        c10150a.m14690L(baseProfileEpoxyController.getPeek(relationshipKey, dimensionPixelSize));
        Object obj2 = FEATURED_RELEASE;
        c10150a.m14689K(new Carousel.C10380b(dimensionPixelSize3, dimensionPixelSize2, dimensionPixelSize, bottomPadding(relationshipKey), i12));
        int i13 = numRows;
        c10150a.m14682D(i13);
        c10150a.m14685G(numViewsToShowOnScreen);
        ArrayList arrayList = new ArrayList();
        int length = entities.length;
        int i14 = 0;
        while (i11 < length) {
            int i15 = i11;
            MediaEntity mediaEntity = entities[i15];
            int i16 = i14 + 1;
            switch (relationshipKey.hashCode()) {
                case -1865828127:
                    str = str4;
                    str2 = str3;
                    z10 = z11;
                    obj = obj2;
                    if (!relationshipKey.equals("playlists")) {
                        relationshipValue.getTitle();
                        mediaEntity.getTitle();
                        baseProfileEpoxyController.addSwipingGridBBindingModel(relationshipKey, mediaEntity, relationshipValue.getTitle(), i10);
                        abstractC10469wAddSwipingChartItemA2 = null;
                    } else {
                        abstractC10469wAddSwipingChartItemA2 = baseProfileEpoxyController.addSwipingGridACatalogOnlyModel(relationshipKey, mediaEntity, relationshipValue.getTitle(), i10);
                    }
                    break;
                case -1653939864:
                    str = str4;
                    z10 = z11;
                    obj = obj2;
                    if (!relationshipKey.equals(obj)) {
                        str2 = str3;
                        relationshipValue.getTitle();
                        mediaEntity.getTitle();
                        baseProfileEpoxyController.addSwipingGridBBindingModel(relationshipKey, mediaEntity, relationshipValue.getTitle(), i10);
                        abstractC10469wAddSwipingChartItemA2 = null;
                    } else {
                        str2 = str3;
                        abstractC10469wAddSwipingChartItemA2 = addLargeListD3BindingModel$default(baseProfileEpoxyController, relationshipKey, mediaEntity, 0, relationshipValue.getTitle(), i10, 4, null);
                    }
                    break;
                case -1503697309:
                    str = str4;
                    z10 = z11;
                    obj = obj2;
                    break;
                case -1494907708:
                    str = str4;
                    z10 = z11;
                    obj = obj2;
                    break;
                case -1313771642:
                    z10 = z11;
                    obj = obj2;
                    if (!relationshipKey.equals(str3)) {
                        baseProfileEpoxyController = this;
                        i10 = shelfIndex;
                        str = str4;
                        str2 = str3;
                        relationshipValue.getTitle();
                        mediaEntity.getTitle();
                        baseProfileEpoxyController.addSwipingGridBBindingModel(relationshipKey, mediaEntity, relationshipValue.getTitle(), i10);
                        abstractC10469wAddSwipingChartItemA2 = null;
                    } else {
                        baseProfileEpoxyController = this;
                        int i17 = i13;
                        str = str4;
                        abstractC10469wAddSwipingChartItemA2 = baseProfileEpoxyController.addSwipingChartItemA2(relationshipKey, mediaEntity, i14, i17, relationshipValue.getTitle(), shelfIndex);
                        i10 = shelfIndex;
                        str2 = str3;
                    }
                    break;
                case -1252115376:
                    break;
                case -621458748:
                    if (relationshipKey.equals(RL_TOP_RELEASES)) {
                        str = str4;
                        str2 = str3;
                        z10 = z11;
                        obj = obj2;
                        abstractC10469wAddSwipingChartItemA2 = baseProfileEpoxyController.addSwipingGridACatalogOnlyModel(relationshipKey, mediaEntity, relationshipValue.getTitle(), i10);
                    }
                    str = str4;
                    str2 = str3;
                    z10 = z11;
                    obj = obj2;
                    relationshipValue.getTitle();
                    mediaEntity.getTitle();
                    baseProfileEpoxyController.addSwipingGridBBindingModel(relationshipKey, mediaEntity, relationshipValue.getTitle(), i10);
                    abstractC10469wAddSwipingChartItemA2 = null;
                    break;
                case -218577166:
                    break;
                case 308521336:
                    if (relationshipKey.equals(TOP_MUSIC_VIDEOS)) {
                        str = str4;
                        z10 = z11;
                        obj = obj2;
                        abstractC10469wAddSwipingChartItemA2 = baseProfileEpoxyController.addFeatureBindingModel(relationshipKey, mediaEntity, relationshipValue.getTitle(), i10);
                        str2 = str3;
                    }
                    str = str4;
                    str2 = str3;
                    z10 = z11;
                    obj = obj2;
                    relationshipValue.getTitle();
                    mediaEntity.getTitle();
                    baseProfileEpoxyController.addSwipingGridBBindingModel(relationshipKey, mediaEntity, relationshipValue.getTitle(), i10);
                    abstractC10469wAddSwipingChartItemA2 = null;
                    break;
                case 352733998:
                    break;
                case 410890120:
                    break;
                case 490624210:
                    break;
                case 672642048:
                    break;
                case 832546307:
                    break;
                case 887466026:
                    break;
                case 1310418917:
                    break;
                case 1353476322:
                    break;
                case 1401299905:
                    break;
                case 1814380409:
                    if (relationshipKey.equals(MORE_TO_SEE)) {
                        abstractC10469wAddSwipingChartItemA2 = baseProfileEpoxyController.addStackedGridFVideoBindingModel(relationshipKey, mediaEntity, relationshipValue.getTitle(), i10);
                        str = str4;
                        str2 = str3;
                        z10 = z11;
                        obj = obj2;
                    }
                    str = str4;
                    str2 = str3;
                    z10 = z11;
                    obj = obj2;
                    relationshipValue.getTitle();
                    mediaEntity.getTitle();
                    baseProfileEpoxyController.addSwipingGridBBindingModel(relationshipKey, mediaEntity, relationshipValue.getTitle(), i10);
                    abstractC10469wAddSwipingChartItemA2 = null;
                    break;
                case 2041224706:
                    break;
                case 2094531883:
                    break;
                default:
                    str = str4;
                    str2 = str3;
                    z10 = z11;
                    obj = obj2;
                    relationshipValue.getTitle();
                    mediaEntity.getTitle();
                    baseProfileEpoxyController.addSwipingGridBBindingModel(relationshipKey, mediaEntity, relationshipValue.getTitle(), i10);
                    abstractC10469wAddSwipingChartItemA2 = null;
                    break;
            }
            if (abstractC10469wAddSwipingChartItemA2 != null) {
                arrayList.add(abstractC10469wAddSwipingChartItemA2);
            }
            i11 = i15 + 1;
            obj2 = obj;
            str4 = str;
            i14 = i16;
            str3 = str2;
            z11 = z10;
            i13 = numRows;
        }
        c10150a.m14684F(arrayList);
        baseProfileEpoxyController.add(c10150a);
    }

    public static /* synthetic */ void addAbsolutePeekCarousel$default(BaseProfileEpoxyController baseProfileEpoxyController, String str, Relationship relationship, float f10, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addAbsolutePeekCarousel");
        }
        if ((i12 & 8) != 0) {
            i10 = 1;
        }
        baseProfileEpoxyController.addAbsolutePeekCarousel(str, relationship, f10, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addAbsolutePeekCarousel$lambda$19$lambda$18$lambda$15(String str, BaseProfileEpoxyController baseProfileEpoxyController, C10150a c10150a, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
        if (C19981l.m26521c(str, SIMILAR_ARTISTS)) {
            absolutePeekCarousel.setBackgroundColor(baseProfileEpoxyController.ctx.getColor(R.color.secondary_background_color));
        }
    }

    private final AbstractC10469w<?> addConcertModel(String relationshipKey, MediaEntity entity, int itemIndex, String relationshipTitle, int shelfIndex) {
        MediaEntity venue;
        Month month;
        MediaEntity venue2;
        Attributes attributes;
        StructuredAddress structuredAddress;
        boolean z10 = entity instanceof Concert;
        String title = null;
        Concert concert = z10 ? (Concert) entity : null;
        LocalDateTime startLocalDateTime = concert != null ? concert.getStartLocalDateTime() : null;
        Concert concert2 = z10 ? (Concert) entity : null;
        String city = (concert2 == null || (venue2 = concert2.getVenue()) == null || (attributes = venue2.getAttributes()) == null || (structuredAddress = attributes.getStructuredAddress()) == null) ? null : structuredAddress.getCity();
        String displayName = (startLocalDateTime == null || (month = startLocalDateTime.getMonth()) == null) ? null : month.getDisplayName(TextStyle.SHORT_STANDALONE, Locale.getDefault());
        String str = startLocalDateTime != null ? NumberFormat.getInstance(Locale.getDefault()).format(Integer.valueOf(startLocalDateTime.getDayOfMonth())) : null;
        C10582N c10582n = new C10582N();
        c10582n.m14989q(relationshipKey, entity.getId());
        c10582n.m14991t();
        c10582n.f38728x = city;
        Context context = this.ctx;
        C19981l.m26525g(context, "context");
        Concert concert3 = entity instanceof Concert ? (Concert) entity : null;
        if (concert3 != null && (venue = concert3.getVenue()) != null) {
            title = venue.getTitle();
        }
        String strM15431b = C10746b.c.m15431b(context, entity, true);
        StringBuilder sb2 = new StringBuilder();
        if (title != null && !C1708A.m2860Q(title)) {
            sb2.append(title);
        }
        if (strM15431b != null && !C1708A.m2860Q(strM15431b)) {
            if (sb2.length() > 0) {
                sb2.append(" • ");
            }
            sb2.append(strM15431b);
        }
        String string = sb2.toString();
        c10582n.m14991t();
        c10582n.f38729y = string;
        c10582n.m14991t();
        c10582n.f38723H = displayName;
        c10582n.m14991t();
        c10582n.f38724L = str;
        Integer numValueOf = Integer.valueOf(itemIndex);
        c10582n.m14991t();
        c10582n.f38725M = numValueOf;
        C14116x c14116x = new C14116x(this, relationshipKey, entity, relationshipTitle, shelfIndex);
        c10582n.m14991t();
        c10582n.f38726k = c14116x;
        C14117y c14117y = new C14117y(entity, this, relationshipKey);
        c10582n.m14991t();
        c10582n.f38727l = c14117y;
        return c10582n;
    }

    public static /* synthetic */ AbstractC10469w addConcertModel$default(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, int i10, String str2, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addConcertModel");
        }
        if ((i12 & 8) != 0) {
            str2 = null;
        }
        return baseProfileEpoxyController.addConcertModel(str, mediaEntity, i10, str2, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addConcertModel$lambda$4(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, String str2, int i10, C10582N c10582n, AbstractC10432l.a aVar, int i11) {
        BaseProfileEpoxyController baseProfileEpoxyController2;
        String str3;
        MediaEntity mediaEntity2;
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22278Y1 abstractC22278Y1 = viewDataBinding instanceof AbstractC22278Y1 ? (AbstractC22278Y1) viewDataBinding : null;
        if (abstractC22278Y1 != null) {
            View view = abstractC22278Y1.f31017d;
            C19981l.m26524f(view, "getRoot(...)");
            baseProfileEpoxyController2 = baseProfileEpoxyController;
            str3 = str;
            mediaEntity2 = mediaEntity;
            baseProfileEpoxyController2.setOnClickListeners(str3, view, mediaEntity2, i11, str2, i10);
            abstractC22278Y1.f73311a0.setOnClickListener(new ViewOnClickListenerC13193n(mediaEntity2, baseProfileEpoxyController2, i11));
        } else {
            baseProfileEpoxyController2 = baseProfileEpoxyController;
            str3 = str;
            mediaEntity2 = mediaEntity;
        }
        baseProfileEpoxyController2.configureImpressions(str3, mediaEntity2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addConcertModel$lambda$4$lambda$3$lambda$2(MediaEntity mediaEntity, BaseProfileEpoxyController baseProfileEpoxyController, int i10, View view) {
        mediaEntity.getTitle();
        mediaEntity.getId();
        C11950t0 profilePageViewController = baseProfileEpoxyController.getProfilePageViewController();
        C19981l.m26522d(view);
        profilePageViewController.mo2721q(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addConcertModel$lambda$5(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, C10582N c10582n, AbstractC10432l.a aVar, int i10) {
        if (i10 == 4) {
            baseProfileEpoxyController.configureImpressions(str, mediaEntity);
            C3932d c3932d = baseProfileEpoxyController.impressionLogger;
            if (c3932d != null) {
                c3932d.m6029b(mediaEntity.getId());
                return;
            }
            return;
        }
        C3932d c3932d2 = baseProfileEpoxyController.impressionLogger;
        if (c3932d2 != null) {
            c3932d2.m6036i(mediaEntity, null);
        }
        C3932d c3932d3 = baseProfileEpoxyController.impressionLogger;
        if (c3932d3 != null) {
            c3932d3.m6039l(mediaEntity.getId());
        }
    }

    private final AbstractC10469w<?> addFeatureBindingModel(String relationshipKey, MediaEntity entity, String relationshipTitle, int shelfIndex) {
        EditorialNotes editorialNotes;
        C8543t c8543t = C19876d.f64268a;
        String strM26343k = C19876d.a.m26343k(entity);
        Attributes attributes = entity.getAttributes();
        String str = (attributes == null || (editorialNotes = attributes.getEditorialNotes()) == null) ? null : editorialNotes.getShort();
        boolean zM26521c = C19981l.m26521c(relationshipKey, FEATURED_ALBUMS);
        entity.getTitle();
        entity.isFavorite();
        C10608a0 c10608a0 = new C10608a0();
        c10608a0.m14989q(relationshipKey, entity.getId());
        String title = entity.getTitle();
        c10608a0.m14991t();
        c10608a0.f39452x = title;
        boolean zIsExplicit = entity.isExplicit();
        c10608a0.m14991t();
        c10608a0.f39449U = zIsExplicit;
        boolean zM15436g = C10746b.c.m15436g(entity);
        c10608a0.m14991t();
        c10608a0.f39448T = zM15436g;
        String str2 = zM26521c ? null : strM26343k;
        c10608a0.m14991t();
        c10608a0.f39453y = str2;
        if (!zM26521c || (str != null && str.length() != 0)) {
            strM26343k = str;
        }
        c10608a0.m14991t();
        c10608a0.f39444H = strM26343k;
        String imageUrl = entity.getImageUrl();
        c10608a0.m14991t();
        c10608a0.f39446M = imageUrl;
        Integer numValueOf = Integer.valueOf(entity.getContentType());
        c10608a0.m14991t();
        c10608a0.f39445L = numValueOf;
        float imageAspectRatio = entity.getImageAspectRatio();
        c10608a0.m14991t();
        c10608a0.f39447Q = imageAspectRatio;
        C14118z c14118z = new C14118z(this, relationshipKey, entity, relationshipTitle, shelfIndex);
        c10608a0.m14991t();
        c10608a0.f39450k = c14118z;
        C14086e c14086e = new C14086e(this, relationshipKey, entity);
        c10608a0.m14991t();
        c10608a0.f39451l = c14086e;
        return c10608a0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addFeatureBindingModel$lambda$45(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, String str2, int i10, C10608a0 c10608a0, AbstractC10432l.a aVar, int i11) {
        BaseProfileEpoxyController baseProfileEpoxyController2;
        String str3;
        MediaEntity mediaEntity2;
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22351c4 abstractC22351c4 = viewDataBinding instanceof AbstractC22351c4 ? (AbstractC22351c4) viewDataBinding : null;
        if (abstractC22351c4 != null) {
            View view = abstractC22351c4.f31017d;
            C19981l.m26524f(view, "getRoot(...)");
            baseProfileEpoxyController2 = baseProfileEpoxyController;
            str3 = str;
            mediaEntity2 = mediaEntity;
            baseProfileEpoxyController2.setOnClickListeners(str3, view, mediaEntity2, i11, str2, i10);
        } else {
            baseProfileEpoxyController2 = baseProfileEpoxyController;
            str3 = str;
            mediaEntity2 = mediaEntity;
        }
        baseProfileEpoxyController2.configureImpressions(str3, mediaEntity2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addFeatureBindingModel$lambda$46(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, C10608a0 c10608a0, AbstractC10432l.a aVar, int i10) {
        if (i10 == 4) {
            baseProfileEpoxyController.configureImpressions(str, mediaEntity);
            C3932d c3932d = baseProfileEpoxyController.impressionLogger;
            if (c3932d != null) {
                c3932d.m6029b(mediaEntity.getId());
                return;
            }
            return;
        }
        C3932d c3932d2 = baseProfileEpoxyController.impressionLogger;
        if (c3932d2 != null) {
            c3932d2.m6036i(mediaEntity, null);
        }
        C3932d c3932d3 = baseProfileEpoxyController.impressionLogger;
        if (c3932d3 != null) {
            c3932d3.m6039l(mediaEntity.getId());
        }
    }

    private final void addItemToEditSession(MediaEntity item, boolean isAdded) {
        if (!isAdded) {
            InterfaceC2854a interfaceC2854a = this.editSession;
            if (interfaceC2854a != null) {
                interfaceC2854a.mo3689n(item, null);
            }
            Set<String> set = this.selectedItemIds;
            C19968J.m26503a(set).remove(item.getId());
            return;
        }
        InterfaceC2854a interfaceC2854a2 = this.editSession;
        if (interfaceC2854a2 != null) {
            InterfaceC2854a.m4701e(interfaceC2854a2, item, null, 0, 14);
        }
        String id2 = item.getId();
        if (id2 != null) {
            this.selectedItemIds.add(id2);
        }
    }

    private final AbstractC10469w<?> addLargeListD3BindingModel(final String relationshipKey, final MediaEntity entity, int numRows, final String relationshipTitle, final int shelfIndex) {
        Date releaseDate;
        if (getCurrentData() instanceof Artist) {
            C8543t c8543t = C19876d.f64268a;
            String strM26337e = C19876d.a.m26337e(this.ctx, entity);
            if (strM26337e == null) {
                strM26337e = relationshipTitle;
            }
            C10533A1 c10533a1 = new C10533A1();
            c10533a1.m14989q(relationshipKey, entity.getId());
            c10533a1.m14991t();
            c10533a1.f38453y = strM26337e;
            String title = entity.getTitle();
            c10533a1.m14991t();
            c10533a1.f38443H = title;
            boolean zIsExplicit = entity.isExplicit();
            c10533a1.m14991t();
            c10533a1.f38449V = zIsExplicit;
            boolean zM15436g = C10746b.c.m15436g(entity);
            c10533a1.m14991t();
            c10533a1.f38448U = zM15436g;
            String strM26341i = C19876d.a.m26341i(this.ctx, entity);
            c10533a1.m14991t();
            c10533a1.f38444L = strM26341i;
            String imageUrl = entity.getImageUrl();
            c10533a1.m14991t();
            c10533a1.f38445M = imageUrl;
            String artworkBGColor = entity.getArtworkBGColor();
            c10533a1.m14991t();
            c10533a1.f38446Q = artworkBGColor;
            c10533a1.m14991t();
            c10533a1.f38447T = 100;
            InterfaceC10411b0<C10533A1, AbstractC10432l.a> interfaceC10411b0 = new InterfaceC10411b0() { // from class: com.apple.android.music.profiles.h
                @Override // com.airbnb.epoxy.InterfaceC10411b0
                public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
                    BaseProfileEpoxyController baseProfileEpoxyController = this.f49032a;
                    MediaEntity mediaEntity = entity;
                    String str = relationshipTitle;
                    int i11 = shelfIndex;
                    BaseProfileEpoxyController.addLargeListD3BindingModel$lambda$28(baseProfileEpoxyController, relationshipKey, mediaEntity, str, i11, (C10533A1) abstractC10469w, (AbstractC10432l.a) obj, i10);
                }
            };
            c10533a1.m14991t();
            c10533a1.f38450k = interfaceC10411b0;
            InterfaceC10427i0<C10533A1, AbstractC10432l.a> interfaceC10427i0 = new InterfaceC10427i0() { // from class: com.apple.android.music.profiles.i
                @Override // com.airbnb.epoxy.InterfaceC10427i0
                /* JADX INFO: renamed from: g */
                public final void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
                    BaseProfileEpoxyController baseProfileEpoxyController = this;
                    MediaEntity mediaEntity = entity;
                    BaseProfileEpoxyController.addLargeListD3BindingModel$lambda$29(baseProfileEpoxyController, relationshipKey, mediaEntity, (C10533A1) abstractC10469w, (AbstractC10432l.a) obj, i10);
                }
            };
            c10533a1.m14991t();
            c10533a1.f38452x = interfaceC10427i0;
            return c10533a1;
        }
        C13213m0 c13213m0 = new C13213m0();
        c13213m0.m14989q(relationshipKey, entity.getId());
        String title2 = entity.getTitle();
        c13213m0.m14991t();
        c13213m0.f46568L = title2;
        boolean zIsExplicit2 = entity.isExplicit();
        c13213m0.m14991t();
        c13213m0.f46572U = zIsExplicit2;
        boolean zM15436g2 = C10746b.c.m15436g(entity);
        c13213m0.m14991t();
        c13213m0.f46573V = zM15436g2;
        Attributes attributes = entity.getAttributes();
        String str = (attributes == null || (releaseDate = attributes.getReleaseDate()) == null) ? null : this.RELEASE_YEAR_FORMAT.format(releaseDate);
        c13213m0.m14991t();
        c13213m0.f46567H = str;
        String subtitle = entity.getSubtitle();
        c13213m0.m14991t();
        c13213m0.f46569M = subtitle;
        String imageUrl2 = entity.getImageUrl();
        c13213m0.m14991t();
        c13213m0.f46576x = imageUrl2;
        String artworkBGColor2 = entity.getArtworkBGColor();
        c13213m0.m14991t();
        c13213m0.f46577y = artworkBGColor2;
        Integer numValueOf = Integer.valueOf(entity.getContentType());
        c13213m0.m14991t();
        c13213m0.f46570Q = numValueOf;
        float imageAspectRatio = entity.getImageAspectRatio();
        c13213m0.m14991t();
        c13213m0.f46571T = imageAspectRatio;
        C14096j c14096j = new C14096j(numRows, shelfIndex, entity, this, relationshipKey, relationshipTitle);
        c13213m0.m14991t();
        c13213m0.f46574k = c14096j;
        C14098k c14098k = new C14098k(entity, this, relationshipKey);
        c13213m0.m14991t();
        c13213m0.f46575l = c14098k;
        return c13213m0;
    }

    public static /* synthetic */ AbstractC10469w addLargeListD3BindingModel$default(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, int i10, String str2, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addLargeListD3BindingModel");
        }
        if ((i12 & 4) != 0) {
            i10 = 1;
        }
        int i13 = i10;
        if ((i12 & 8) != 0) {
            str2 = null;
        }
        return baseProfileEpoxyController.addLargeListD3BindingModel(str, mediaEntity, i13, str2, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addLargeListD3BindingModel$lambda$28(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, String str2, int i10, C10533A1 c10533a1, AbstractC10432l.a aVar, int i11) {
        BaseProfileEpoxyController baseProfileEpoxyController2;
        String str3;
        MediaEntity mediaEntity2;
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22257We abstractC22257We = viewDataBinding instanceof AbstractC22257We ? (AbstractC22257We) viewDataBinding : null;
        if (abstractC22257We != null) {
            View view = abstractC22257We.f31017d;
            C19981l.m26524f(view, "getRoot(...)");
            baseProfileEpoxyController2 = baseProfileEpoxyController;
            str3 = str;
            mediaEntity2 = mediaEntity;
            baseProfileEpoxyController2.setOnClickListeners(str3, view, mediaEntity2, i11, str2, i10);
            boolean z10 = baseProfileEpoxyController2.isAddMusicMode;
            SwipingPageHeaderActionButton swipingPageHeaderActionButton = abstractC22257We.f73167Y;
            if (z10) {
                swipingPageHeaderActionButton.setVisibility(8);
            } else {
                swipingPageHeaderActionButton.setVisibility(0);
                swipingPageHeaderActionButton.setMediaEntity(mediaEntity2);
                swipingPageHeaderActionButton.setOnClickListener(new ViewOnClickListenerC0825b(baseProfileEpoxyController2, 4));
            }
        } else {
            baseProfileEpoxyController2 = baseProfileEpoxyController;
            str3 = str;
            mediaEntity2 = mediaEntity;
        }
        baseProfileEpoxyController2.configureImpressions(str3, mediaEntity2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addLargeListD3BindingModel$lambda$28$lambda$27$lambda$26(BaseProfileEpoxyController baseProfileEpoxyController, View view) {
        SwipingPageHeaderActionButton swipingPageHeaderActionButton = view instanceof SwipingPageHeaderActionButton ? (SwipingPageHeaderActionButton) view : null;
        MediaEntity mediaEntity = swipingPageHeaderActionButton != null ? swipingPageHeaderActionButton.getMediaEntity() : null;
        Objects.toString(mediaEntity != null ? mediaEntity.getLibraryAttributes() : null);
        baseProfileEpoxyController.getProfilePageViewController().mo15847t(view, mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addLargeListD3BindingModel$lambda$29(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, C10533A1 c10533a1, AbstractC10432l.a aVar, int i10) {
        if (i10 == 4) {
            baseProfileEpoxyController.configureImpressions(str, mediaEntity);
            C3932d c3932d = baseProfileEpoxyController.impressionLogger;
            if (c3932d != null) {
                c3932d.m6029b(mediaEntity.getId());
                return;
            }
            return;
        }
        C3932d c3932d2 = baseProfileEpoxyController.impressionLogger;
        if (c3932d2 != null) {
            c3932d2.m6036i(mediaEntity, null);
        }
        C3932d c3932d3 = baseProfileEpoxyController.impressionLogger;
        if (c3932d3 != null) {
            c3932d3.m6039l(mediaEntity.getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addLargeListD3BindingModel$lambda$32(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, int i10, String str2, int i11, C13213m0 c13213m0, AbstractC10432l.a aVar, int i12) {
        BaseProfileEpoxyController baseProfileEpoxyController2;
        String str3;
        MediaEntity mediaEntity2;
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22149Q7 abstractC22149Q7 = viewDataBinding instanceof AbstractC22149Q7 ? (AbstractC22149Q7) viewDataBinding : null;
        if (abstractC22149Q7 != null) {
            abstractC22149Q7.f72602Z.setVisibility(i12 % i10 == 0 ? 8 : 0);
            View view = abstractC22149Q7.f31017d;
            C19981l.m26524f(view, "getRoot(...)");
            baseProfileEpoxyController2 = baseProfileEpoxyController;
            str3 = str;
            mediaEntity2 = mediaEntity;
            baseProfileEpoxyController2.setOnClickListeners(str3, view, mediaEntity2, i12, str2, i11);
        } else {
            baseProfileEpoxyController2 = baseProfileEpoxyController;
            str3 = str;
            mediaEntity2 = mediaEntity;
        }
        baseProfileEpoxyController2.configureImpressions(str3, mediaEntity2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addLargeListD3BindingModel$lambda$33(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, C13213m0 c13213m0, AbstractC10432l.a aVar, int i10) {
        if (i10 == 4) {
            baseProfileEpoxyController.configureImpressions(str, mediaEntity);
            C3932d c3932d = baseProfileEpoxyController.impressionLogger;
            if (c3932d != null) {
                c3932d.m6029b(mediaEntity.getId());
                return;
            }
            return;
        }
        C3932d c3932d2 = baseProfileEpoxyController.impressionLogger;
        if (c3932d2 != null) {
            c3932d2.m6036i(mediaEntity, null);
        }
        C3932d c3932d3 = baseProfileEpoxyController.impressionLogger;
        if (c3932d3 != null) {
            c3932d3.m6039l(mediaEntity.getId());
        }
    }

    private final AbstractC10469w<?> addStackedGridFVideoBindingModel(String relationshipKey, MediaEntity entity, String relationshipTitle, int shelfIndex) {
        Attributes attributes = entity.getAttributes();
        String videoDuration = getVideoDuration(attributes != null ? attributes.getDurationInMilliseconds() : null);
        entity.getTitle();
        entity.getId();
        C13214m1 c13214m1 = new C13214m1();
        c13214m1.m14989q(relationshipKey, entity.getId());
        String title = entity.getTitle();
        c13214m1.m14991t();
        c13214m1.f46586y = title;
        boolean zIsExplicit = entity.isExplicit();
        c13214m1.m14991t();
        c13214m1.f46581Q = zIsExplicit;
        boolean zM15436g = C10746b.c.m15436g(entity);
        c13214m1.m14991t();
        c13214m1.f46582T = zM15436g;
        c13214m1.m14991t();
        c13214m1.f46578H = videoDuration;
        String imageUrl = entity.getImageUrl();
        c13214m1.m14991t();
        c13214m1.f46579L = imageUrl;
        String artworkBGColor = entity.getArtworkBGColor();
        c13214m1.m14991t();
        c13214m1.f46580M = artworkBGColor;
        float imageAspectRatio = entity.getImageAspectRatio();
        c13214m1.m14991t();
        c13214m1.f46585x = imageAspectRatio;
        C14112t c14112t = new C14112t(this, relationshipKey, entity, relationshipTitle, shelfIndex);
        c13214m1.m14991t();
        c13214m1.f46583k = c14112t;
        C14113u c14113u = new C14113u(entity, this, relationshipKey);
        c13214m1.m14991t();
        c13214m1.f46584l = c14113u;
        return c13214m1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addStackedGridFVideoBindingModel$lambda$36(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, String str2, int i10, C13214m1 c13214m1, AbstractC10432l.a aVar, int i11) {
        BaseProfileEpoxyController baseProfileEpoxyController2;
        String str3;
        MediaEntity mediaEntity2;
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22433ge abstractC22433ge = viewDataBinding instanceof AbstractC22433ge ? (AbstractC22433ge) viewDataBinding : null;
        if (abstractC22433ge != null) {
            View view = abstractC22433ge.f31017d;
            C19981l.m26524f(view, "getRoot(...)");
            baseProfileEpoxyController2 = baseProfileEpoxyController;
            str3 = str;
            mediaEntity2 = mediaEntity;
            baseProfileEpoxyController2.setOnClickListeners(str3, view, mediaEntity2, i11, str2, i10);
        } else {
            baseProfileEpoxyController2 = baseProfileEpoxyController;
            str3 = str;
            mediaEntity2 = mediaEntity;
        }
        baseProfileEpoxyController2.configureImpressions(str3, mediaEntity2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addStackedGridFVideoBindingModel$lambda$37(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, C13214m1 c13214m1, AbstractC10432l.a aVar, int i10) {
        if (i10 == 4) {
            baseProfileEpoxyController.configureImpressions(str, mediaEntity);
            C3932d c3932d = baseProfileEpoxyController.impressionLogger;
            if (c3932d != null) {
                c3932d.m6029b(mediaEntity.getId());
                return;
            }
            return;
        }
        C3932d c3932d2 = baseProfileEpoxyController.impressionLogger;
        if (c3932d2 != null) {
            c3932d2.m6036i(mediaEntity, null);
        }
        C3932d c3932d3 = baseProfileEpoxyController.impressionLogger;
        if (c3932d3 != null) {
            c3932d3.m6039l(mediaEntity.getId());
        }
    }

    private final AbstractC10469w<?> addSwipingChartItemA2(final String relationshipKey, final MediaEntity entity, int index, int numRows, final String relationshipTitle, final int shelfIndex) {
        entity.getTitle();
        entity.getPersistentId();
        LibraryAttributes libraryAttributes = entity.getLibraryAttributes();
        isItemInEditSession(entity);
        Objects.toString(libraryAttributes);
        C12357a.f44236a.getClass();
        int iM16313i = C12357a.m16313i(entity);
        C14615s1 c14615s1 = new C14615s1();
        int i10 = 0;
        c14615s1.m14989q(relationshipKey, entity.getId());
        String title = entity.getTitle();
        c14615s1.m14991t();
        c14615s1.f50066L = title;
        boolean zIsExplicit = entity.isExplicit();
        c14615s1.m14991t();
        c14615s1.f50077b0 = zIsExplicit;
        boolean zM15436g = C10746b.c.m15436g(entity);
        c14615s1.m14991t();
        c14615s1.f50076a0 = zM15436g;
        C8543t c8543t = C19876d.f64268a;
        String strM26343k = C19876d.a.m26343k(entity);
        c14615s1.m14991t();
        c14615s1.f50068Q = strM26343k;
        String imageUrl = entity.getImageUrl();
        c14615s1.m14991t();
        c14615s1.f50081x = imageUrl;
        String artworkBGColor = entity.getArtworkBGColor();
        c14615s1.m14991t();
        c14615s1.f50082y = artworkBGColor;
        c14615s1.m14991t();
        c14615s1.f50074Y = true;
        int contentType = entity.getContentType();
        c14615s1.m14991t();
        c14615s1.f50069T = contentType;
        Long persistentId = entity.getPersistentId();
        long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
        c14615s1.m14991t();
        c14615s1.f50073X = jLongValue;
        c14615s1.m14991t();
        c14615s1.f50071V = iM16313i;
        boolean z10 = this.isAddMusicMode;
        c14615s1.m14991t();
        c14615s1.f50075Z = z10;
        Boolean boolValueOf = Boolean.valueOf(isItemInEditSession(entity));
        c14615s1.m14991t();
        c14615s1.f50072W = boolValueOf;
        float imageAspectRatio = entity.getImageAspectRatio();
        c14615s1.m14991t();
        c14615s1.f50070U = imageAspectRatio;
        Integer numValueOf = Integer.valueOf(index % numRows);
        c14615s1.m14991t();
        c14615s1.f50067M = numValueOf;
        InterfaceC10411b0<C14615s1, AbstractC10432l.a> interfaceC10411b0 = new InterfaceC10411b0() { // from class: com.apple.android.music.profiles.f
            @Override // com.airbnb.epoxy.InterfaceC10411b0
            public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i11) {
                BaseProfileEpoxyController baseProfileEpoxyController = this.f49011a;
                MediaEntity mediaEntity = entity;
                String str = relationshipTitle;
                int i12 = shelfIndex;
                BaseProfileEpoxyController.addSwipingChartItemA2$lambda$23(baseProfileEpoxyController, relationshipKey, mediaEntity, str, i12, (C14615s1) abstractC10469w, (AbstractC10432l.a) obj, i11);
            }
        };
        c14615s1.m14991t();
        c14615s1.f50079k = interfaceC10411b0;
        C14090g c14090g = new C14090g(this, relationshipKey, entity, i10);
        c14615s1.m14991t();
        c14615s1.f50080l = c14090g;
        return c14615s1;
    }

    public static /* synthetic */ AbstractC10469w addSwipingChartItemA2$default(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, int i10, int i11, String str2, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSwipingChartItemA2");
        }
        if ((i13 & 16) != 0) {
            str2 = null;
        }
        return baseProfileEpoxyController.addSwipingChartItemA2(str, mediaEntity, i10, i11, str2, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSwipingChartItemA2$lambda$23(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, String str2, int i10, C14615s1 c14615s1, AbstractC10432l.a aVar, int i11) {
        final BaseProfileEpoxyController baseProfileEpoxyController2;
        String str3;
        final MediaEntity mediaEntity2;
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22744ye abstractC22744ye = viewDataBinding instanceof AbstractC22744ye ? (AbstractC22744ye) viewDataBinding : null;
        if (abstractC22744ye != null) {
            View view = abstractC22744ye.f31017d;
            C19981l.m26524f(view, "getRoot(...)");
            baseProfileEpoxyController2 = baseProfileEpoxyController;
            str3 = str;
            mediaEntity2 = mediaEntity;
            baseProfileEpoxyController2.setOnClickListeners(str3, view, mediaEntity2, i11, str2, i10);
            abstractC22744ye.f75686g0.setMediaEntity(mediaEntity2);
            abstractC22744ye.f75682c0.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.profiles.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BaseProfileEpoxyController.addSwipingChartItemA2$lambda$23$lambda$22$lambda$20(mediaEntity2, baseProfileEpoxyController2, view2);
                }
            });
            abstractC22744ye.f75683d0.setOnCheckedChangeListener(new C14102m(baseProfileEpoxyController2, mediaEntity2, 0));
        } else {
            baseProfileEpoxyController2 = baseProfileEpoxyController;
            str3 = str;
            mediaEntity2 = mediaEntity;
        }
        baseProfileEpoxyController2.configureImpressions(str3, mediaEntity2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSwipingChartItemA2$lambda$23$lambda$22$lambda$20(MediaEntity mediaEntity, BaseProfileEpoxyController baseProfileEpoxyController, View view) {
        mediaEntity.getTitle();
        mediaEntity.getId();
        mediaEntity.getPersistentId();
        C11950t0 profilePageViewController = baseProfileEpoxyController.getProfilePageViewController();
        C19981l.m26522d(view);
        profilePageViewController.mo2721q(mediaEntity, view, 0, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSwipingChartItemA2$lambda$23$lambda$22$lambda$21(BaseProfileEpoxyController baseProfileEpoxyController, MediaEntity mediaEntity, CompoundButton view, boolean z10) {
        C19981l.m26525g(view, "view");
        baseProfileEpoxyController.addItemToEditSession(mediaEntity, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSwipingChartItemA2$lambda$24(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, C14615s1 c14615s1, AbstractC10432l.a aVar, int i10) {
        if (i10 == 4) {
            baseProfileEpoxyController.configureImpressions(str, mediaEntity);
            C3932d c3932d = baseProfileEpoxyController.impressionLogger;
            if (c3932d != null) {
                c3932d.m6029b(mediaEntity.getId());
                return;
            }
            return;
        }
        C3932d c3932d2 = baseProfileEpoxyController.impressionLogger;
        if (c3932d2 != null) {
            c3932d2.m6036i(mediaEntity, null);
        }
        C3932d c3932d3 = baseProfileEpoxyController.impressionLogger;
        if (c3932d3 != null) {
            c3932d3.m6039l(mediaEntity.getId());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    private final AbstractC10469w<?> addSwipingGridACatalogOnlyModel(final String relationshipKey, final MediaEntity entity, final String relationshipTitle, final int shelfIndex) {
        EditorialNotes editorialNotes;
        String subtitle = null;
        subtitle = null;
        switch (relationshipKey) {
            case "compilation-albums":
                C8543t c8543t = C19876d.f64268a;
                Attributes attributes = entity.getAttributes();
                subtitle = C19876d.a.m26338f(attributes != null ? attributes.getReleaseDate() : null);
                break;
            case "more-to-hear":
                Attributes attributes2 = entity.getAttributes();
                if (attributes2 != null && (editorialNotes = attributes2.getEditorialNotes()) != null) {
                    subtitle = editorialNotes.getStandard();
                }
                break;
            case "live-albums":
            case "full-albums":
            case "singles":
                C8543t c8543t2 = C19876d.f64268a;
                Attributes attributes3 = entity.getAttributes();
                subtitle = C19876d.a.m26338f(attributes3 != null ? attributes3.getReleaseDate() : null);
                break;
            default:
                subtitle = entity.getSubtitle();
                break;
        }
        entity.getTitle();
        entity.getId();
        entity.isFavorite();
        C15603v1 c15603v1 = new C15603v1();
        c15603v1.m14989q(relationshipKey, entity.getId());
        String title = entity.getTitle();
        c15603v1.m14991t();
        c15603v1.f52896Q = title;
        boolean zIsExplicit = entity.isExplicit();
        c15603v1.m14991t();
        c15603v1.f52902Y = zIsExplicit;
        boolean zM15436g = C10746b.c.m15436g(entity);
        c15603v1.m14991t();
        c15603v1.f52903Z = zM15436g;
        c15603v1.m14991t();
        c15603v1.f52897T = subtitle;
        String imageUrl = entity.getImageUrl();
        c15603v1.m14991t();
        c15603v1.f52911y = imageUrl;
        String artworkBGColor = entity.getArtworkBGColor();
        c15603v1.m14991t();
        c15603v1.f52893H = artworkBGColor;
        Integer numValueOf = Integer.valueOf(entity.getContentType());
        c15603v1.m14991t();
        c15603v1.f52899V = numValueOf;
        EnumC12444i0 enumC12444i0 = entity.getContentType() == 6 ? EnumC12444i0.CIRCLE : EnumC12444i0.SQUARE;
        c15603v1.m14991t();
        c15603v1.f52895M = enumC12444i0;
        float imageAspectRatio = entity.getImageAspectRatio();
        c15603v1.m14991t();
        c15603v1.f52900W = imageAspectRatio;
        InterfaceC10411b0<C15603v1, AbstractC10432l.a> interfaceC10411b0 = new InterfaceC10411b0() { // from class: com.apple.android.music.profiles.n
            @Override // com.airbnb.epoxy.InterfaceC10411b0
            public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
                BaseProfileEpoxyController.addSwipingGridACatalogOnlyModel$lambda$39(this.f49085a, relationshipKey, entity, relationshipTitle, shelfIndex, (C15603v1) abstractC10469w, (AbstractC10432l.a) obj, i10);
            }
        };
        c15603v1.m14991t();
        c15603v1.f52908k = interfaceC10411b0;
        InterfaceC10427i0<C15603v1, AbstractC10432l.a> interfaceC10427i0 = new InterfaceC10427i0() { // from class: com.apple.android.music.profiles.o
            @Override // com.airbnb.epoxy.InterfaceC10427i0
            /* JADX INFO: renamed from: g */
            public final void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
                BaseProfileEpoxyController.addSwipingGridACatalogOnlyModel$lambda$40(this, relationshipKey, entity, (C15603v1) abstractC10469w, (AbstractC10432l.a) obj, i10);
            }
        };
        c15603v1.m14991t();
        c15603v1.f52910x = interfaceC10427i0;
        return c15603v1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSwipingGridACatalogOnlyModel$lambda$39(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, String str2, int i10, C15603v1 c15603v1, AbstractC10432l.a aVar, int i11) {
        BaseProfileEpoxyController baseProfileEpoxyController2;
        String str3;
        MediaEntity mediaEntity2;
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22088Me abstractC22088Me = viewDataBinding instanceof AbstractC22088Me ? (AbstractC22088Me) viewDataBinding : null;
        if (abstractC22088Me != null) {
            View view = abstractC22088Me.f31017d;
            C19981l.m26524f(view, "getRoot(...)");
            baseProfileEpoxyController2 = baseProfileEpoxyController;
            str3 = str;
            mediaEntity2 = mediaEntity;
            baseProfileEpoxyController2.setOnClickListeners(str3, view, mediaEntity2, i11, str2, i10);
        } else {
            baseProfileEpoxyController2 = baseProfileEpoxyController;
            str3 = str;
            mediaEntity2 = mediaEntity;
        }
        baseProfileEpoxyController2.configureImpressions(str3, mediaEntity2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSwipingGridACatalogOnlyModel$lambda$40(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, C15603v1 c15603v1, AbstractC10432l.a aVar, int i10) {
        if (i10 == 4) {
            baseProfileEpoxyController.configureImpressions(str, mediaEntity);
            C3932d c3932d = baseProfileEpoxyController.impressionLogger;
            if (c3932d != null) {
                c3932d.m6029b(mediaEntity.getId());
                return;
            }
            return;
        }
        C3932d c3932d2 = baseProfileEpoxyController.impressionLogger;
        if (c3932d2 != null) {
            c3932d2.m6036i(mediaEntity, null);
        }
        C3932d c3932d3 = baseProfileEpoxyController.impressionLogger;
        if (c3932d3 != null) {
            c3932d3.m6039l(mediaEntity.getId());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    private final AbstractC10469w<?> addSwipingGridBBindingModel(final String relationshipKey, final MediaEntity entity, final String relationshipTitle, final int shelfIndex) {
        EditorialNotes editorialNotes;
        String subtitle = null;
        subtitle = null;
        switch (relationshipKey) {
            case "compilation-albums":
                C8543t c8543t = C19876d.f64268a;
                Attributes attributes = entity.getAttributes();
                subtitle = C19876d.a.m26338f(attributes != null ? attributes.getReleaseDate() : null);
                break;
            case "more-to-hear":
                Attributes attributes2 = entity.getAttributes();
                if (attributes2 != null && (editorialNotes = attributes2.getEditorialNotes()) != null) {
                    subtitle = editorialNotes.getStandard();
                }
                break;
            case "live-albums":
            case "full-albums":
            case "singles":
                C8543t c8543t2 = C19876d.f64268a;
                Attributes attributes3 = entity.getAttributes();
                subtitle = C19876d.a.m26338f(attributes3 != null ? attributes3.getReleaseDate() : null);
                break;
            default:
                subtitle = entity.getSubtitle();
                break;
        }
        entity.getTitle();
        entity.getId();
        entity.isFavorite();
        Attributes attributes4 = entity.getAttributes();
        if (attributes4 != null) {
            attributes4.getUrl();
        }
        C15659y1 c15659y1 = new C15659y1();
        c15659y1.m14989q(relationshipKey, entity.getId());
        String title = entity.getTitle();
        c15659y1.m14991t();
        c15659y1.f53095Q = title;
        boolean zIsExplicit = entity.isExplicit();
        c15659y1.m14991t();
        c15659y1.f53100X = zIsExplicit;
        boolean zM15436g = C10746b.c.m15436g(entity);
        c15659y1.m14991t();
        c15659y1.f53101Y = zM15436g;
        c15659y1.m14991t();
        c15659y1.f53096T = subtitle;
        String imageUrl = entity.getImageUrl();
        c15659y1.m14991t();
        c15659y1.f53107y = imageUrl;
        String artworkBGColor = entity.getArtworkBGColor();
        c15659y1.m14991t();
        c15659y1.f53092H = artworkBGColor;
        Integer numValueOf = Integer.valueOf(entity.getContentType());
        c15659y1.m14991t();
        c15659y1.f53098V = numValueOf;
        EnumC12444i0 enumC12444i0 = entity.getContentType() == 6 ? EnumC12444i0.CIRCLE : EnumC12444i0.SQUARE;
        c15659y1.m14991t();
        c15659y1.f53094M = enumC12444i0;
        float imageAspectRatio = entity.getImageAspectRatio();
        c15659y1.m14991t();
        c15659y1.f53099W = imageAspectRatio;
        InterfaceC10411b0<C15659y1, AbstractC10432l.a> interfaceC10411b0 = new InterfaceC10411b0() { // from class: com.apple.android.music.profiles.p
            @Override // com.airbnb.epoxy.InterfaceC10411b0
            public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
                BaseProfileEpoxyController.addSwipingGridBBindingModel$lambda$42(this.f49113a, relationshipKey, entity, relationshipTitle, shelfIndex, (C15659y1) abstractC10469w, (AbstractC10432l.a) obj, i10);
            }
        };
        c15659y1.m14991t();
        c15659y1.f53104k = interfaceC10411b0;
        InterfaceC10427i0<C15659y1, AbstractC10432l.a> interfaceC10427i0 = new InterfaceC10427i0() { // from class: com.apple.android.music.profiles.q
            @Override // com.airbnb.epoxy.InterfaceC10427i0
            /* JADX INFO: renamed from: g */
            public final void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
                BaseProfileEpoxyController.addSwipingGridBBindingModel$lambda$43(this, relationshipKey, entity, (C15659y1) abstractC10469w, (AbstractC10432l.a) obj, i10);
            }
        };
        c15659y1.m14991t();
        c15659y1.f53106x = interfaceC10427i0;
        return c15659y1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSwipingGridBBindingModel$lambda$42(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, String str2, int i10, C15659y1 c15659y1, AbstractC10432l.a aVar, int i11) {
        BaseProfileEpoxyController baseProfileEpoxyController2;
        String str3;
        MediaEntity mediaEntity2;
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22189Se abstractC22189Se = viewDataBinding instanceof AbstractC22189Se ? (AbstractC22189Se) viewDataBinding : null;
        if (abstractC22189Se != null) {
            View view = abstractC22189Se.f31017d;
            C19981l.m26524f(view, "getRoot(...)");
            baseProfileEpoxyController2 = baseProfileEpoxyController;
            str3 = str;
            mediaEntity2 = mediaEntity;
            baseProfileEpoxyController2.setOnClickListeners(str3, view, mediaEntity2, i11, str2, i10);
        } else {
            baseProfileEpoxyController2 = baseProfileEpoxyController;
            str3 = str;
            mediaEntity2 = mediaEntity;
        }
        baseProfileEpoxyController2.configureImpressions(str3, mediaEntity2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSwipingGridBBindingModel$lambda$43(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, C15659y1 c15659y1, AbstractC10432l.a aVar, int i10) {
        if (i10 == 4) {
            baseProfileEpoxyController.configureImpressions(str, mediaEntity);
            C3932d c3932d = baseProfileEpoxyController.impressionLogger;
            if (c3932d != null) {
                c3932d.m6029b(mediaEntity.getId());
                return;
            }
            return;
        }
        C3932d c3932d2 = baseProfileEpoxyController.impressionLogger;
        if (c3932d2 != null) {
            c3932d2.m6036i(mediaEntity, null);
        }
        C3932d c3932d3 = baseProfileEpoxyController.impressionLogger;
        if (c3932d3 != null) {
            c3932d3.m6039l(mediaEntity.getId());
        }
    }

    private final void addViewHeader(final String key, final Relationship relationships, final int shelfIndex, final String titleToOverride) {
        SpannableString spannableString;
        boolean zIsChevronVisible = isChevronVisible(key, relationships);
        String title = titleToOverride == null ? relationships.getTitle() : titleToOverride;
        relationships.setTitle(title);
        if (!this.firstConcertShelfIsReached) {
            this.firstConcertShelfEpoxyIndex++;
        }
        C10560F0 c10560f0 = new C10560F0();
        c10560f0.m14988p(key);
        if (zIsChevronVisible) {
            C8543t c8543t = C19876d.f64268a;
            spannableString = C19876d.a.m26342j(this.ctx, title);
        } else {
            spannableString = new SpannableString(title);
        }
        c10560f0.m15212O(spannableString);
        c10560f0.m15211N(false);
        if (this.isAddMusicMode) {
            Float fValueOf = Float.valueOf(this.ctx.getResources().getDimension(R.dimen.playlist_item_margin_horizontal));
            c10560f0.m14991t();
            c10560f0.f38581M = fValueOf;
        }
        InterfaceC10419e0 interfaceC10419e0 = zIsChevronVisible ? new InterfaceC10419e0() { // from class: com.apple.android.music.profiles.v
            @Override // com.airbnb.epoxy.InterfaceC10419e0
            /* JADX INFO: renamed from: i */
            public final void mo222i(AbstractC10469w abstractC10469w, Object obj, View view, int i10) {
                BaseProfileEpoxyController baseProfileEpoxyController = this;
                Relationship relationship = relationships;
                BaseProfileEpoxyController.addViewHeader$lambda$13$lambda$7(key, baseProfileEpoxyController, relationship, (C10560F0) abstractC10469w, (AbstractC10432l.a) obj, view, i10);
            }
        } : null;
        c10560f0.m14991t();
        if (interfaceC10419e0 == null) {
            c10560f0.f38586W = null;
        } else {
            c10560f0.f38586W = new ViewOnClickListenerC10448q0(interfaceC10419e0);
        }
        C2599M c2599m = new C2599M(key, 2, this);
        c10560f0.m14991t();
        c10560f0.f38587k = c2599m;
        C2604N c2604n = new C2604N(key, this);
        c10560f0.m14991t();
        c10560f0.f38588l = c2604n;
        InterfaceC10427i0<C10560F0, AbstractC10432l.a> interfaceC10427i0 = new InterfaceC10427i0() { // from class: com.apple.android.music.profiles.w
            @Override // com.airbnb.epoxy.InterfaceC10427i0
            /* JADX INFO: renamed from: g */
            public final void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
                BaseProfileEpoxyController baseProfileEpoxyController = this.f49143a;
                Relationship relationship = relationships;
                int i11 = shelfIndex;
                String str = titleToOverride;
                BaseProfileEpoxyController.addViewHeader$lambda$13$lambda$12(baseProfileEpoxyController, key, relationship, i11, str, (C10560F0) abstractC10469w, (AbstractC10432l.a) obj, i10);
            }
        };
        c10560f0.m14991t();
        c10560f0.f38589x = interfaceC10427i0;
        add(c10560f0);
    }

    public static /* synthetic */ void addViewHeader$default(BaseProfileEpoxyController baseProfileEpoxyController, String str, Relationship relationship, int i10, String str2, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addViewHeader");
        }
        if ((i11 & 8) != 0) {
            str2 = null;
        }
        baseProfileEpoxyController.addViewHeader(str, relationship, i10, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addViewHeader$lambda$13$lambda$11(String str, BaseProfileEpoxyController baseProfileEpoxyController, C10560F0 c10560f0, AbstractC10432l.a aVar) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22672ua abstractC22672ua = viewDataBinding instanceof AbstractC22672ua ? (AbstractC22672ua) viewDataBinding : null;
        if (abstractC22672ua == null || !C19981l.m26521c(str, SIMILAR_ARTISTS)) {
            return;
        }
        LinearLayout headerSectionLinked = abstractC22672ua.f75346X;
        C19981l.m26524f(headerSectionLinked, "headerSectionLinked");
        baseProfileEpoxyController.undoSimilarArtistHeaderAdjustments(headerSectionLinked);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addViewHeader$lambda$13$lambda$12(BaseProfileEpoxyController baseProfileEpoxyController, String str, Relationship relationship, int i10, String str2, C10560F0 c10560f0, AbstractC10432l.a aVar, int i11) {
        if (i11 == 4) {
            baseProfileEpoxyController.configureHeaderImpressions(str, relationship, i10, str2);
            C3932d c3932d = baseProfileEpoxyController.impressionLogger;
            if (c3932d != null) {
                c3932d.m6029b(str);
                return;
            }
            return;
        }
        C3932d c3932d2 = baseProfileEpoxyController.impressionLogger;
        if (c3932d2 != null) {
            c3932d2.m6037j(str);
        }
        C3932d c3932d3 = baseProfileEpoxyController.impressionLogger;
        if (c3932d3 != null) {
            c3932d3.m6039l(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addViewHeader$lambda$13$lambda$7(String str, BaseProfileEpoxyController baseProfileEpoxyController, Relationship relationship, C10560F0 c10560f0, AbstractC10432l.a aVar, View view, int i10) {
        Bundle bundle = new Bundle();
        if (!C19981l.m26521c(str, NEARBY_UPCOMING_CONCERTS) && !C19981l.m26521c(str, ALL_UPCOMING_CONCERTS)) {
            bundle.putBoolean("intent_key_is_from_top_songs", C19981l.m26521c(str, TOP_SONGS));
            C11950t0 profilePageViewController = baseProfileEpoxyController.getProfilePageViewController();
            C19981l.m26522d(view);
            profilePageViewController.m16103B0(relationship, view, str, bundle);
            return;
        }
        String id2 = baseProfileEpoxyController.getCurrentData().getId();
        Bundle bundle2 = new Bundle();
        bundle2.putString("adamId", id2);
        C19981l.m26522d(view);
        C3671p.m5699p(C4360Q.m6690a(view), R.id.artist_concert_path_room, bundle2, null, null, 12);
        EnumC13331b.m16904K(baseProfileEpoxyController.ctx, null, "seeAll", baseProfileEpoxyController.getProfilePageViewController().mo2725L(0, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addViewHeader$lambda$13$lambda$9(String str, BaseProfileEpoxyController baseProfileEpoxyController, C10560F0 c10560f0, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22672ua abstractC22672ua = viewDataBinding instanceof AbstractC22672ua ? (AbstractC22672ua) viewDataBinding : null;
        if (abstractC22672ua == null || !C19981l.m26521c(str, SIMILAR_ARTISTS)) {
            return;
        }
        LinearLayout headerSectionLinked = abstractC22672ua.f75346X;
        C19981l.m26524f(headerSectionLinked, "headerSectionLinked");
        baseProfileEpoxyController.adjustForSimilarArtistHeader(headerSectionLinked);
    }

    private final void adjustForSimilarArtistHeader(View v9) {
        v9.setBackgroundColor(this.ctx.getColor(R.color.secondary_background_color));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        if (r3.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.MORE_TO_SEE) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        if (r3.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.LATEST_RELEASE) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
    
        if (r3.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.FULL_ALBUMS) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
    
        if (r3.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.LIVE_ALBUMS) != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        if (r3.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.SIMILAR_ARTISTS) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        if (r3.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.APPEARS_ON_ALBUMS) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005e, code lost:
    
        if (r3.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.MUSIC_VIDEOS) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0067, code lost:
    
        if (r3.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.MORE_TO_HEAR) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0070, code lost:
    
        if (r3.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.COMPILATION_ALBUMS) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0079, code lost:
    
        if (r3.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.TOP_MUSIC_VIDEOS) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        if (r3.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.TOP_SONGS) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008b, code lost:
    
        if (r3.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.FEATURED_ALBUMS) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0094, code lost:
    
        if (r3.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.FEATURED_RELEASE) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
    
        if (r3.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.SINGLES) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        if (r3.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.FEATURED_PLAYLISTS) == false) goto L49;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int bottomPadding(String relationshipKey) {
        switch (relationshipKey.hashCode()) {
            case -1653939864:
                break;
            case -1503697309:
                break;
            case -1313771642:
                break;
            case 308521336:
                break;
            case 352733998:
                break;
            case 410890120:
                break;
            case 672642048:
                break;
            case 832546307:
                break;
            case 887466026:
                break;
            case 1310418917:
                break;
            case 1353476322:
                break;
            case 1401299905:
                break;
            case 1814380409:
                break;
            case 2041224706:
                break;
            case 2094531883:
                break;
            default:
                return this.ctx.getResources().getDimensionPixelSize(R.dimen.spacer_c);
        }
        return this.ctx.getResources().getDimensionPixelSize(R.dimen.spacer_c);
    }

    public static /* synthetic */ void configureHeaderImpressions$default(BaseProfileEpoxyController baseProfileEpoxyController, String str, Relationship relationship, int i10, String str2, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: configureHeaderImpressions");
        }
        if ((i11 & 8) != 0) {
            str2 = null;
        }
        baseProfileEpoxyController.configureHeaderImpressions(str, relationship, i10, str2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void configureImpressions(String relationshipKey, MediaEntity entity) {
        String str = "GridItem";
        switch (relationshipKey.hashCode()) {
            case -1653939864:
                if (!relationshipKey.equals(FEATURED_RELEASE)) {
                    str = "ShelfItem";
                }
                break;
            case -621458748:
                if (!relationshipKey.equals(RL_TOP_RELEASES)) {
                    str = "ShelfItem";
                } else {
                    str = "shelf";
                }
                break;
            case 490624210:
                if (!relationshipKey.equals(RL_LATEST_RELEASES)) {
                    str = "ShelfItem";
                } else {
                    str = "shelf";
                }
                break;
            case 1401299905:
                if (!relationshipKey.equals(LATEST_RELEASE)) {
                    str = "ShelfItem";
                }
                break;
            default:
                str = "ShelfItem";
                break;
        }
        C3931c.b bVar = new C3931c.b();
        bVar.f13401a = entity.getId();
        bVar.f13402b = str;
        C3931c.c cVar = C3931c.Companion;
        int contentType = entity.getContentType();
        cVar.getClass();
        bVar.f13403c = C3931c.c.m6024a(contentType);
        bVar.f13409i = entity.getKind();
        bVar.m6023b(System.currentTimeMillis());
        bVar.f13408h = entity.getTitle();
        bVar.f13413m = false;
        bVar.f13412l = false;
        C3932d c3932d = this.impressionLogger;
        if (c3932d != null) {
            c3932d.m6035h(bVar.m6022a(), null);
        }
    }

    private final Map<String, Object> getActionDetails(String relationshipTitle) {
        if (relationshipTitle != null) {
            return C1358d.m2285a("sectionName", relationshipTitle);
        }
        return null;
    }

    private final Relationship getConcertItemsToDisplay(Relationship relationship) {
        MediaEntity[] mediaEntityArr;
        Collection collectionM568l;
        int maxConcertDisplayCount = getMaxConcertDisplayCount();
        MediaEntity[] entities = relationship.getEntities();
        int iMin = Math.min(entities != null ? entities.length : 0, maxConcertDisplayCount);
        MediaEntity[] entities2 = relationship.getEntities();
        if (entities2 == null) {
            mediaEntityArr = null;
        } else {
            if (iMin < 0) {
                throw new IllegalArgumentException(C2519q.m4021d(iMin, "Requested element count ", " is less than zero.").toString());
            }
            if (iMin == 0) {
                collectionM568l = C10085x.f36819a;
            } else if (iMin >= entities2.length) {
                collectionM568l = C10075n.m14379m0(entities2);
            } else if (iMin == 1) {
                collectionM568l = C0354c.m568l(entities2[0]);
            } else {
                ArrayList arrayList = new ArrayList(iMin);
                int i10 = 0;
                for (MediaEntity mediaEntity : entities2) {
                    arrayList.add(mediaEntity);
                    i10++;
                    if (i10 == iMin) {
                        break;
                    }
                }
                collectionM568l = arrayList;
            }
            mediaEntityArr = (MediaEntity[]) collectionM568l.toArray(new MediaEntity[0]);
        }
        return new Relationship((String) null, (String) null, (String) null, (String) null, (String) null, mediaEntityArr, (Map) null, (MediaApiPage) null, (Meta) null, (Attributes) null, 991, (C19976g) null);
    }

    private final int getMaxConcertDisplayCount() {
        if (this.ctx.getResources().getBoolean(R.bool.is_tablet)) {
            return this.ctx.getResources().getInteger(R.integer.profile_top_songs_column_count) * 4;
        }
        return 5;
    }

    private final Map<String, Object> getParentLocationMetrics(String relationshipTitle, int position) {
        return C10056H.m14324s(new Pair("locationPosition", Integer.valueOf(position)), new Pair("name", relationshipTitle), new Pair("locationType", "shelf"));
    }

    private final int getPeek(String relationshipKey, int endSpacing) {
        int iHashCode = relationshipKey.hashCode();
        if (iHashCode != -1313771642) {
            return iHashCode != -1252115376 ? endSpacing : endSpacing;
        }
        if (relationshipKey.equals(TOP_SONGS)) {
            return this.peek + this.ctx.getResources().getDimensionPixelSize(R.dimen.favorite_icon_width_16);
        }
        return this.peek;
    }

    private final InterfaceC8239f getTopSongsDataSource() {
        Map<String, Relationship> views;
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity currentData = getCurrentData();
        Artist artist = currentData instanceof Artist ? (Artist) currentData : null;
        if (artist == null || (views = artist.getViews()) == null || (relationship = views.get(TOP_SONGS)) == null || (entities = relationship.getEntities()) == null) {
            return null;
        }
        return new C21528a(entities, null, null);
    }

    private final String getVideoDuration(Long durationInMilliseconds) {
        if (durationInMilliseconds == null) {
            return null;
        }
        long jLongValue = durationInMilliseconds.longValue();
        return C0433a.m808d((int) (jLongValue / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)), new StringBuilder());
    }

    private final boolean hasMoreConcertsThanDisplayLimit(Relationship relationships) {
        int maxConcertDisplayCount = getMaxConcertDisplayCount();
        MediaEntity[] entities = relationships.getEntities();
        return (entities != null ? entities.length : 0) > maxConcertDisplayCount;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:65:0x00c5  */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        if (r4.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.MORE_TO_SEE) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        if (r4.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.FULL_ALBUMS) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        if (r4.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.LIVE_ALBUMS) != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:
    
        if (r4.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.APPEARS_ON_ALBUMS) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
    
        if (r4.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.MUSIC_VIDEOS) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0061, code lost:
    
        if (r4.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.RL_LATEST_RELEASES) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006a, code lost:
    
        if (r4.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.MORE_TO_HEAR) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0073, code lost:
    
        if (r4.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.COMPILATION_ALBUMS) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
    
        if (r4.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.TOP_MUSIC_VIDEOS) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0085, code lost:
    
        if (r4.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.ALL_UPCOMING_CONCERTS) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008e, code lost:
    
        if (r4.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.RL_TOP_RELEASES) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0097, code lost:
    
        if (r4.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x009e, code lost:
    
        return hasMoreConcertsThanDisplayLimit(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a5, code lost:
    
        if (r4.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.TOP_SONGS) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ae, code lost:
    
        if (r4.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.FEATURED_ALBUMS) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00b7, code lost:
    
        if (r4.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.FEATURED_RELEASE) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00c9, code lost:
    
        r3 = r5.getNext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00cd, code lost:
    
        if (r3 == null) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        if (r4.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.SINGLES) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00d3, code lost:
    
        if (p149Gj.C1708A.m2860Q(r3) == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00d5, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00d8, code lost:
    
        return !r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        if (r4.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.FEATURED_PLAYLISTS) == false) goto L61;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean isChevronVisible(String key, Relationship relationships) {
        boolean z10 = false;
        switch (key.hashCode()) {
            case -1653939864:
                break;
            case -1503697309:
                break;
            case -1313771642:
                break;
            case -1252115376:
                break;
            case -621458748:
                break;
            case -218577166:
                break;
            case 308521336:
                break;
            case 352733998:
                break;
            case 410890120:
                break;
            case 490624210:
                break;
            case 672642048:
                break;
            case 832546307:
                break;
            case 887466026:
                if (key.equals(SIMILAR_ARTISTS)) {
                    return false;
                }
                String next = relationships.getNext();
                return !(next != null || C1708A.m2860Q(next));
            case 1310418917:
                break;
            case 1353476322:
                break;
            case 1814380409:
                break;
            case 2041224706:
                break;
            case 2094531883:
                break;
            default:
                String next2 = relationships.getNext();
                return !(next2 != null || C1708A.m2860Q(next2));
        }
    }

    private final boolean isItemInEditSession(MediaEntity item) {
        InterfaceC2854a interfaceC2854a;
        return C10083v.m14436T(this.selectedItemIds, item.getId()) || ((interfaceC2854a = this.editSession) != null && interfaceC2854a.mo3681f(item));
    }

    private final void onConcertHeaderClicked(View view, String roomUrl) {
        C3671p.m5699p(C2038d.m3383b(view), R.id.artist_concert_path_room, C1361g.m2291d(PathRoomFragment.INTENT_KEY_PATH, roomUrl), null, null, 12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C11950t0 profilePageViewController_delegate$lambda$0(BaseProfileEpoxyController baseProfileEpoxyController) {
        Objects.toString(baseProfileEpoxyController.editSession);
        C11950t0 viewController = baseProfileEpoxyController.getViewController(baseProfileEpoxyController.ctx);
        InterfaceC2854a interfaceC2854a = baseProfileEpoxyController.editSession;
        if (interfaceC2854a != null) {
            viewController.f42888b = interfaceC2854a;
        } else {
            viewController.getClass();
        }
        viewController.f42899y = baseProfileEpoxyController.numOfFragmentsToPop;
        return viewController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setOnClickListeners(final String relationShipKey, View view, final MediaEntity entity, final int position, final String relationshipTitle, final int shelfIndex) {
        view.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.profiles.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BaseProfileEpoxyController.setOnClickListeners$lambda$48(this, relationshipTitle, shelfIndex, relationShipKey, entity, position, view2);
            }
        });
        view.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.profiles.s
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return BaseProfileEpoxyController.setOnClickListeners$lambda$49(this.f49127a, relationshipTitle, shelfIndex, entity, position, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnClickListeners$lambda$48(BaseProfileEpoxyController baseProfileEpoxyController, String str, int i10, String str2, MediaEntity mediaEntity, int i11, View view) {
        baseProfileEpoxyController.getProfilePageViewController().f42891e = baseProfileEpoxyController.getParentLocationMetrics(str, i10);
        if (!C19981l.m26521c(str2, TOP_SONGS)) {
            baseProfileEpoxyController.getProfilePageViewController().f42892f = baseProfileEpoxyController.getActionDetails(str);
            Bundle bundle = new Bundle();
            bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, baseProfileEpoxyController.recommendationId);
            C11950t0 profilePageViewController = baseProfileEpoxyController.getProfilePageViewController();
            C19981l.m26522d(view);
            profilePageViewController.mo2719j(mediaEntity, view, i11, bundle);
            return;
        }
        InterfaceC8239f topSongsDataSource = baseProfileEpoxyController.getTopSongsDataSource();
        if (topSongsDataSource != null) {
            ArrayList arrayListMo2725L = baseProfileEpoxyController.getProfilePageViewController().mo2725L(i11, topSongsDataSource.getItemAtIndex(i11));
            if (baseProfileEpoxyController.isAddMusicMode) {
                return;
            }
            if (str == null || str.length() == 0) {
                CollectionItemView itemAtIndex = topSongsDataSource.getItemAtIndex(i11);
                C19981l.m26524f(itemAtIndex, "getItemAtIndex(...)");
                C13606L0.m17247v(topSongsDataSource, itemAtIndex, baseProfileEpoxyController.ctx, baseProfileEpoxyController.recommendationId, arrayListMo2725L, new android.util.Pair[0]);
            } else {
                CollectionItemView itemAtIndex2 = topSongsDataSource.getItemAtIndex(i11);
                C19981l.m26524f(itemAtIndex2, "getItemAtIndex(...)");
                C13606L0.m17247v(topSongsDataSource, itemAtIndex2, baseProfileEpoxyController.ctx, baseProfileEpoxyController.recommendationId, arrayListMo2725L, new android.util.Pair("sectionName", str));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setOnClickListeners$lambda$49(BaseProfileEpoxyController baseProfileEpoxyController, String str, int i10, MediaEntity mediaEntity, int i11, View view) {
        baseProfileEpoxyController.getProfilePageViewController().f42891e = baseProfileEpoxyController.getParentLocationMetrics(str, i10);
        Bundle bundle = new Bundle();
        bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, baseProfileEpoxyController.recommendationId);
        if (baseProfileEpoxyController.isAddMusicMode) {
            return false;
        }
        C11950t0 profilePageViewController = baseProfileEpoxyController.getProfilePageViewController();
        C19981l.m26522d(view);
        return profilePageViewController.mo2721q(mediaEntity, view, i11, bundle);
    }

    private final boolean showViewHeader(String key) {
        if (getCurrentData() instanceof RecordLabel) {
            return true;
        }
        int iHashCode = key.hashCode();
        if (iHashCode != -1653939864) {
            if (iHashCode != 887466026) {
                if (iHashCode == 1401299905 && key.equals(LATEST_RELEASE)) {
                    return false;
                }
            } else if (key.equals(SIMILAR_ARTISTS)) {
                return false;
            }
        } else if (key.equals(FEATURED_RELEASE)) {
            return false;
        }
        return true;
    }

    private final void undoSimilarArtistHeaderAdjustments(View v9) {
        v9.setBackground(null);
    }

    @Override // com.airbnb.epoxy.Typed3EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(MediaEntity mediaEntity, Boolean bool, Set<String> set) {
        buildModels(mediaEntity, bool.booleanValue(), set);
    }

    public final void configureAboutImpression() {
        if (this.currentData != null) {
            C3931c.b bVar = new C3931c.b();
            bVar.f13401a = ABOUT_SECTION_IMPRESSION_METRIC_ID;
            bVar.f13402b = "shelf";
            C3931c.c cVar = C3931c.Companion;
            int contentType = getCurrentData().getContentType();
            cVar.getClass();
            bVar.f13403c = C3931c.c.m6024a(contentType);
            bVar.f13409i = getCurrentData().getKind();
            bVar.m6023b(System.currentTimeMillis());
            bVar.f13408h = getCurrentData().getTitle();
            bVar.f13413m = false;
            bVar.f13412l = false;
            C3932d c3932d = this.impressionLogger;
            if (c3932d != null) {
                c3932d.m6035h(bVar.m6022a(), null);
            }
        }
    }

    public final void configureHeaderImpressions(String key, Relationship relationship, int shelfIndex, String titleToOverride) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(relationship, "relationship");
        C3931c.b bVar = new C3931c.b();
        bVar.f13401a = key;
        bVar.f13402b = "shelf";
        bVar.f13404d = shelfIndex;
        bVar.m6023b(System.currentTimeMillis());
        if (titleToOverride == null || C1708A.m2860Q(titleToOverride)) {
            titleToOverride = relationship.getTitle();
        }
        bVar.f13408h = titleToOverride;
        bVar.f13413m = false;
        bVar.f13412l = false;
        C3932d c3932d = this.impressionLogger;
        if (c3932d != null) {
            c3932d.m6035h(bVar.m6022a(), null);
        }
    }

    public final InterfaceC14029b getControllerCallbacks() {
        return this.controllerCallbacks;
    }

    public final Context getCtx() {
        return this.ctx;
    }

    public final MediaEntity getCurrentData() {
        MediaEntity mediaEntity = this.currentData;
        if (mediaEntity != null) {
            return mediaEntity;
        }
        C19981l.m26531m("currentData");
        throw null;
    }

    public final InterfaceC2854a getEditSession() {
        return this.editSession;
    }

    public final int getFirstConcertShelfEpoxyIndex() {
        return this.firstConcertShelfEpoxyIndex;
    }

    public final C3932d getImpressionLogger() {
        return this.impressionLogger;
    }

    public final int getNumOfFragmentsToPop() {
        return this.numOfFragmentsToPop;
    }

    public final C11950t0 getProfilePageViewController() {
        return (C11950t0) this.profilePageViewController.getValue();
    }

    public final String getRecommendationId() {
        return this.recommendationId;
    }

    public final Set<String> getSelectedItemIds() {
        return this.selectedItemIds;
    }

    public C11950t0 getViewController(Context context) {
        C19981l.m26525g(context, "context");
        return new C11950t0(this.ctx, null);
    }

    public final float getWidthRatio() {
        return this.widthRatio;
    }

    public boolean isActionbarOverlay(MediaEntity entity) {
        return true;
    }

    /* JADX INFO: renamed from: isAddMusicMode, reason: from getter */
    public final boolean getIsAddMusicMode() {
        return this.isAddMusicMode;
    }

    @Override // com.apple.android.music.profiles.InterfaceC14075X
    public void onAddToCurrentlyVisibleIds(String id2) {
        C3932d c3932d = this.impressionLogger;
        if (c3932d != null) {
            c3932d.m6029b(id2);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        C3932d c3932d = this.impressionLogger;
        if (c3932d != null) {
            c3932d.m6028a(recyclerView);
        }
        C10395M c10395m = new C10395M();
        c10395m.f38019k = 50;
        c10395m.mo14696a(recyclerView);
    }

    @Override // com.apple.android.music.profiles.InterfaceC14075X
    public void onConfigureHeaderImpressions(String key, Relationship relationship, int shelfIndex, String titleToOverride) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(relationship, "relationship");
        configureHeaderImpressions(key, relationship, shelfIndex, titleToOverride);
    }

    @Override // com.apple.android.music.profiles.InterfaceC14075X
    public void onConfigureImpressions(String relationshipKey, MediaEntity entity) {
        C19981l.m26525g(relationshipKey, "relationshipKey");
        C19981l.m26525g(entity, "entity");
        configureImpressions(relationshipKey, entity);
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        C3932d c3932d = this.impressionLogger;
        if (c3932d != null) {
            c3932d.m6040m(recyclerView);
        }
    }

    @Override // com.apple.android.music.profiles.InterfaceC14075X
    public void onLogItemDurationOnScreen(MediaEntity entity) {
        C19981l.m26525g(entity, "entity");
        C3932d c3932d = this.impressionLogger;
        if (c3932d != null) {
            c3932d.m6036i(entity, null);
        }
    }

    @Override // com.apple.android.music.profiles.InterfaceC14075X
    public void onLogItemDurationOnScreenById(String id2) {
        C3932d c3932d = this.impressionLogger;
        if (c3932d != null) {
            c3932d.m6037j(id2);
        }
    }

    public final void onOptionSelectedToolbar(int id2, MediaEntity data) {
        if (data == null || id2 != R.id.action_overflow) {
            return;
        }
        getProfilePageViewController().mo2721q(data, new View(this.ctx), 0, null);
    }

    @Override // com.apple.android.music.profiles.InterfaceC14075X
    public void onRemoveFromCurrentlyVisibleIds(String id2) {
        C3932d c3932d = this.impressionLogger;
        if (c3932d != null) {
            c3932d.m6039l(id2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x0410, code lost:
    
        if (r1.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.APPEARS_ON_ALBUMS) == false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x041c, code lost:
    
        if (r1.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.MUSIC_VIDEOS) == false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0428, code lost:
    
        if (r1.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.RL_LATEST_RELEASES) == false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0434, code lost:
    
        if (r1.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.MORE_TO_HEAR) == false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0440, code lost:
    
        if (r1.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.COMPILATION_ALBUMS) == false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0458, code lost:
    
        if (r1.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.TOP_MUSIC_VIDEOS) == false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x04a5, code lost:
    
        if (r1.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS) == false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x050f, code lost:
    
        if (r1.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.RADIO_SHOWS) == false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x051b, code lost:
    
        if (r1.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.FEATURED_ALBUMS) == false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x051f, code lost:
    
        r2 = r0.ctx.getResources();
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0527, code lost:
    
        if (r0.isAddMusicMode == false) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0529, code lost:
    
        r3 = com.apple.android.music.R.integer.playlist_flow_column_count;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x052d, code lost:
    
        r3 = com.apple.android.music.R.integer.grid_a_column_count;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0530, code lost:
    
        r0.addAbsolutePeekCarousel(r1, r27, r2.getInteger(r3), 1, r28);
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0544, code lost:
    
        if (r1.equals(com.apple.android.music.profiles.BaseProfileEpoxyController.FEATURED_RELEASE) == false) goto L228;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void populateViews(String key, Relationship relationship, int shelfIndex) {
        String str;
        BaseProfileEpoxyController baseProfileEpoxyController;
        float f10;
        Relationship relationship2;
        MediaEntity[] entities;
        String str2;
        String strM26337e;
        String strM26341i;
        SpannableString spannableString;
        MediaEntity[] entities2;
        final String key2 = key;
        final Relationship relationship3 = relationship;
        int i10 = 6;
        C19981l.m26525g(key2, "key");
        C19981l.m26525g(relationship3, "relationship");
        Attributes attributes = relationship3.getAttributes();
        if (attributes != null) {
            attributes.getName();
        }
        boolean z10 = this.ctx.getResources().getBoolean(R.bool.artist_tablet_layout_enabled) && !this.isAddMusicMode;
        boolean z11 = getCurrentData() instanceof Artist;
        if (z10 && z11) {
            if (key2.equals(LATEST_RELEASE) || key2.equals(FEATURED_RELEASE)) {
                this.latestReleaseKey = key2;
                this.latestReleaseRelationship = relationship3;
                return;
            }
            if (key2.equals(TOP_SONGS) && (relationship2 = this.latestReleaseRelationship) != null && (entities = relationship2.getEntities()) != null) {
                if ((!(entities.length == 0)) && (str2 = this.latestReleaseKey) != null && str2.length() > 0) {
                    final Context context = this.ctx;
                    final C14030c c14030c = new C14030c(6, this, BaseProfileEpoxyController.class, "setOnClickListeners", "setOnClickListeners(Ljava/lang/String;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V", 0);
                    final String str3 = this.latestReleaseKey;
                    final Relationship relationship4 = this.latestReleaseRelationship;
                    final C11950t0 profilePageViewController = getProfilePageViewController();
                    C19981l.m26525g(context, "context");
                    C19981l.m26525g(profilePageViewController, "profilePageViewController");
                    ArrayList arrayList = new ArrayList();
                    MediaEntity mediaEntity = (relationship4 == null || (entities2 = relationship4.getEntities()) == null) ? null : entities2[0];
                    C10560F0 c10560f0 = new C10560F0();
                    c10560f0.m14988p(str3);
                    SpannableString spannableString2 = new SpannableString(relationship4 != null ? relationship4.getTitle() : null);
                    c10560f0.m14991t();
                    c10560f0.f38590y = spannableString2;
                    C7698N c7698n = new C7698N(str3, relationship4, this);
                    c10560f0.m14991t();
                    c10560f0.f38589x = c7698n;
                    arrayList.add(c10560f0);
                    C10533A1 c10533a1 = new C10533A1();
                    c10533a1.m14989q(str3, mediaEntity != null ? mediaEntity.getId() : null);
                    if (mediaEntity != null) {
                        C8543t c8543t = C19876d.f64268a;
                        strM26337e = C19876d.a.m26337e(context, mediaEntity);
                    } else {
                        strM26337e = null;
                    }
                    c10533a1.m14991t();
                    c10533a1.f38453y = strM26337e;
                    String title = mediaEntity != null ? mediaEntity.getTitle() : null;
                    c10533a1.m14991t();
                    c10533a1.f38443H = title;
                    boolean z12 = mediaEntity != null && mediaEntity.isExplicit();
                    c10533a1.m14991t();
                    c10533a1.f38449V = z12;
                    boolean zM15436g = C10746b.c.m15436g(mediaEntity);
                    c10533a1.m14991t();
                    c10533a1.f38448U = zM15436g;
                    if (mediaEntity != null) {
                        C8543t c8543t2 = C19876d.f64268a;
                        strM26341i = C19876d.a.m26341i(context, mediaEntity);
                    } else {
                        strM26341i = null;
                    }
                    c10533a1.m14991t();
                    c10533a1.f38444L = strM26341i;
                    String imageUrl = mediaEntity != null ? mediaEntity.getImageUrl() : null;
                    c10533a1.m14991t();
                    c10533a1.f38445M = imageUrl;
                    String artworkBGColor = mediaEntity != null ? mediaEntity.getArtworkBGColor() : null;
                    c10533a1.m14991t();
                    c10533a1.f38446Q = artworkBGColor;
                    c10533a1.m14991t();
                    c10533a1.f38447T = 100;
                    final MediaEntity mediaEntity2 = mediaEntity;
                    InterfaceC10411b0<C10533A1, AbstractC10432l.a> interfaceC10411b0 = new InterfaceC10411b0() { // from class: com.apple.android.music.profiles.Y
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // com.airbnb.epoxy.InterfaceC10411b0
                        public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i11) {
                            ViewDataBinding viewDataBinding = ((AbstractC10432l.a) obj).f38088a;
                            AbstractC22257We abstractC22257We = viewDataBinding instanceof AbstractC22257We ? (AbstractC22257We) viewDataBinding : null;
                            String str4 = str3;
                            MediaEntity mediaEntity3 = mediaEntity2;
                            if (abstractC22257We != null) {
                                View view = abstractC22257We.f31017d;
                                C19981l.m26524f(view, "getRoot(...)");
                                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                if (layoutParams == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                }
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                Context context2 = context;
                                marginLayoutParams.setMarginStart((int) C21972G0.m28612c(context2.getResources().getDimension(R.dimen.favorite_icon_width_16), context2));
                                view.setLayoutParams(marginLayoutParams);
                                if (str4 != null && mediaEntity3 != null) {
                                    c14030c.m17602g(str4, view, mediaEntity3, Integer.valueOf(i11), relationship4.getTitle(), 0);
                                }
                                SwipingPageHeaderActionButton swipingPageHeaderActionButton = abstractC22257We.f73167Y;
                                swipingPageHeaderActionButton.setMediaEntity(mediaEntity3);
                                swipingPageHeaderActionButton.setOnClickListener(new ViewOnClickListenerC1696x(profilePageViewController, 3));
                            }
                            if (str4 == null || mediaEntity3 == null) {
                                return;
                            }
                            this.onConfigureImpressions(str4, mediaEntity3);
                        }
                    };
                    final BaseProfileEpoxyController baseProfileEpoxyController2 = this;
                    c10533a1.m14991t();
                    c10533a1.f38450k = interfaceC10411b0;
                    C2456G c2456g = new C2456G(i10);
                    c10533a1.m14991t();
                    c10533a1.f38451l = c2456g;
                    InterfaceC10427i0<C10533A1, AbstractC10432l.a> interfaceC10427i0 = new InterfaceC10427i0() { // from class: com.apple.android.music.profiles.Z
                        @Override // com.airbnb.epoxy.InterfaceC10427i0
                        /* JADX INFO: renamed from: g */
                        public final void mo218g(AbstractC10469w abstractC10469w, Object obj, int i11) {
                            BaseProfileEpoxyController baseProfileEpoxyController3 = baseProfileEpoxyController2;
                            MediaEntity mediaEntity3 = mediaEntity2;
                            if (i11 != 4) {
                                if (mediaEntity3 != null) {
                                    baseProfileEpoxyController3.onLogItemDurationOnScreen(mediaEntity3);
                                }
                                baseProfileEpoxyController3.onRemoveFromCurrentlyVisibleIds(mediaEntity3 != null ? mediaEntity3.getId() : null);
                            } else {
                                String str4 = str3;
                                if (str4 != null && mediaEntity3 != null) {
                                    baseProfileEpoxyController3.onConfigureImpressions(str4, mediaEntity3);
                                }
                                baseProfileEpoxyController3.onAddToCurrentlyVisibleIds(mediaEntity3 != null ? mediaEntity3.getId() : null);
                            }
                        }
                    };
                    c10533a1.m14991t();
                    c10533a1.f38452x = interfaceC10427i0;
                    arrayList.add(c10533a1);
                    C10560F0 c10560f1 = new C10560F0();
                    c10560f1.m14988p(key2);
                    String next = relationship3.getNext();
                    boolean z13 = next == null || C1708A.m2860Q(next);
                    if (z13) {
                        spannableString = new SpannableString(relationship3.getTitle());
                    } else {
                        C8543t c8543t3 = C19876d.f64268a;
                        spannableString = C19876d.a.m26342j(context, relationship3.getTitle());
                    }
                    c10560f1.m14991t();
                    c10560f1.f38590y = spannableString;
                    Float fValueOf = Float.valueOf(context.getResources().getDimension(R.dimen.favorite_icon_width_16));
                    c10560f1.m14991t();
                    c10560f1.f38581M = fValueOf;
                    if (!z13) {
                        C14086e c14086e = new C14086e(profilePageViewController, relationship3, key2);
                        c10560f1.m14991t();
                        c10560f1.f38586W = new ViewOnClickListenerC10448q0(c14086e);
                    }
                    InterfaceC10427i0<C10560F0, AbstractC10432l.a> interfaceC10427i1 = new InterfaceC10427i0() { // from class: com.apple.android.music.profiles.a0
                        @Override // com.airbnb.epoxy.InterfaceC10427i0
                        /* JADX INFO: renamed from: g */
                        public final void mo218g(AbstractC10469w abstractC10469w, Object obj, int i11) {
                            BaseProfileEpoxyController baseProfileEpoxyController3 = baseProfileEpoxyController2;
                            String str4 = key2;
                            if (i11 == 4) {
                                baseProfileEpoxyController3.onConfigureHeaderImpressions(str4, relationship3, 0, null);
                                baseProfileEpoxyController3.onAddToCurrentlyVisibleIds(str4);
                            } else {
                                baseProfileEpoxyController3.onLogItemDurationOnScreenById(str4);
                                baseProfileEpoxyController3.onRemoveFromCurrentlyVisibleIds(str4);
                            }
                        }
                    };
                    c10560f1.m14991t();
                    c10560f1.f38589x = interfaceC10427i1;
                    arrayList.add(c10560f1);
                    int integer = context.getResources().getInteger(R.integer.profile_top_songs_group_row_count);
                    int integer2 = context.getResources().getInteger(R.integer.profile_top_songs_group_column_count);
                    ArrayList arrayList2 = new ArrayList();
                    MediaEntity[] entities3 = relationship3.getEntities();
                    if (entities3 != null) {
                        int length = entities3.length;
                        int i11 = 0;
                        int i12 = 0;
                        while (i11 < length) {
                            int i13 = length;
                            final MediaEntity mediaEntity3 = entities3[i11];
                            int i14 = i12 + 1;
                            C12357a.f44236a.getClass();
                            int iM16313i = C12357a.m16313i(mediaEntity3);
                            C14615s1 c14615s1 = new C14615s1();
                            ArrayList arrayList3 = arrayList2;
                            c14615s1.m14989q(key2, mediaEntity3.getId());
                            String title2 = mediaEntity3.getTitle();
                            c14615s1.m14991t();
                            c14615s1.f50066L = title2;
                            boolean zIsExplicit = mediaEntity3.isExplicit();
                            c14615s1.m14991t();
                            c14615s1.f50077b0 = zIsExplicit;
                            boolean zM15436g2 = C10746b.c.m15436g(mediaEntity3);
                            c14615s1.m14991t();
                            c14615s1.f50076a0 = zM15436g2;
                            C8543t c8543t4 = C19876d.f64268a;
                            String strM26343k = C19876d.a.m26343k(mediaEntity3);
                            c14615s1.m14991t();
                            c14615s1.f50068Q = strM26343k;
                            String imageUrl2 = mediaEntity3.getImageUrl();
                            c14615s1.m14991t();
                            c14615s1.f50081x = imageUrl2;
                            String artworkBGColor2 = mediaEntity3.getArtworkBGColor();
                            c14615s1.m14991t();
                            c14615s1.f50082y = artworkBGColor2;
                            c14615s1.m14991t();
                            c14615s1.f50074Y = true;
                            int contentType = mediaEntity3.getContentType();
                            c14615s1.m14991t();
                            c14615s1.f50069T = contentType;
                            c14615s1.m14991t();
                            c14615s1.f50071V = iM16313i;
                            Long persistentId = mediaEntity3.getPersistentId();
                            long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
                            c14615s1.m14991t();
                            c14615s1.f50073X = jLongValue;
                            float imageAspectRatio = mediaEntity3.getImageAspectRatio();
                            c14615s1.m14991t();
                            c14615s1.f50070U = imageAspectRatio;
                            Integer numValueOf = Integer.valueOf(i12 % integer);
                            c14615s1.m14991t();
                            c14615s1.f50067M = numValueOf;
                            int i15 = i11;
                            final Relationship relationship5 = relationship3;
                            MediaEntity[] mediaEntityArr = entities3;
                            final String str4 = key2;
                            InterfaceC10411b0<C14615s1, AbstractC10432l.a> interfaceC10411b1 = new InterfaceC10411b0() { // from class: com.apple.android.music.profiles.b0
                                @Override // com.airbnb.epoxy.InterfaceC10411b0
                                public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i16) {
                                    ViewDataBinding viewDataBinding = ((AbstractC10432l.a) obj).f38088a;
                                    AbstractC22744ye abstractC22744ye = viewDataBinding instanceof AbstractC22744ye ? (AbstractC22744ye) viewDataBinding : null;
                                    String str5 = str4;
                                    MediaEntity mediaEntity4 = mediaEntity3;
                                    if (abstractC22744ye != null) {
                                        View view = abstractC22744ye.f31017d;
                                        C19981l.m26524f(view, "getRoot(...)");
                                        c14030c.m17602g(str5, view, mediaEntity4, Integer.valueOf(i16), relationship5.getTitle(), 1);
                                        abstractC22744ye.f75686g0.setMediaEntity(mediaEntity4);
                                        abstractC22744ye.f75682c0.setOnClickListener(new ViewOnClickListenerC13196q(profilePageViewController, mediaEntity4, 1));
                                    }
                                    this.f48988a.onConfigureImpressions(str5, mediaEntity4);
                                }
                            };
                            baseProfileEpoxyController2 = this;
                            c14615s1.m14991t();
                            c14615s1.f50079k = interfaceC10411b1;
                            C14090g c14090g = new C14090g(baseProfileEpoxyController2, str4, mediaEntity3, 1);
                            c14615s1.m14991t();
                            c14615s1.f50080l = c14090g;
                            arrayList3.add(c14615s1);
                            entities3 = mediaEntityArr;
                            i12 = i14;
                            c14030c = c14030c;
                            relationship3 = relationship5;
                            i11 = i15 + 1;
                            arrayList2 = arrayList3;
                            key2 = str4;
                            length = i13;
                        }
                    }
                    ArrayList arrayList4 = arrayList2;
                    int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_peek);
                    C10150a c10150a = new C10150a();
                    c10150a.m14988p("latestReleaseAndTopSongsModels");
                    BitSet bitSet = c10150a.f37184k;
                    bitSet.set(10);
                    c10150a.m14991t();
                    c10150a.f37183W = arrayList4;
                    bitSet.set(3);
                    c10150a.m14991t();
                    c10150a.f37179Q = integer;
                    bitSet.set(5);
                    bitSet.clear(6);
                    c10150a.m14991t();
                    c10150a.f37180T = integer2;
                    c10150a.m14991t();
                    c10150a.f37178M = dimensionPixelSize;
                    c10150a.m14689K(new Carousel.C10380b(0, 0, 0, 0, 0));
                    arrayList.add(c10150a);
                    C14083c0 c14083c0 = new C14083c0(arrayList);
                    c14083c0.m14988p("latestReleaseAndTopSongsSection");
                    baseProfileEpoxyController2.add(c14083c0);
                }
            }
        }
        MediaEntity[] entities4 = relationship3.getEntities();
        if (entities4 != null) {
            if (entities4.length == 0) {
                if (key2.equals(SIMILAR_ARTISTS)) {
                    addAboutSection();
                    return;
                }
                return;
            }
            if (!showViewHeader(key)) {
                str = key2;
            } else if (key2.equals("playlists")) {
                addViewHeader(key2, relationship3, shelfIndex, this.ctx.getString(R.string.playlists));
                str = key2;
            } else {
                str = key2;
                addViewHeader$default(this, str, relationship, shelfIndex, null, 8, null);
            }
            relationship.getTitle();
            switch (str.hashCode()) {
                case -1865828127:
                    baseProfileEpoxyController = this;
                    if (str.equals("playlists")) {
                        baseProfileEpoxyController.addAbsolutePeekCarousel(key, relationship, baseProfileEpoxyController.standardSwooshItemCountOnScreen, 2, shelfIndex);
                    }
                    relationship.getTitle();
                    baseProfileEpoxyController.addAbsolutePeekCarousel(str, relationship, baseProfileEpoxyController.standardSwooshItemCountOnScreen, 1, shelfIndex);
                    break;
                case -1653939864:
                    baseProfileEpoxyController = this;
                    break;
                case -1503697309:
                    baseProfileEpoxyController = this;
                    break;
                case -1494907708:
                    baseProfileEpoxyController = this;
                    break;
                case -1313771642:
                    baseProfileEpoxyController = this;
                    if (str.equals(TOP_SONGS)) {
                        baseProfileEpoxyController.addAbsolutePeekCarousel(str, relationship, baseProfileEpoxyController.isAddMusicMode ? r4 : baseProfileEpoxyController.ctx.getResources().getInteger(R.integer.profile_top_songs_column_count), 4, shelfIndex);
                    }
                    relationship.getTitle();
                    baseProfileEpoxyController.addAbsolutePeekCarousel(str, relationship, baseProfileEpoxyController.standardSwooshItemCountOnScreen, 1, shelfIndex);
                    break;
                case -1252115376:
                    baseProfileEpoxyController = this;
                    break;
                case -621458748:
                    baseProfileEpoxyController = this;
                    if (str.equals(RL_TOP_RELEASES)) {
                        baseProfileEpoxyController.addAbsolutePeekCarousel(str, relationship, baseProfileEpoxyController.standardSwooshItemCountOnScreen, baseProfileEpoxyController.getCurrentData() instanceof RecordLabel ? baseProfileEpoxyController.ctx.getResources().getInteger(R.integer.profile_record_label_top_releases_rows) : r4, shelfIndex);
                    }
                    relationship.getTitle();
                    baseProfileEpoxyController.addAbsolutePeekCarousel(str, relationship, baseProfileEpoxyController.standardSwooshItemCountOnScreen, 1, shelfIndex);
                    break;
                case -218577166:
                    baseProfileEpoxyController = this;
                    if (str.equals(ALL_UPCOMING_CONCERTS)) {
                        relationship.getTitle();
                        float integer3 = baseProfileEpoxyController.ctx.getResources().getInteger(R.integer.profile_top_songs_column_count);
                        int i16 = baseProfileEpoxyController.ctx.getResources().getBoolean(R.bool.is_tablet) ? 4 : 5;
                        MediaEntity[] entities5 = relationship.getEntities();
                        baseProfileEpoxyController.addAbsolutePeekCarousel(str, baseProfileEpoxyController.getConcertItemsToDisplay(relationship), integer3, Math.min(i16, entities5 != null ? entities5.length : 0), shelfIndex);
                    }
                    relationship.getTitle();
                    baseProfileEpoxyController.addAbsolutePeekCarousel(str, relationship, baseProfileEpoxyController.standardSwooshItemCountOnScreen, 1, shelfIndex);
                    break;
                case 308521336:
                    baseProfileEpoxyController = this;
                    break;
                case 352733998:
                    baseProfileEpoxyController = this;
                    break;
                case 410890120:
                    baseProfileEpoxyController = this;
                    break;
                case 490624210:
                    baseProfileEpoxyController = this;
                    break;
                case 672642048:
                    baseProfileEpoxyController = this;
                    break;
                case 832546307:
                    baseProfileEpoxyController = this;
                    break;
                case 887466026:
                    if (!str.equals(SIMILAR_ARTISTS)) {
                        baseProfileEpoxyController = this;
                        relationship.getTitle();
                        baseProfileEpoxyController.addAbsolutePeekCarousel(str, relationship, baseProfileEpoxyController.standardSwooshItemCountOnScreen, 1, shelfIndex);
                    } else {
                        addAboutSection();
                        addViewHeader$default(this, str, relationship, shelfIndex, null, 8, null);
                        addAbsolutePeekCarousel(key, relationship, this.ctx.getResources().getInteger(R.integer.grid_c_column_count), 1, shelfIndex);
                    }
                    break;
                case 1310418917:
                    if (!str.equals(LIVE_ALBUMS)) {
                        baseProfileEpoxyController = this;
                        relationship.getTitle();
                        baseProfileEpoxyController.addAbsolutePeekCarousel(str, relationship, baseProfileEpoxyController.standardSwooshItemCountOnScreen, 1, shelfIndex);
                    }
                    baseProfileEpoxyController = this;
                    baseProfileEpoxyController.addAbsolutePeekCarousel(str, relationship, baseProfileEpoxyController.standardSwooshItemCountOnScreen, 1, shelfIndex);
                    break;
                case 1353476322:
                    if (!str.equals(FULL_ALBUMS)) {
                        baseProfileEpoxyController = this;
                        relationship.getTitle();
                        baseProfileEpoxyController.addAbsolutePeekCarousel(str, relationship, baseProfileEpoxyController.standardSwooshItemCountOnScreen, 1, shelfIndex);
                    }
                    baseProfileEpoxyController = this;
                    baseProfileEpoxyController.addAbsolutePeekCarousel(str, relationship, baseProfileEpoxyController.standardSwooshItemCountOnScreen, 1, shelfIndex);
                    break;
                case 1401299905:
                    if (!str.equals(LATEST_RELEASE)) {
                        baseProfileEpoxyController = this;
                        relationship.getTitle();
                        baseProfileEpoxyController.addAbsolutePeekCarousel(str, relationship, baseProfileEpoxyController.standardSwooshItemCountOnScreen, 1, shelfIndex);
                    } else {
                        baseProfileEpoxyController = this;
                        int integer4 = baseProfileEpoxyController.getCurrentData() instanceof RecordLabel ? baseProfileEpoxyController.ctx.getResources().getInteger(R.integer.profile_record_label_latest_releases_rows) : 1;
                        if (!z11 || z10) {
                            Resources resources = baseProfileEpoxyController.ctx.getResources();
                            ThreadLocal<TypedValue> threadLocal = C20565g.f66708a;
                            f10 = resources.getFloat(R.dimen.large_list_d2_column);
                        } else {
                            Resources resources2 = baseProfileEpoxyController.ctx.getResources();
                            ThreadLocal<TypedValue> threadLocal2 = C20565g.f66708a;
                            f10 = resources2.getFloat(R.dimen.grid_e7_featured_release_column_count);
                        }
                        baseProfileEpoxyController.addAbsolutePeekCarousel(str, relationship, f10, integer4, shelfIndex);
                    }
                    break;
                case 1814380409:
                    if (!str.equals(MORE_TO_SEE)) {
                        baseProfileEpoxyController = this;
                        relationship.getTitle();
                        baseProfileEpoxyController.addAbsolutePeekCarousel(str, relationship, baseProfileEpoxyController.standardSwooshItemCountOnScreen, 1, shelfIndex);
                    }
                    baseProfileEpoxyController = this;
                    baseProfileEpoxyController.addAbsolutePeekCarousel(str, relationship, baseProfileEpoxyController.standardSwooshItemCountOnScreen, 1, shelfIndex);
                    break;
                case 2041224706:
                    if (!str.equals(FEATURED_PLAYLISTS)) {
                        baseProfileEpoxyController = this;
                        relationship.getTitle();
                        baseProfileEpoxyController.addAbsolutePeekCarousel(str, relationship, baseProfileEpoxyController.standardSwooshItemCountOnScreen, 1, shelfIndex);
                    }
                    baseProfileEpoxyController = this;
                    baseProfileEpoxyController.addAbsolutePeekCarousel(str, relationship, baseProfileEpoxyController.standardSwooshItemCountOnScreen, 1, shelfIndex);
                    break;
                case 2094531883:
                    if (!str.equals(SINGLES)) {
                        baseProfileEpoxyController = this;
                        relationship.getTitle();
                        baseProfileEpoxyController.addAbsolutePeekCarousel(str, relationship, baseProfileEpoxyController.standardSwooshItemCountOnScreen, 1, shelfIndex);
                    }
                    baseProfileEpoxyController = this;
                    baseProfileEpoxyController.addAbsolutePeekCarousel(str, relationship, baseProfileEpoxyController.standardSwooshItemCountOnScreen, 1, shelfIndex);
                    break;
                default:
                    baseProfileEpoxyController = this;
                    relationship.getTitle();
                    baseProfileEpoxyController.addAbsolutePeekCarousel(str, relationship, baseProfileEpoxyController.standardSwooshItemCountOnScreen, 1, shelfIndex);
                    break;
            }
        }
    }

    public final void setAddMusicMode(boolean z10) {
        this.isAddMusicMode = z10;
        this.standardSwooshItemCountOnScreen = this.ctx.getResources().getInteger(z10 ? R.integer.playlist_flow_column_count : R.integer.grid_b_column_count);
    }

    public final void setCurrentData(MediaEntity mediaEntity) {
        C19981l.m26525g(mediaEntity, "<set-?>");
        this.currentData = mediaEntity;
    }

    public final void setEditSession(InterfaceC2854a interfaceC2854a) {
        this.editSession = interfaceC2854a;
    }

    public final void setFirstConcertShelfEpoxyIndex(int i10) {
        this.firstConcertShelfEpoxyIndex = i10;
    }

    public final void setImpressionLogger(C3932d metricImpressionLogger) {
        this.impressionLogger = metricImpressionLogger;
    }

    public final void setNumOfFragmentsToPop(int i10) {
        this.numOfFragmentsToPop = i10;
    }

    public final void setRecommendationId(String str) {
        this.recommendationId = str;
    }

    public final void setSelectedItemIds(Set<String> set) {
        C19981l.m26525g(set, "<set-?>");
        this.selectedItemIds = set;
    }

    public BaseProfileEpoxyController(Context ctx, InterfaceC2854a interfaceC2854a, int i10, InterfaceC14029b interfaceC14029b) {
        C19981l.m26525g(ctx, "ctx");
        this.ctx = ctx;
        this.editSession = interfaceC2854a;
        this.numOfFragmentsToPop = i10;
        this.controllerCallbacks = interfaceC14029b;
        int integer = ctx.getResources().getInteger(R.integer.number_of_column_wide_about_section);
        this.numberOfColumnWideForAboutSection = integer;
        int integer2 = ctx.getResources().getInteger(R.integer.grid_b_column_count);
        this.standardSwooshItemCountOnScreen = integer2;
        this.widthRatio = integer / integer2;
        DateFormat dateInstance = DateFormat.getDateInstance(1, ctx.getResources().getConfiguration().getLocales().get(0));
        C19981l.m26524f(dateInstance, "getDateInstance(...)");
        this.RELEASE_YEAR_FORMAT = dateInstance;
        this.profilePageViewController = C8535l.m11031b(new C0293P(this, 5));
        this.selectedItemIds = new LinkedHashSet();
        this.itemSpacing = ctx.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_item_spacing_gutter);
        this.peek = ctx.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_peek);
    }

    public void buildModels(MediaEntity data, boolean isAddMusicMode, Set<String> selectedItemIds) {
        C19981l.m26525g(data, "data");
        C19981l.m26525g(selectedItemIds, "selectedItemIds");
        setCurrentData(data);
        setAddMusicMode(isAddMusicMode);
        this.selectedItemIds = selectedItemIds;
    }

    public void addAboutSection() {
    }

    public void onTitleScrolled(int targetViewId, float percentage) {
    }
}
