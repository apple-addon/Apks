package com.apple.android.music.profiles;

import J3.C1358q;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.Typed3EpoxyController;
import com.airbnb.epoxy.q0;
import com.apple.android.music.A1;
import com.apple.android.music.C3250a0;
import com.apple.android.music.C3775m0;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.F0;
import com.apple.android.music.R;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.SwipingPageHeaderActionButton;
import com.apple.android.music.common.recyclerview.AbsolutePeekCarousel;
import com.apple.android.music.listennow.ViewOnClickListenerC3764n;
import com.apple.android.music.m1;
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
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.player.L0;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.room2.PathRoomFragment;
import com.apple.android.music.s1;
import com.apple.android.music.v1;
import com.apple.android.music.y1;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.text.DateFormat;
import java.text.Format;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.ArrayList;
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
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.C5267k;
import p338q8.AbstractC5837c4;
import p338q8.AbstractC5915ge;
import p338q8.AbstractC6147ua;
import p338q8.AbstractC6219ye;
import p338q8.Me;
import p338q8.Q7;
import p338q8.Se;
import p338q8.We;
import p338q8.Y1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b$\b\u0017\u0018\u0000 Ç\u00012\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00012\u00020\u0006:\u0004È\u0001É\u0001B/\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ3\u0010 \u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0004¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0014H\u0004¢\u0006\u0004\b\"\u0010\u001eJ\u001f\u0010$\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*H\u0014¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*H\u0014¢\u0006\u0004\b.\u0010-J\u0017\u00101\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u0004\u0018\u00010/¢\u0006\u0004\b3\u00104J\u001f\u00108\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u000b2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u0019\u0010;\u001a\u00020\u00032\b\u0010:\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b;\u0010<J1\u0010=\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b=\u0010!J\u0019\u0010>\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010A\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0002H\u0016¢\u0006\u0004\bA\u0010BJ\u0019\u0010C\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bC\u0010?J\u0017\u0010D\u001a\u00020\u00142\u0006\u0010:\u001a\u00020\u0002H\u0016¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bF\u0010?J\u0017\u0010G\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bG\u0010HJA\u0010L\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\u000b2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\bN\u0010OJ\u001f\u0010Q\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u0018H\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\u00032\u0006\u0010P\u001a\u00020\u0018H\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u000bH\u0002¢\u0006\u0004\bU\u0010VJ3\u0010W\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\bW\u0010!J\u001f\u0010[\u001a\u00020\u00142\u0006\u0010Y\u001a\u00020X2\u0006\u0010Z\u001a\u00020\u0005H\u0002¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020\u00142\u0006\u0010]\u001a\u00020XH\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020\u00142\u0006\u0010]\u001a\u00020XH\u0002¢\u0006\u0004\b`\u0010_J\u0017\u0010a\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u0005H\u0002¢\u0006\u0004\ba\u0010bJ9\u0010f\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u00052\u0006\u0010c\u001a\u00020\u00182\u0006\u0010d\u001a\u0002062\b\b\u0002\u0010e\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bf\u0010gJ\u001f\u0010i\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010h\u001a\u00020\u000bH\u0002¢\u0006\u0004\bi\u0010jJI\u0010l\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\u0006\u0010k\u001a\u00020\u000b2\u0006\u0010e\u001a\u00020\u000b2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bl\u0010mJC\u0010n\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\b\b\u0002\u0010e\u001a\u00020\u000b2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bn\u0010MJ\u001b\u0010q\u001a\u0004\u0018\u00010\u00052\b\u0010p\u001a\u0004\u0018\u00010oH\u0002¢\u0006\u0004\bq\u0010rJ7\u0010s\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\b\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bs\u0010tJ7\u0010u\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\b\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bu\u0010tJ7\u0010v\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\b\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bv\u0010tJ7\u0010w\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00022\b\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bw\u0010tJ\u001f\u0010x\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0002H\u0002¢\u0006\u0004\bx\u0010BJA\u0010{\u001a\u00020\u00142\u0006\u0010y\u001a\u00020\u00052\u0006\u0010Y\u001a\u00020X2\u0006\u0010:\u001a\u00020\u00022\u0006\u0010z\u001a\u00020\u000b2\b\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b{\u0010|J \u0010\u007f\u001a\u00020\u00142\u0006\u0010}\u001a\u00020\u00022\u0006\u0010~\u001a\u00020\u0003H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0019\u0010\u0081\u0001\u001a\u00020\u00032\u0006\u0010}\u001a\u00020\u0002H\u0002¢\u0006\u0005\b\u0081\u0001\u0010<J,\u0010\u0084\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0005\u0012\u00030\u0083\u0001\u0018\u00010\u0082\u00012\b\u0010J\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0015\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J4\u0010\u0089\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u00010\u0082\u00012\b\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010z\u001a\u00020\u000bH\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001d\u0010\b\u001a\u00020\u00078\u0004X\u0084\u0004¢\u0006\u000f\n\u0005\b\b\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R)\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\n\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R&\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\f\u0010\u0093\u0001\u001a\u0005\b\u0094\u0001\u0010V\"\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001f\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0004X\u0084\u0004¢\u0006\u000f\n\u0005\b\u000e\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0017\u0010\u009a\u0001\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0093\u0001R\u0019\u0010\u009b\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0093\u0001R\u001f\u0010\u009c\u0001\u001a\u0002068\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001b\u0010 \u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001b\u0010¢\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001b\u0010¤\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0018\u0010§\u0001\u001a\u00030¦\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R \u0010\u00ad\u0001\u001a\u00020'8DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001R(\u0010®\u0001\u001a\u00020\u00028\u0004@\u0004X\u0084.¢\u0006\u0017\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001\"\u0005\b²\u0001\u0010ER/\u0010\u0012\u001a\u00020\u00032\u0007\u0010³\u0001\u001a\u00020\u00038\u0004@DX\u0084\u000e¢\u0006\u0016\n\u0005\b\u0012\u0010´\u0001\u001a\u0005\b\u0012\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R-\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\b\u0013\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R*\u0010½\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b½\u0001\u0010£\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0005\bÀ\u0001\u0010?R\u0017\u0010Á\u0001\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0001\u0010\u0093\u0001R\u0017\u0010Â\u0001\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010\u0093\u0001R(\u0010Ã\u0001\u001a\u00020\u000b8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bÃ\u0001\u0010\u0093\u0001\u001a\u0005\bÄ\u0001\u0010V\"\u0006\bÅ\u0001\u0010\u0096\u0001R\u0019\u0010Æ\u0001\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010´\u0001¨\u0006Ê\u0001"}, d2 = {"Lcom/apple/android/music/profiles/BaseProfileEpoxyController;", "Lcom/airbnb/epoxy/Typed3EpoxyController;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "", "", "Lcom/apple/android/music/profiles/X;", "Landroid/content/Context;", "ctx", "LJ9/a;", "editSession", "", "numOfFragmentsToPop", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;", "controllerCallbacks", "<init>", "(Landroid/content/Context;LJ9/a;ILcom/apple/android/music/profiles/BaseProfileEpoxyController$b;)V", "data", "isAddMusicMode", "selectedItemIds", "", "buildModels", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLjava/util/Set;)V", "key", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationship", "shelfIndex", "populateViews", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;I)V", "addAboutSection", "()V", "titleToOverride", "configureHeaderImpressions", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;)V", "configureAboutImpression", "id", "onOptionSelectedToolbar", "(ILcom/apple/android/music/mediaapi/models/MediaEntity;)V", "context", "Lcom/apple/android/music/common/t0;", "getViewController", "(Landroid/content/Context;)Lcom/apple/android/music/common/t0;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "LN8/d;", "metricImpressionLogger", "setImpressionLogger", "(LN8/d;)V", "getImpressionLogger", "()LN8/d;", "targetViewId", "", "percentage", "onTitleScrolled", "(IF)V", "entity", "isActionbarOverlay", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "onConfigureHeaderImpressions", "onLogItemDurationOnScreenById", "(Ljava/lang/String;)V", "relationshipKey", "onConfigureImpressions", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "onAddToCurrentlyVisibleIds", "onLogItemDurationOnScreen", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "onRemoveFromCurrentlyVisibleIds", "getConcertItemsToDisplay", "(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "itemIndex", "relationshipTitle", "Lcom/airbnb/epoxy/w;", "addConcertModel", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)Lcom/airbnb/epoxy/w;", "showViewHeader", "(Ljava/lang/String;)Z", "relationships", "isChevronVisible", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z", "hasMoreConcertsThanDisplayLimit", "(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z", "getMaxConcertDisplayCount", "()I", "addViewHeader", "Landroid/view/View;", "view", "roomUrl", "onConcertHeaderClicked", "(Landroid/view/View;Ljava/lang/String;)V", "v", "adjustForSimilarArtistHeader", "(Landroid/view/View;)V", "undoSimilarArtistHeaderAdjustments", "bottomPadding", "(Ljava/lang/String;)I", "relationshipValue", "numViewsToShowOnScreen", "numRows", "addAbsolutePeekCarousel", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;FII)V", "endSpacing", "getPeek", "(Ljava/lang/String;I)I", "index", "addSwipingChartItemA2", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;IILjava/lang/String;I)Lcom/airbnb/epoxy/w;", "addLargeListD3BindingModel", "", "durationInMilliseconds", "getVideoDuration", "(Ljava/lang/Long;)Ljava/lang/String;", "addStackedGridFVideoBindingModel", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;I)Lcom/airbnb/epoxy/w;", "addSwipingGridACatalogOnlyModel", "addSwipingGridBBindingModel", "addFeatureBindingModel", "configureImpressions", "relationShipKey", "position", "setOnClickListeners", "(Ljava/lang/String;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V", LookupType.ITEM, "isAdded", "addItemToEditSession", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V", "isItemInEditSession", "", "", "getActionDetails", "(Ljava/lang/String;)Ljava/util/Map;", "LZ6/f;", "getTopSongsDataSource", "()LZ6/f;", "getParentLocationMetrics", "(Ljava/lang/String;I)Ljava/util/Map;", "Landroid/content/Context;", "getCtx", "()Landroid/content/Context;", "LJ9/a;", "getEditSession", "()LJ9/a;", "setEditSession", "(LJ9/a;)V", "I", "getNumOfFragmentsToPop", "setNumOfFragmentsToPop", "(I)V", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;", "getControllerCallbacks", "()Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;", "numberOfColumnWideForAboutSection", "standardSwooshItemCountOnScreen", "widthRatio", "F", "getWidthRatio", "()F", "latestReleaseRelationship", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "latestReleaseKey", "Ljava/lang/String;", "impressionLogger", "LN8/d;", "Ljava/text/Format;", "RELEASE_YEAR_FORMAT", "Ljava/text/Format;", "profilePageViewController$delegate", "Lai/k;", "getProfilePageViewController", "()Lcom/apple/android/music/common/t0;", "profilePageViewController", "currentData", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getCurrentData", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setCurrentData", "value", "Z", "()Z", "setAddMusicMode", "(Z)V", "Ljava/util/Set;", "getSelectedItemIds", "()Ljava/util/Set;", "setSelectedItemIds", "(Ljava/util/Set;)V", "recommendationId", "getRecommendationId", "()Ljava/lang/String;", "setRecommendationId", "itemSpacing", "peek", "firstConcertShelfEpoxyIndex", "getFirstConcertShelfEpoxyIndex", "setFirstConcertShelfEpoxyIndex", "firstConcertShelfIsReached", "Companion", "b", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BaseProfileEpoxyController extends Typed3EpoxyController<MediaEntity, Boolean, Set<String>> implements X {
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
    private final b controllerCallbacks;
    private final Context ctx;
    protected MediaEntity currentData;
    private J9.a editSession;
    private int firstConcertShelfEpoxyIndex;
    private boolean firstConcertShelfIsReached;
    private N8.d impressionLogger;
    private boolean isAddMusicMode;
    private final int itemSpacing;
    private String latestReleaseKey;
    private Relationship latestReleaseRelationship;
    private int numOfFragmentsToPop;
    private final int numberOfColumnWideForAboutSection;
    private final int peek;

    /* JADX INFO: renamed from: profilePageViewController$delegate, reason: from kotlin metadata */
    private final p020ai.k profilePageViewController;
    private String recommendationId;
    private Set<String> selectedItemIds;
    private int standardSwooshItemCountOnScreen;
    private final float widthRatio;

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void A(int i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c extends C5267k implements p308oi.t<String, View, MediaEntity, Integer, String, Integer, Unit> {
        public final Object g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            String p8 = (String) obj;
            View p10 = (View) obj2;
            MediaEntity p11 = (MediaEntity) obj3;
            int iIntValue = ((Number) obj6).intValue();
            kotlin.jvm.internal.l.g(p8, "p0");
            kotlin.jvm.internal.l.g(p10, "p1");
            kotlin.jvm.internal.l.g(p11, "p2");
            ((BaseProfileEpoxyController) this.receiver).setOnClickListeners(p8, p10, p11, ((Number) obj4).intValue(), (String) obj5, iIntValue);
            return Unit.f62964a;
        }
    }

    public /* synthetic */ BaseProfileEpoxyController(Context context, J9.a aVar, int i10, b bVar, int i11, C5263g c5263g) {
        this(context, (i11 & 2) != 0 ? null : aVar, (i11 & 4) != 0 ? 0 : i10, bVar);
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
        To view partially-correct add '--show-bad-code' argument
    */
    private final void addAbsolutePeekCarousel(java.lang.String r21, com.apple.android.music.mediaapi.models.internals.Relationship r22, float r23, int r24, int r25) {
        /*
            Method dump skipped, instruction units count: 750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.profiles.BaseProfileEpoxyController.addAbsolutePeekCarousel(java.lang.String, com.apple.android.music.mediaapi.models.internals.Relationship, float, int, int):void");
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
    public static final void addAbsolutePeekCarousel$lambda$19$lambda$18$lambda$15(String str, BaseProfileEpoxyController baseProfileEpoxyController, p054c8.a aVar, AbsolutePeekCarousel absolutePeekCarousel, int i10) {
        if (kotlin.jvm.internal.l.c(str, SIMILAR_ARTISTS)) {
            absolutePeekCarousel.setBackgroundColor(baseProfileEpoxyController.ctx.getColor(R.color.secondary_background_color));
        }
    }

    private final AbstractC3245w<?> addConcertModel(String relationshipKey, MediaEntity entity, int itemIndex, String relationshipTitle, int shelfIndex) {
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
        com.apple.android.music.N n10 = new com.apple.android.music.N();
        n10.q(relationshipKey, entity.getId());
        n10.t();
        n10.f38106x = city;
        Context context = this.ctx;
        kotlin.jvm.internal.l.g(context, "context");
        Concert concert3 = entity instanceof Concert ? (Concert) entity : null;
        if (concert3 != null && (venue = concert3.getVenue()) != null) {
            title = venue.getTitle();
        }
        String strB = com.apple.android.music.collection.mediaapi.controller.b.c.b(context, entity, true);
        StringBuilder sb2 = new StringBuilder();
        if (title != null && !Gj.A.Q(title)) {
            sb2.append(title);
        }
        if (strB != null && !Gj.A.Q(strB)) {
            if (sb2.length() > 0) {
                sb2.append(" • ");
            }
            sb2.append(strB);
        }
        String string = sb2.toString();
        n10.t();
        n10.f38107y = string;
        n10.t();
        n10.f38102H = displayName;
        n10.t();
        n10.f38103L = str;
        Integer numValueOf = Integer.valueOf(itemIndex);
        n10.t();
        n10.f38104M = numValueOf;
        C4031x c4031x = new C4031x(this, relationshipKey, entity, relationshipTitle, shelfIndex);
        n10.t();
        n10.f38105k = c4031x;
        C4032y c4032y = new C4032y(entity, this, relationshipKey);
        n10.t();
        n10.l = c4032y;
        return n10;
    }

    public static /* synthetic */ AbstractC3245w addConcertModel$default(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, int i10, String str2, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addConcertModel");
        }
        if ((i12 & 8) != 0) {
            str2 = null;
        }
        return baseProfileEpoxyController.addConcertModel(str, mediaEntity, i10, str2, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addConcertModel$lambda$4(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, String str2, int i10, com.apple.android.music.N n10, AbstractC3235l.a aVar, int i11) {
        BaseProfileEpoxyController baseProfileEpoxyController2;
        String str3;
        MediaEntity mediaEntity2;
        ViewDataBinding viewDataBinding = aVar.f37500a;
        Y1 y10 = viewDataBinding instanceof Y1 ? (Y1) viewDataBinding : null;
        if (y10 != null) {
            View view = y10.f30564d;
            kotlin.jvm.internal.l.f(view, "getRoot(...)");
            baseProfileEpoxyController2 = baseProfileEpoxyController;
            str3 = str;
            mediaEntity2 = mediaEntity;
            baseProfileEpoxyController2.setOnClickListeners(str3, view, mediaEntity2, i11, str2, i10);
            y10.f71603a0.setOnClickListener(new ViewOnClickListenerC3764n(mediaEntity2, baseProfileEpoxyController2, i11));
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
        C3492t0 profilePageViewController = baseProfileEpoxyController.getProfilePageViewController();
        kotlin.jvm.internal.l.d(view);
        profilePageViewController.q(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addConcertModel$lambda$5(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, com.apple.android.music.N n10, AbstractC3235l.a aVar, int i10) {
        if (i10 == 4) {
            baseProfileEpoxyController.configureImpressions(str, mediaEntity);
            N8.d dVar = baseProfileEpoxyController.impressionLogger;
            if (dVar != null) {
                dVar.b(mediaEntity.getId());
                return;
            }
            return;
        }
        N8.d dVar2 = baseProfileEpoxyController.impressionLogger;
        if (dVar2 != null) {
            dVar2.i(mediaEntity, null);
        }
        N8.d dVar3 = baseProfileEpoxyController.impressionLogger;
        if (dVar3 != null) {
            dVar3.l(mediaEntity.getId());
        }
    }

    private final AbstractC3245w<?> addFeatureBindingModel(String relationshipKey, MediaEntity entity, String relationshipTitle, int shelfIndex) {
        EditorialNotes editorialNotes;
        p020ai.t tVar = p223ka.d.f62653a;
        String strK = ka.d.a.k(entity);
        Attributes attributes = entity.getAttributes();
        String str = (attributes == null || (editorialNotes = attributes.getEditorialNotes()) == null) ? null : editorialNotes.getShort();
        boolean zC = kotlin.jvm.internal.l.c(relationshipKey, FEATURED_ALBUMS);
        entity.getTitle();
        entity.isFavorite();
        C3250a0 c3250a0 = new C3250a0();
        c3250a0.q(relationshipKey, entity.getId());
        String title = entity.getTitle();
        c3250a0.t();
        c3250a0.f38288x = title;
        boolean zIsExplicit = entity.isExplicit();
        c3250a0.t();
        c3250a0.f38286U = zIsExplicit;
        boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(entity);
        c3250a0.t();
        c3250a0.f38285T = zG;
        String str2 = zC ? null : strK;
        c3250a0.t();
        c3250a0.f38289y = str2;
        if (!zC || (str != null && str.length() != 0)) {
            strK = str;
        }
        c3250a0.t();
        c3250a0.f38281H = strK;
        String imageUrl = entity.getImageUrl();
        c3250a0.t();
        c3250a0.f38283M = imageUrl;
        Integer numValueOf = Integer.valueOf(entity.getContentType());
        c3250a0.t();
        c3250a0.f38282L = numValueOf;
        float imageAspectRatio = entity.getImageAspectRatio();
        c3250a0.t();
        c3250a0.f38284Q = imageAspectRatio;
        C4033z c4033z = new C4033z(this, relationshipKey, entity, relationshipTitle, shelfIndex);
        c3250a0.t();
        c3250a0.f38287k = c4033z;
        C4013e c4013e = new C4013e(this, relationshipKey, entity);
        c3250a0.t();
        c3250a0.l = c4013e;
        return c3250a0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addFeatureBindingModel$lambda$45(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, String str2, int i10, C3250a0 c3250a0, AbstractC3235l.a aVar, int i11) {
        BaseProfileEpoxyController baseProfileEpoxyController2;
        String str3;
        MediaEntity mediaEntity2;
        ViewDataBinding viewDataBinding = aVar.f37500a;
        AbstractC5837c4 abstractC5837c4 = viewDataBinding instanceof AbstractC5837c4 ? (AbstractC5837c4) viewDataBinding : null;
        if (abstractC5837c4 != null) {
            View view = abstractC5837c4.f30564d;
            kotlin.jvm.internal.l.f(view, "getRoot(...)");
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
    public static final void addFeatureBindingModel$lambda$46(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, C3250a0 c3250a0, AbstractC3235l.a aVar, int i10) {
        if (i10 == 4) {
            baseProfileEpoxyController.configureImpressions(str, mediaEntity);
            N8.d dVar = baseProfileEpoxyController.impressionLogger;
            if (dVar != null) {
                dVar.b(mediaEntity.getId());
                return;
            }
            return;
        }
        N8.d dVar2 = baseProfileEpoxyController.impressionLogger;
        if (dVar2 != null) {
            dVar2.i(mediaEntity, null);
        }
        N8.d dVar3 = baseProfileEpoxyController.impressionLogger;
        if (dVar3 != null) {
            dVar3.l(mediaEntity.getId());
        }
    }

    private final void addItemToEditSession(MediaEntity item, boolean isAdded) {
        if (!isAdded) {
            J9.a aVar = this.editSession;
            if (aVar != null) {
                aVar.n(item, null);
            }
            Set<String> set = this.selectedItemIds;
            kotlin.jvm.internal.J.a(set).remove(item.getId());
            return;
        }
        J9.a aVar2 = this.editSession;
        if (aVar2 != null) {
            J9.a.e(aVar2, item, null, 0, 14);
        }
        String id2 = item.getId();
        if (id2 != null) {
            this.selectedItemIds.add(id2);
        }
    }

    private final AbstractC3245w<?> addLargeListD3BindingModel(final String relationshipKey, final MediaEntity entity, int numRows, final String relationshipTitle, final int shelfIndex) {
        Date releaseDate;
        if (getCurrentData() instanceof Artist) {
            p020ai.t tVar = p223ka.d.f62653a;
            String strE = ka.d.a.e(this.ctx, entity);
            if (strE == null) {
                strE = relationshipTitle;
            }
            A1 a10 = new A1();
            a10.q(relationshipKey, entity.getId());
            a10.t();
            a10.f37856y = strE;
            String title = entity.getTitle();
            a10.t();
            a10.f37847H = title;
            boolean zIsExplicit = entity.isExplicit();
            a10.t();
            a10.f37853V = zIsExplicit;
            boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(entity);
            a10.t();
            a10.f37852U = zG;
            String strI = ka.d.a.i(this.ctx, entity);
            a10.t();
            a10.f37848L = strI;
            String imageUrl = entity.getImageUrl();
            a10.t();
            a10.f37849M = imageUrl;
            String artworkBGColor = entity.getArtworkBGColor();
            a10.t();
            a10.f37850Q = artworkBGColor;
            a10.t();
            a10.f37851T = 100;
            com.airbnb.epoxy.b0<A1, AbstractC3235l.a> b0Var = new com.airbnb.epoxy.b0() { // from class: com.apple.android.music.profiles.h
                @Override // com.airbnb.epoxy.b0
                public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
                    BaseProfileEpoxyController baseProfileEpoxyController = this.f47744a;
                    MediaEntity mediaEntity = entity;
                    String str = relationshipTitle;
                    int i11 = shelfIndex;
                    BaseProfileEpoxyController.addLargeListD3BindingModel$lambda$28(baseProfileEpoxyController, relationshipKey, mediaEntity, str, i11, (A1) abstractC3245w, (AbstractC3235l.a) obj, i10);
                }
            };
            a10.t();
            a10.f37854k = b0Var;
            com.airbnb.epoxy.i0<A1, AbstractC3235l.a> i0Var = new com.airbnb.epoxy.i0() { // from class: com.apple.android.music.profiles.i
                @Override // com.airbnb.epoxy.i0
                public final void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
                    BaseProfileEpoxyController baseProfileEpoxyController = this;
                    MediaEntity mediaEntity = entity;
                    BaseProfileEpoxyController.addLargeListD3BindingModel$lambda$29(baseProfileEpoxyController, relationshipKey, mediaEntity, (A1) abstractC3245w, (AbstractC3235l.a) obj, i10);
                }
            };
            a10.t();
            a10.f37855x = i0Var;
            return a10;
        }
        C3775m0 c3775m0 = new C3775m0();
        c3775m0.q(relationshipKey, entity.getId());
        String title2 = entity.getTitle();
        c3775m0.t();
        c3775m0.f45332L = title2;
        boolean zIsExplicit2 = entity.isExplicit();
        c3775m0.t();
        c3775m0.f45336U = zIsExplicit2;
        boolean zG2 = com.apple.android.music.collection.mediaapi.controller.b.c.g(entity);
        c3775m0.t();
        c3775m0.f45337V = zG2;
        Attributes attributes = entity.getAttributes();
        String str = (attributes == null || (releaseDate = attributes.getReleaseDate()) == null) ? null : this.RELEASE_YEAR_FORMAT.format(releaseDate);
        c3775m0.t();
        c3775m0.f45331H = str;
        String subtitle = entity.getSubtitle();
        c3775m0.t();
        c3775m0.f45333M = subtitle;
        String imageUrl2 = entity.getImageUrl();
        c3775m0.t();
        c3775m0.f45339x = imageUrl2;
        String artworkBGColor2 = entity.getArtworkBGColor();
        c3775m0.t();
        c3775m0.f45340y = artworkBGColor2;
        Integer numValueOf = Integer.valueOf(entity.getContentType());
        c3775m0.t();
        c3775m0.f45334Q = numValueOf;
        float imageAspectRatio = entity.getImageAspectRatio();
        c3775m0.t();
        c3775m0.f45335T = imageAspectRatio;
        C4018j c4018j = new C4018j(numRows, shelfIndex, entity, this, relationshipKey, relationshipTitle);
        c3775m0.t();
        c3775m0.f45338k = c4018j;
        C4019k c4019k = new C4019k(entity, this, relationshipKey);
        c3775m0.t();
        c3775m0.l = c4019k;
        return c3775m0;
    }

    public static /* synthetic */ AbstractC3245w addLargeListD3BindingModel$default(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, int i10, String str2, int i11, int i12, Object obj) {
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
    public static final void addLargeListD3BindingModel$lambda$28(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, String str2, int i10, A1 a10, AbstractC3235l.a aVar, int i11) {
        BaseProfileEpoxyController baseProfileEpoxyController2;
        String str3;
        MediaEntity mediaEntity2;
        ViewDataBinding viewDataBinding = aVar.f37500a;
        We we2 = viewDataBinding instanceof We ? (We) viewDataBinding : null;
        if (we2 != null) {
            View view = we2.f30564d;
            kotlin.jvm.internal.l.f(view, "getRoot(...)");
            baseProfileEpoxyController2 = baseProfileEpoxyController;
            str3 = str;
            mediaEntity2 = mediaEntity;
            baseProfileEpoxyController2.setOnClickListeners(str3, view, mediaEntity2, i11, str2, i10);
            boolean z10 = baseProfileEpoxyController2.isAddMusicMode;
            SwipingPageHeaderActionButton swipingPageHeaderActionButton = we2.f71459Y;
            if (z10) {
                swipingPageHeaderActionButton.setVisibility(8);
            } else {
                swipingPageHeaderActionButton.setVisibility(0);
                swipingPageHeaderActionButton.setMediaEntity(mediaEntity2);
                swipingPageHeaderActionButton.setOnClickListener(new D9.b(baseProfileEpoxyController2, 4));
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
        baseProfileEpoxyController.getProfilePageViewController().t(view, mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addLargeListD3BindingModel$lambda$29(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, A1 a10, AbstractC3235l.a aVar, int i10) {
        if (i10 == 4) {
            baseProfileEpoxyController.configureImpressions(str, mediaEntity);
            N8.d dVar = baseProfileEpoxyController.impressionLogger;
            if (dVar != null) {
                dVar.b(mediaEntity.getId());
                return;
            }
            return;
        }
        N8.d dVar2 = baseProfileEpoxyController.impressionLogger;
        if (dVar2 != null) {
            dVar2.i(mediaEntity, null);
        }
        N8.d dVar3 = baseProfileEpoxyController.impressionLogger;
        if (dVar3 != null) {
            dVar3.l(mediaEntity.getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addLargeListD3BindingModel$lambda$32(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, int i10, String str2, int i11, C3775m0 c3775m0, AbstractC3235l.a aVar, int i12) {
        BaseProfileEpoxyController baseProfileEpoxyController2;
        String str3;
        MediaEntity mediaEntity2;
        ViewDataBinding viewDataBinding = aVar.f37500a;
        Q7 q10 = viewDataBinding instanceof Q7 ? (Q7) viewDataBinding : null;
        if (q10 != null) {
            q10.f70894Z.setVisibility(i12 % i10 == 0 ? 8 : 0);
            View view = q10.f30564d;
            kotlin.jvm.internal.l.f(view, "getRoot(...)");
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
    public static final void addLargeListD3BindingModel$lambda$33(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, C3775m0 c3775m0, AbstractC3235l.a aVar, int i10) {
        if (i10 == 4) {
            baseProfileEpoxyController.configureImpressions(str, mediaEntity);
            N8.d dVar = baseProfileEpoxyController.impressionLogger;
            if (dVar != null) {
                dVar.b(mediaEntity.getId());
                return;
            }
            return;
        }
        N8.d dVar2 = baseProfileEpoxyController.impressionLogger;
        if (dVar2 != null) {
            dVar2.i(mediaEntity, null);
        }
        N8.d dVar3 = baseProfileEpoxyController.impressionLogger;
        if (dVar3 != null) {
            dVar3.l(mediaEntity.getId());
        }
    }

    private final AbstractC3245w<?> addStackedGridFVideoBindingModel(String relationshipKey, MediaEntity entity, String relationshipTitle, int shelfIndex) {
        Attributes attributes = entity.getAttributes();
        String videoDuration = getVideoDuration(attributes != null ? attributes.getDurationInMilliseconds() : null);
        entity.getTitle();
        entity.getId();
        m1 m1Var = new m1();
        m1Var.q(relationshipKey, entity.getId());
        String title = entity.getTitle();
        m1Var.t();
        m1Var.f45348y = title;
        boolean zIsExplicit = entity.isExplicit();
        m1Var.t();
        m1Var.f45344Q = zIsExplicit;
        boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(entity);
        m1Var.t();
        m1Var.f45345T = zG;
        m1Var.t();
        m1Var.f45341H = videoDuration;
        String imageUrl = entity.getImageUrl();
        m1Var.t();
        m1Var.f45342L = imageUrl;
        String artworkBGColor = entity.getArtworkBGColor();
        m1Var.t();
        m1Var.f45343M = artworkBGColor;
        float imageAspectRatio = entity.getImageAspectRatio();
        m1Var.t();
        m1Var.f45347x = imageAspectRatio;
        C4027t c4027t = new C4027t(this, relationshipKey, entity, relationshipTitle, shelfIndex);
        m1Var.t();
        m1Var.f45346k = c4027t;
        C4028u c4028u = new C4028u(entity, this, relationshipKey);
        m1Var.t();
        m1Var.l = c4028u;
        return m1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addStackedGridFVideoBindingModel$lambda$36(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, String str2, int i10, m1 m1Var, AbstractC3235l.a aVar, int i11) {
        BaseProfileEpoxyController baseProfileEpoxyController2;
        String str3;
        MediaEntity mediaEntity2;
        ViewDataBinding viewDataBinding = aVar.f37500a;
        AbstractC5915ge abstractC5915ge = viewDataBinding instanceof AbstractC5915ge ? (AbstractC5915ge) viewDataBinding : null;
        if (abstractC5915ge != null) {
            View view = abstractC5915ge.f30564d;
            kotlin.jvm.internal.l.f(view, "getRoot(...)");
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
    public static final void addStackedGridFVideoBindingModel$lambda$37(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, m1 m1Var, AbstractC3235l.a aVar, int i10) {
        if (i10 == 4) {
            baseProfileEpoxyController.configureImpressions(str, mediaEntity);
            N8.d dVar = baseProfileEpoxyController.impressionLogger;
            if (dVar != null) {
                dVar.b(mediaEntity.getId());
                return;
            }
            return;
        }
        N8.d dVar2 = baseProfileEpoxyController.impressionLogger;
        if (dVar2 != null) {
            dVar2.i(mediaEntity, null);
        }
        N8.d dVar3 = baseProfileEpoxyController.impressionLogger;
        if (dVar3 != null) {
            dVar3.l(mediaEntity.getId());
        }
    }

    private final AbstractC3245w<?> addSwipingChartItemA2(final String relationshipKey, final MediaEntity entity, int index, int numRows, final String relationshipTitle, final int shelfIndex) {
        entity.getTitle();
        entity.getPersistentId();
        LibraryAttributes libraryAttributes = entity.getLibraryAttributes();
        isItemInEditSession(entity);
        Objects.toString(libraryAttributes);
        com.apple.android.music.download.controller.a.f43025a.getClass();
        int i10 = com.apple.android.music.download.controller.a.i(entity);
        s1 s1Var = new s1();
        int i11 = 0;
        s1Var.q(relationshipKey, entity.getId());
        String title = entity.getTitle();
        s1Var.t();
        s1Var.f48704L = title;
        boolean zIsExplicit = entity.isExplicit();
        s1Var.t();
        s1Var.f48715b0 = zIsExplicit;
        boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(entity);
        s1Var.t();
        s1Var.f48714a0 = zG;
        p020ai.t tVar = p223ka.d.f62653a;
        String strK = ka.d.a.k(entity);
        s1Var.t();
        s1Var.f48706Q = strK;
        String imageUrl = entity.getImageUrl();
        s1Var.t();
        s1Var.f48718x = imageUrl;
        String artworkBGColor = entity.getArtworkBGColor();
        s1Var.t();
        s1Var.f48719y = artworkBGColor;
        s1Var.t();
        s1Var.f48712Y = true;
        int contentType = entity.getContentType();
        s1Var.t();
        s1Var.f48707T = contentType;
        Long persistentId = entity.getPersistentId();
        long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
        s1Var.t();
        s1Var.f48711X = jLongValue;
        s1Var.t();
        s1Var.f48709V = i10;
        boolean z10 = this.isAddMusicMode;
        s1Var.t();
        s1Var.f48713Z = z10;
        Boolean boolValueOf = Boolean.valueOf(isItemInEditSession(entity));
        s1Var.t();
        s1Var.f48710W = boolValueOf;
        float imageAspectRatio = entity.getImageAspectRatio();
        s1Var.t();
        s1Var.f48708U = imageAspectRatio;
        Integer numValueOf = Integer.valueOf(index % numRows);
        s1Var.t();
        s1Var.f48705M = numValueOf;
        com.airbnb.epoxy.b0<s1, AbstractC3235l.a> b0Var = new com.airbnb.epoxy.b0() { // from class: com.apple.android.music.profiles.f
            @Override // com.airbnb.epoxy.b0
            public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i12) {
                BaseProfileEpoxyController baseProfileEpoxyController = this.f47723a;
                MediaEntity mediaEntity = entity;
                String str = relationshipTitle;
                int i13 = shelfIndex;
                BaseProfileEpoxyController.addSwipingChartItemA2$lambda$23(baseProfileEpoxyController, relationshipKey, mediaEntity, str, i13, (s1) abstractC3245w, (AbstractC3235l.a) obj, i12);
            }
        };
        s1Var.t();
        s1Var.f48717k = b0Var;
        C4015g c4015g = new C4015g(this, relationshipKey, entity, i11);
        s1Var.t();
        s1Var.l = c4015g;
        return s1Var;
    }

    public static /* synthetic */ AbstractC3245w addSwipingChartItemA2$default(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, int i10, int i11, String str2, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSwipingChartItemA2");
        }
        if ((i13 & 16) != 0) {
            str2 = null;
        }
        return baseProfileEpoxyController.addSwipingChartItemA2(str, mediaEntity, i10, i11, str2, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSwipingChartItemA2$lambda$23(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, String str2, int i10, s1 s1Var, AbstractC3235l.a aVar, int i11) {
        final BaseProfileEpoxyController baseProfileEpoxyController2;
        String str3;
        final MediaEntity mediaEntity2;
        ViewDataBinding viewDataBinding = aVar.f37500a;
        AbstractC6219ye abstractC6219ye = viewDataBinding instanceof AbstractC6219ye ? (AbstractC6219ye) viewDataBinding : null;
        if (abstractC6219ye != null) {
            View view = abstractC6219ye.f30564d;
            kotlin.jvm.internal.l.f(view, "getRoot(...)");
            baseProfileEpoxyController2 = baseProfileEpoxyController;
            str3 = str;
            mediaEntity2 = mediaEntity;
            baseProfileEpoxyController2.setOnClickListeners(str3, view, mediaEntity2, i11, str2, i10);
            abstractC6219ye.f73978g0.setMediaEntity(mediaEntity2);
            abstractC6219ye.f73974c0.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.profiles.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BaseProfileEpoxyController.addSwipingChartItemA2$lambda$23$lambda$22$lambda$20(mediaEntity2, baseProfileEpoxyController2, view2);
                }
            });
            abstractC6219ye.f73975d0.setOnCheckedChangeListener(new C4021m(baseProfileEpoxyController2, mediaEntity2, 0));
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
        C3492t0 profilePageViewController = baseProfileEpoxyController.getProfilePageViewController();
        kotlin.jvm.internal.l.d(view);
        profilePageViewController.q(mediaEntity, view, 0, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSwipingChartItemA2$lambda$23$lambda$22$lambda$21(BaseProfileEpoxyController baseProfileEpoxyController, MediaEntity mediaEntity, CompoundButton view, boolean z10) {
        kotlin.jvm.internal.l.g(view, "view");
        baseProfileEpoxyController.addItemToEditSession(mediaEntity, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSwipingChartItemA2$lambda$24(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, s1 s1Var, AbstractC3235l.a aVar, int i10) {
        if (i10 == 4) {
            baseProfileEpoxyController.configureImpressions(str, mediaEntity);
            N8.d dVar = baseProfileEpoxyController.impressionLogger;
            if (dVar != null) {
                dVar.b(mediaEntity.getId());
                return;
            }
            return;
        }
        N8.d dVar2 = baseProfileEpoxyController.impressionLogger;
        if (dVar2 != null) {
            dVar2.i(mediaEntity, null);
        }
        N8.d dVar3 = baseProfileEpoxyController.impressionLogger;
        if (dVar3 != null) {
            dVar3.l(mediaEntity.getId());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    private final AbstractC3245w<?> addSwipingGridACatalogOnlyModel(final String relationshipKey, final MediaEntity entity, final String relationshipTitle, final int shelfIndex) {
        EditorialNotes editorialNotes;
        String subtitle = null;
        subtitle = null;
        switch (relationshipKey) {
            case "compilation-albums":
                p020ai.t tVar = p223ka.d.f62653a;
                Attributes attributes = entity.getAttributes();
                subtitle = ka.d.a.f(attributes != null ? attributes.getReleaseDate() : null);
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
                p020ai.t tVar2 = p223ka.d.f62653a;
                Attributes attributes3 = entity.getAttributes();
                subtitle = ka.d.a.f(attributes3 != null ? attributes3.getReleaseDate() : null);
                break;
            default:
                subtitle = entity.getSubtitle();
                break;
        }
        entity.getTitle();
        entity.getId();
        entity.isFavorite();
        v1 v1Var = new v1();
        v1Var.q(relationshipKey, entity.getId());
        String title = entity.getTitle();
        v1Var.t();
        v1Var.f51511Q = title;
        boolean zIsExplicit = entity.isExplicit();
        v1Var.t();
        v1Var.f51517Y = zIsExplicit;
        boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(entity);
        v1Var.t();
        v1Var.f51518Z = zG;
        v1Var.t();
        v1Var.f51512T = subtitle;
        String imageUrl = entity.getImageUrl();
        v1Var.t();
        v1Var.f51525y = imageUrl;
        String artworkBGColor = entity.getArtworkBGColor();
        v1Var.t();
        v1Var.f51508H = artworkBGColor;
        Integer numValueOf = Integer.valueOf(entity.getContentType());
        v1Var.t();
        v1Var.f51514V = numValueOf;
        EnumC3607i0 enumC3607i0 = entity.getContentType() == 6 ? EnumC3607i0.CIRCLE : EnumC3607i0.SQUARE;
        v1Var.t();
        v1Var.f51510M = enumC3607i0;
        float imageAspectRatio = entity.getImageAspectRatio();
        v1Var.t();
        v1Var.f51515W = imageAspectRatio;
        com.airbnb.epoxy.b0<v1, AbstractC3235l.a> b0Var = new com.airbnb.epoxy.b0() { // from class: com.apple.android.music.profiles.n
            @Override // com.airbnb.epoxy.b0
            public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
                BaseProfileEpoxyController.addSwipingGridACatalogOnlyModel$lambda$39(this.f47796a, relationshipKey, entity, relationshipTitle, shelfIndex, (v1) abstractC3245w, (AbstractC3235l.a) obj, i10);
            }
        };
        v1Var.t();
        v1Var.f51523k = b0Var;
        com.airbnb.epoxy.i0<v1, AbstractC3235l.a> i0Var = new com.airbnb.epoxy.i0() { // from class: com.apple.android.music.profiles.o
            @Override // com.airbnb.epoxy.i0
            public final void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
                BaseProfileEpoxyController.addSwipingGridACatalogOnlyModel$lambda$40(this, relationshipKey, entity, (v1) abstractC3245w, (AbstractC3235l.a) obj, i10);
            }
        };
        v1Var.t();
        v1Var.f51524x = i0Var;
        return v1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSwipingGridACatalogOnlyModel$lambda$39(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, String str2, int i10, v1 v1Var, AbstractC3235l.a aVar, int i11) {
        BaseProfileEpoxyController baseProfileEpoxyController2;
        String str3;
        MediaEntity mediaEntity2;
        ViewDataBinding viewDataBinding = aVar.f37500a;
        Me me2 = viewDataBinding instanceof Me ? (Me) viewDataBinding : null;
        if (me2 != null) {
            View view = me2.f30564d;
            kotlin.jvm.internal.l.f(view, "getRoot(...)");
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
    public static final void addSwipingGridACatalogOnlyModel$lambda$40(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, v1 v1Var, AbstractC3235l.a aVar, int i10) {
        if (i10 == 4) {
            baseProfileEpoxyController.configureImpressions(str, mediaEntity);
            N8.d dVar = baseProfileEpoxyController.impressionLogger;
            if (dVar != null) {
                dVar.b(mediaEntity.getId());
                return;
            }
            return;
        }
        N8.d dVar2 = baseProfileEpoxyController.impressionLogger;
        if (dVar2 != null) {
            dVar2.i(mediaEntity, null);
        }
        N8.d dVar3 = baseProfileEpoxyController.impressionLogger;
        if (dVar3 != null) {
            dVar3.l(mediaEntity.getId());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    private final AbstractC3245w<?> addSwipingGridBBindingModel(final String relationshipKey, final MediaEntity entity, final String relationshipTitle, final int shelfIndex) {
        EditorialNotes editorialNotes;
        String subtitle = null;
        subtitle = null;
        switch (relationshipKey) {
            case "compilation-albums":
                p020ai.t tVar = p223ka.d.f62653a;
                Attributes attributes = entity.getAttributes();
                subtitle = ka.d.a.f(attributes != null ? attributes.getReleaseDate() : null);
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
                p020ai.t tVar2 = p223ka.d.f62653a;
                Attributes attributes3 = entity.getAttributes();
                subtitle = ka.d.a.f(attributes3 != null ? attributes3.getReleaseDate() : null);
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
        y1 y1Var = new y1();
        y1Var.q(relationshipKey, entity.getId());
        String title = entity.getTitle();
        y1Var.t();
        y1Var.f51704Q = title;
        boolean zIsExplicit = entity.isExplicit();
        y1Var.t();
        y1Var.f51709X = zIsExplicit;
        boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(entity);
        y1Var.t();
        y1Var.f51710Y = zG;
        y1Var.t();
        y1Var.f51705T = subtitle;
        String imageUrl = entity.getImageUrl();
        y1Var.t();
        y1Var.f51715y = imageUrl;
        String artworkBGColor = entity.getArtworkBGColor();
        y1Var.t();
        y1Var.f51701H = artworkBGColor;
        Integer numValueOf = Integer.valueOf(entity.getContentType());
        y1Var.t();
        y1Var.f51707V = numValueOf;
        EnumC3607i0 enumC3607i0 = entity.getContentType() == 6 ? EnumC3607i0.CIRCLE : EnumC3607i0.SQUARE;
        y1Var.t();
        y1Var.f51703M = enumC3607i0;
        float imageAspectRatio = entity.getImageAspectRatio();
        y1Var.t();
        y1Var.f51708W = imageAspectRatio;
        com.airbnb.epoxy.b0<y1, AbstractC3235l.a> b0Var = new com.airbnb.epoxy.b0() { // from class: com.apple.android.music.profiles.p
            @Override // com.airbnb.epoxy.b0
            public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
                BaseProfileEpoxyController.addSwipingGridBBindingModel$lambda$42(this.f47823a, relationshipKey, entity, relationshipTitle, shelfIndex, (y1) abstractC3245w, (AbstractC3235l.a) obj, i10);
            }
        };
        y1Var.t();
        y1Var.f51713k = b0Var;
        com.airbnb.epoxy.i0<y1, AbstractC3235l.a> i0Var = new com.airbnb.epoxy.i0() { // from class: com.apple.android.music.profiles.q
            @Override // com.airbnb.epoxy.i0
            public final void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
                BaseProfileEpoxyController.addSwipingGridBBindingModel$lambda$43(this, relationshipKey, entity, (y1) abstractC3245w, (AbstractC3235l.a) obj, i10);
            }
        };
        y1Var.t();
        y1Var.f51714x = i0Var;
        return y1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSwipingGridBBindingModel$lambda$42(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, String str2, int i10, y1 y1Var, AbstractC3235l.a aVar, int i11) {
        BaseProfileEpoxyController baseProfileEpoxyController2;
        String str3;
        MediaEntity mediaEntity2;
        ViewDataBinding viewDataBinding = aVar.f37500a;
        Se se2 = viewDataBinding instanceof Se ? (Se) viewDataBinding : null;
        if (se2 != null) {
            View view = se2.f30564d;
            kotlin.jvm.internal.l.f(view, "getRoot(...)");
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
    public static final void addSwipingGridBBindingModel$lambda$43(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, y1 y1Var, AbstractC3235l.a aVar, int i10) {
        if (i10 == 4) {
            baseProfileEpoxyController.configureImpressions(str, mediaEntity);
            N8.d dVar = baseProfileEpoxyController.impressionLogger;
            if (dVar != null) {
                dVar.b(mediaEntity.getId());
                return;
            }
            return;
        }
        N8.d dVar2 = baseProfileEpoxyController.impressionLogger;
        if (dVar2 != null) {
            dVar2.i(mediaEntity, null);
        }
        N8.d dVar3 = baseProfileEpoxyController.impressionLogger;
        if (dVar3 != null) {
            dVar3.l(mediaEntity.getId());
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
        F0 f10 = new F0();
        f10.p(key);
        if (zIsChevronVisible) {
            p020ai.t tVar = p223ka.d.f62653a;
            spannableString = ka.d.a.j(this.ctx, title);
        } else {
            spannableString = new SpannableString(title);
        }
        f10.O(spannableString);
        f10.N(false);
        if (this.isAddMusicMode) {
            Float fValueOf = Float.valueOf(this.ctx.getResources().getDimension(R.dimen.playlist_item_margin_horizontal));
            f10.t();
            f10.f37976M = fValueOf;
        }
        com.airbnb.epoxy.e0 e0Var = zIsChevronVisible ? new com.airbnb.epoxy.e0() { // from class: com.apple.android.music.profiles.v
            @Override // com.airbnb.epoxy.e0
            public final void i(AbstractC3245w abstractC3245w, Object obj, View view, int i10) {
                BaseProfileEpoxyController baseProfileEpoxyController = this;
                Relationship relationship = relationships;
                BaseProfileEpoxyController.addViewHeader$lambda$13$lambda$7(key, baseProfileEpoxyController, relationship, (F0) abstractC3245w, (AbstractC3235l.a) obj, view, i10);
            }
        } : null;
        f10.t();
        if (e0Var == null) {
            f10.f37981W = null;
        } else {
            f10.f37981W = new q0(e0Var);
        }
        J4.M m10 = new J4.M(key, 2, this);
        f10.t();
        f10.f37982k = m10;
        J4.N n10 = new J4.N(key, this);
        f10.t();
        f10.l = n10;
        com.airbnb.epoxy.i0<F0, AbstractC3235l.a> i0Var = new com.airbnb.epoxy.i0() { // from class: com.apple.android.music.profiles.w
            @Override // com.airbnb.epoxy.i0
            public final void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
                BaseProfileEpoxyController baseProfileEpoxyController = this.f47853a;
                Relationship relationship = relationships;
                int i11 = shelfIndex;
                String str = titleToOverride;
                BaseProfileEpoxyController.addViewHeader$lambda$13$lambda$12(baseProfileEpoxyController, key, relationship, i11, str, (F0) abstractC3245w, (AbstractC3235l.a) obj, i10);
            }
        };
        f10.t();
        f10.f37983x = i0Var;
        add(f10);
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
    public static final void addViewHeader$lambda$13$lambda$11(String str, BaseProfileEpoxyController baseProfileEpoxyController, F0 f10, AbstractC3235l.a aVar) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        AbstractC6147ua abstractC6147ua = viewDataBinding instanceof AbstractC6147ua ? (AbstractC6147ua) viewDataBinding : null;
        if (abstractC6147ua == null || !kotlin.jvm.internal.l.c(str, SIMILAR_ARTISTS)) {
            return;
        }
        LinearLayout headerSectionLinked = abstractC6147ua.f73638X;
        kotlin.jvm.internal.l.f(headerSectionLinked, "headerSectionLinked");
        baseProfileEpoxyController.undoSimilarArtistHeaderAdjustments(headerSectionLinked);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addViewHeader$lambda$13$lambda$12(BaseProfileEpoxyController baseProfileEpoxyController, String str, Relationship relationship, int i10, String str2, F0 f10, AbstractC3235l.a aVar, int i11) {
        if (i11 == 4) {
            baseProfileEpoxyController.configureHeaderImpressions(str, relationship, i10, str2);
            N8.d dVar = baseProfileEpoxyController.impressionLogger;
            if (dVar != null) {
                dVar.b(str);
                return;
            }
            return;
        }
        N8.d dVar2 = baseProfileEpoxyController.impressionLogger;
        if (dVar2 != null) {
            dVar2.j(str);
        }
        N8.d dVar3 = baseProfileEpoxyController.impressionLogger;
        if (dVar3 != null) {
            dVar3.l(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addViewHeader$lambda$13$lambda$7(String str, BaseProfileEpoxyController baseProfileEpoxyController, Relationship relationship, F0 f10, AbstractC3235l.a aVar, View view, int i10) {
        Bundle bundle = new Bundle();
        if (!kotlin.jvm.internal.l.c(str, NEARBY_UPCOMING_CONCERTS) && !kotlin.jvm.internal.l.c(str, ALL_UPCOMING_CONCERTS)) {
            bundle.putBoolean("intent_key_is_from_top_songs", kotlin.jvm.internal.l.c(str, TOP_SONGS));
            C3492t0 profilePageViewController = baseProfileEpoxyController.getProfilePageViewController();
            kotlin.jvm.internal.l.d(view);
            profilePageViewController.B0(relationship, view, str, bundle);
            return;
        }
        String id2 = baseProfileEpoxyController.getCurrentData().getId();
        Bundle bundle2 = new Bundle();
        bundle2.putString("adamId", id2);
        kotlin.jvm.internal.l.d(view);
        M9.p.p(O4.Q.a(view), R.id.artist_concert_path_room, bundle2, null, null, 12);
        com.apple.android.music.metrics.b.K(baseProfileEpoxyController.ctx, null, "seeAll", baseProfileEpoxyController.getProfilePageViewController().L(0, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addViewHeader$lambda$13$lambda$9(String str, BaseProfileEpoxyController baseProfileEpoxyController, F0 f10, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        AbstractC6147ua abstractC6147ua = viewDataBinding instanceof AbstractC6147ua ? (AbstractC6147ua) viewDataBinding : null;
        if (abstractC6147ua == null || !kotlin.jvm.internal.l.c(str, SIMILAR_ARTISTS)) {
            return;
        }
        LinearLayout headerSectionLinked = abstractC6147ua.f73638X;
        kotlin.jvm.internal.l.f(headerSectionLinked, "headerSectionLinked");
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
        To view partially-correct add '--show-bad-code' argument
    */
    private final int bottomPadding(java.lang.String r3) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.profiles.BaseProfileEpoxyController.bottomPadding(java.lang.String):int");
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
        N8.c.b bVar = new N8.c.b();
        bVar.f13233a = entity.getId();
        bVar.f13234b = str;
        N8.c.C0128c c0128c = N8.c.Companion;
        int contentType = entity.getContentType();
        c0128c.getClass();
        bVar.f13235c = N8.c.C0128c.a(contentType);
        bVar.f13241i = entity.getKind();
        bVar.b(System.currentTimeMillis());
        bVar.f13240h = entity.getTitle();
        bVar.f13244m = false;
        bVar.l = false;
        N8.d dVar = this.impressionLogger;
        if (dVar != null) {
            dVar.h(bVar.a(), null);
        }
    }

    private final Map<String, Object> getActionDetails(String relationshipTitle) {
        if (relationshipTitle != null) {
            return F9.d.a("sectionName", relationshipTitle);
        }
        return null;
    }

    private final Relationship getConcertItemsToDisplay(Relationship relationship) {
        MediaEntity[] mediaEntityArr;
        Collection collectionL;
        int maxConcertDisplayCount = getMaxConcertDisplayCount();
        MediaEntity[] entities = relationship.getEntities();
        int iMin = Math.min(entities != null ? entities.length : 0, maxConcertDisplayCount);
        MediaEntity[] entities2 = relationship.getEntities();
        if (entities2 == null) {
            mediaEntityArr = null;
        } else {
            if (iMin < 0) {
                throw new IllegalArgumentException(C1358q.d(iMin, "Requested element count ", " is less than zero.").toString());
            }
            if (iMin == 0) {
                collectionL = p042bi.x.f36258a;
            } else if (iMin >= entities2.length) {
                collectionL = p042bi.n.m0(entities2);
            } else if (iMin == 1) {
                collectionL = Bd.c.l(entities2[0]);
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
                collectionL = arrayList;
            }
            mediaEntityArr = (MediaEntity[]) collectionL.toArray(new MediaEntity[0]);
        }
        return new Relationship((String) null, (String) null, (String) null, (String) null, (String) null, mediaEntityArr, (Map) null, (MediaApiPage) null, (Meta) null, (Attributes) null, 991, (C5263g) null);
    }

    private final int getMaxConcertDisplayCount() {
        if (this.ctx.getResources().getBoolean(R.bool.is_tablet)) {
            return this.ctx.getResources().getInteger(R.integer.profile_top_songs_column_count) * 4;
        }
        return 5;
    }

    private final Map<String, Object> getParentLocationMetrics(String relationshipTitle, int position) {
        return p042bi.H.s(new Pair("locationPosition", Integer.valueOf(position)), new Pair("name", relationshipTitle), new Pair("locationType", "shelf"));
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

    private final Z6.f getTopSongsDataSource() {
        Map<String, Relationship> views;
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity currentData = getCurrentData();
        Artist artist = currentData instanceof Artist ? (Artist) currentData : null;
        if (artist == null || (views = artist.getViews()) == null || (relationship = views.get(TOP_SONGS)) == null || (entities = relationship.getEntities()) == null) {
            return null;
        }
        return new p318p7.a(entities, null, null);
    }

    private final String getVideoDuration(Long durationInMilliseconds) {
        if (durationInMilliseconds == null) {
            return null;
        }
        long jLongValue = durationInMilliseconds.longValue();
        return Bj.a.d((int) (jLongValue / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)), new StringBuilder());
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
    
        if (Gj.A.Q(r3) == false) goto L73;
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
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean isChevronVisible(java.lang.String r4, com.apple.android.music.mediaapi.models.internals.Relationship r5) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.profiles.BaseProfileEpoxyController.isChevronVisible(java.lang.String, com.apple.android.music.mediaapi.models.internals.Relationship):boolean");
    }

    private final boolean isItemInEditSession(MediaEntity item) {
        J9.a aVar;
        return p042bi.v.T(this.selectedItemIds, item.getId()) || ((aVar = this.editSession) != null && aVar.f(item));
    }

    private final void onConcertHeaderClicked(View view, String roomUrl) {
        M9.p.p(Hj.d.b(view), R.id.artist_concert_path_room, F9.g.d(PathRoomFragment.INTENT_KEY_PATH, roomUrl), null, null, 12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3492t0 profilePageViewController_delegate$lambda$0(BaseProfileEpoxyController baseProfileEpoxyController) {
        Objects.toString(baseProfileEpoxyController.editSession);
        C3492t0 viewController = baseProfileEpoxyController.getViewController(baseProfileEpoxyController.ctx);
        J9.a aVar = baseProfileEpoxyController.editSession;
        if (aVar != null) {
            viewController.f41695b = aVar;
        } else {
            viewController.getClass();
        }
        viewController.f41705y = baseProfileEpoxyController.numOfFragmentsToPop;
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
                return BaseProfileEpoxyController.setOnClickListeners$lambda$49(this.f47837a, relationshipTitle, shelfIndex, entity, position, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnClickListeners$lambda$48(BaseProfileEpoxyController baseProfileEpoxyController, String str, int i10, String str2, MediaEntity mediaEntity, int i11, View view) {
        baseProfileEpoxyController.getProfilePageViewController().f41698e = baseProfileEpoxyController.getParentLocationMetrics(str, i10);
        if (!kotlin.jvm.internal.l.c(str2, TOP_SONGS)) {
            baseProfileEpoxyController.getProfilePageViewController().f41699f = baseProfileEpoxyController.getActionDetails(str);
            Bundle bundle = new Bundle();
            bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, baseProfileEpoxyController.recommendationId);
            C3492t0 profilePageViewController = baseProfileEpoxyController.getProfilePageViewController();
            kotlin.jvm.internal.l.d(view);
            profilePageViewController.j(mediaEntity, view, i11, bundle);
            return;
        }
        Z6.f topSongsDataSource = baseProfileEpoxyController.getTopSongsDataSource();
        if (topSongsDataSource != null) {
            ArrayList arrayListL = baseProfileEpoxyController.getProfilePageViewController().L(i11, topSongsDataSource.getItemAtIndex(i11));
            if (baseProfileEpoxyController.isAddMusicMode) {
                return;
            }
            if (str == null || str.length() == 0) {
                CollectionItemView itemAtIndex = topSongsDataSource.getItemAtIndex(i11);
                kotlin.jvm.internal.l.f(itemAtIndex, "getItemAtIndex(...)");
                L0.v(topSongsDataSource, itemAtIndex, baseProfileEpoxyController.ctx, baseProfileEpoxyController.recommendationId, arrayListL, new android.util.Pair[0]);
            } else {
                CollectionItemView itemAtIndex2 = topSongsDataSource.getItemAtIndex(i11);
                kotlin.jvm.internal.l.f(itemAtIndex2, "getItemAtIndex(...)");
                L0.v(topSongsDataSource, itemAtIndex2, baseProfileEpoxyController.ctx, baseProfileEpoxyController.recommendationId, arrayListL, new android.util.Pair("sectionName", str));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setOnClickListeners$lambda$49(BaseProfileEpoxyController baseProfileEpoxyController, String str, int i10, MediaEntity mediaEntity, int i11, View view) {
        baseProfileEpoxyController.getProfilePageViewController().f41698e = baseProfileEpoxyController.getParentLocationMetrics(str, i10);
        Bundle bundle = new Bundle();
        bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, baseProfileEpoxyController.recommendationId);
        if (baseProfileEpoxyController.isAddMusicMode) {
            return false;
        }
        C3492t0 profilePageViewController = baseProfileEpoxyController.getProfilePageViewController();
        kotlin.jvm.internal.l.d(view);
        return profilePageViewController.q(mediaEntity, view, i11, bundle);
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
            N8.c.b bVar = new N8.c.b();
            bVar.f13233a = ABOUT_SECTION_IMPRESSION_METRIC_ID;
            bVar.f13234b = "shelf";
            N8.c.C0128c c0128c = N8.c.Companion;
            int contentType = getCurrentData().getContentType();
            c0128c.getClass();
            bVar.f13235c = N8.c.C0128c.a(contentType);
            bVar.f13241i = getCurrentData().getKind();
            bVar.b(System.currentTimeMillis());
            bVar.f13240h = getCurrentData().getTitle();
            bVar.f13244m = false;
            bVar.l = false;
            N8.d dVar = this.impressionLogger;
            if (dVar != null) {
                dVar.h(bVar.a(), null);
            }
        }
    }

    public final void configureHeaderImpressions(String key, Relationship relationship, int shelfIndex, String titleToOverride) {
        kotlin.jvm.internal.l.g(key, "key");
        kotlin.jvm.internal.l.g(relationship, "relationship");
        N8.c.b bVar = new N8.c.b();
        bVar.f13233a = key;
        bVar.f13234b = "shelf";
        bVar.f13236d = shelfIndex;
        bVar.b(System.currentTimeMillis());
        if (titleToOverride == null || Gj.A.Q(titleToOverride)) {
            titleToOverride = relationship.getTitle();
        }
        bVar.f13240h = titleToOverride;
        bVar.f13244m = false;
        bVar.l = false;
        N8.d dVar = this.impressionLogger;
        if (dVar != null) {
            dVar.h(bVar.a(), null);
        }
    }

    public final b getControllerCallbacks() {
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
        kotlin.jvm.internal.l.m("currentData");
        throw null;
    }

    public final J9.a getEditSession() {
        return this.editSession;
    }

    public final int getFirstConcertShelfEpoxyIndex() {
        return this.firstConcertShelfEpoxyIndex;
    }

    public final N8.d getImpressionLogger() {
        return this.impressionLogger;
    }

    public final int getNumOfFragmentsToPop() {
        return this.numOfFragmentsToPop;
    }

    public final C3492t0 getProfilePageViewController() {
        return (C3492t0) this.profilePageViewController.getValue();
    }

    public final String getRecommendationId() {
        return this.recommendationId;
    }

    public final Set<String> getSelectedItemIds() {
        return this.selectedItemIds;
    }

    public C3492t0 getViewController(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        return new C3492t0(this.ctx, null);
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

    @Override // com.apple.android.music.profiles.X
    public void onAddToCurrentlyVisibleIds(String id2) {
        N8.d dVar = this.impressionLogger;
        if (dVar != null) {
            dVar.b(id2);
        }
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        N8.d dVar = this.impressionLogger;
        if (dVar != null) {
            dVar.a(recyclerView);
        }
        com.airbnb.epoxy.M m10 = new com.airbnb.epoxy.M();
        m10.f37431k = 50;
        m10.a(recyclerView);
    }

    @Override // com.apple.android.music.profiles.X
    public void onConfigureHeaderImpressions(String key, Relationship relationship, int shelfIndex, String titleToOverride) {
        kotlin.jvm.internal.l.g(key, "key");
        kotlin.jvm.internal.l.g(relationship, "relationship");
        configureHeaderImpressions(key, relationship, shelfIndex, titleToOverride);
    }

    @Override // com.apple.android.music.profiles.X
    public void onConfigureImpressions(String relationshipKey, MediaEntity entity) {
        kotlin.jvm.internal.l.g(relationshipKey, "relationshipKey");
        kotlin.jvm.internal.l.g(entity, "entity");
        configureImpressions(relationshipKey, entity);
    }

    @Override // com.airbnb.epoxy.r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        N8.d dVar = this.impressionLogger;
        if (dVar != null) {
            dVar.m(recyclerView);
        }
    }

    @Override // com.apple.android.music.profiles.X
    public void onLogItemDurationOnScreen(MediaEntity entity) {
        kotlin.jvm.internal.l.g(entity, "entity");
        N8.d dVar = this.impressionLogger;
        if (dVar != null) {
            dVar.i(entity, null);
        }
    }

    @Override // com.apple.android.music.profiles.X
    public void onLogItemDurationOnScreenById(String id2) {
        N8.d dVar = this.impressionLogger;
        if (dVar != null) {
            dVar.j(id2);
        }
    }

    public final void onOptionSelectedToolbar(int id2, MediaEntity data) {
        if (data == null || id2 != R.id.action_overflow) {
            return;
        }
        getProfilePageViewController().q(data, new View(this.ctx), 0, null);
    }

    @Override // com.apple.android.music.profiles.X
    public void onRemoveFromCurrentlyVisibleIds(String id2) {
        N8.d dVar = this.impressionLogger;
        if (dVar != null) {
            dVar.l(id2);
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
        To view partially-correct add '--show-bad-code' argument
    */
    public final void populateViews(java.lang.String r26, com.apple.android.music.mediaapi.models.internals.Relationship r27, int r28) {
        /*
            Method dump skipped, instruction units count: 1556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.profiles.BaseProfileEpoxyController.populateViews(java.lang.String, com.apple.android.music.mediaapi.models.internals.Relationship, int):void");
    }

    public final void setAddMusicMode(boolean z10) {
        this.isAddMusicMode = z10;
        this.standardSwooshItemCountOnScreen = this.ctx.getResources().getInteger(z10 ? R.integer.playlist_flow_column_count : R.integer.grid_b_column_count);
    }

    public final void setCurrentData(MediaEntity mediaEntity) {
        kotlin.jvm.internal.l.g(mediaEntity, "<set-?>");
        this.currentData = mediaEntity;
    }

    public final void setEditSession(J9.a aVar) {
        this.editSession = aVar;
    }

    public final void setFirstConcertShelfEpoxyIndex(int i10) {
        this.firstConcertShelfEpoxyIndex = i10;
    }

    public final void setImpressionLogger(N8.d metricImpressionLogger) {
        this.impressionLogger = metricImpressionLogger;
    }

    public final void setNumOfFragmentsToPop(int i10) {
        this.numOfFragmentsToPop = i10;
    }

    public final void setRecommendationId(String str) {
        this.recommendationId = str;
    }

    public final void setSelectedItemIds(Set<String> set) {
        kotlin.jvm.internal.l.g(set, "<set-?>");
        this.selectedItemIds = set;
    }

    public BaseProfileEpoxyController(Context ctx, J9.a aVar, int i10, b bVar) {
        kotlin.jvm.internal.l.g(ctx, "ctx");
        this.ctx = ctx;
        this.editSession = aVar;
        this.numOfFragmentsToPop = i10;
        this.controllerCallbacks = bVar;
        int integer = ctx.getResources().getInteger(R.integer.number_of_column_wide_about_section);
        this.numberOfColumnWideForAboutSection = integer;
        int integer2 = ctx.getResources().getInteger(R.integer.grid_b_column_count);
        this.standardSwooshItemCountOnScreen = integer2;
        this.widthRatio = integer / integer2;
        DateFormat dateInstance = DateFormat.getDateInstance(1, ctx.getResources().getConfiguration().getLocales().get(0));
        kotlin.jvm.internal.l.f(dateInstance, "getDateInstance(...)");
        this.RELEASE_YEAR_FORMAT = dateInstance;
        this.profilePageViewController = p020ai.l.b(new Ba.P(this, 5));
        this.selectedItemIds = new LinkedHashSet();
        this.itemSpacing = ctx.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_item_spacing_gutter);
        this.peek = ctx.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_peek);
    }

    public void buildModels(MediaEntity data, boolean isAddMusicMode, Set<String> selectedItemIds) {
        kotlin.jvm.internal.l.g(data, "data");
        kotlin.jvm.internal.l.g(selectedItemIds, "selectedItemIds");
        setCurrentData(data);
        setAddMusicMode(isAddMusicMode);
        this.selectedItemIds = selectedItemIds;
    }

    public void addAboutSection() {
    }

    public void onTitleScrolled(int targetViewId, float percentage) {
    }
}
