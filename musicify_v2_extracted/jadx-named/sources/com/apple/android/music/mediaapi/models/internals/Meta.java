package com.apple.android.music.mediaapi.models.internals;

import ck.C10375a;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18523L;
import fk.C18545e;
import fk.C18551h;
import fk.C18554i0;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\bg\b\u0007\u0018\u0000 \u009d\u00012\u00020\u0001:\u0006\u009e\u0001\u009f\u0001\u009d\u0001Bá\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0012\b\u0002\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u0011\u0012\u0012\b\u0002\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0011\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010!¢\u0006\u0004\b.\u0010/BÃ\u0002\b\u0010\u0012\u0006\u00100\u001a\u00020!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\u0010#\u001a\u0004\u0018\u00010\u001f\u0012\b\u0010%\u001a\u0004\u0018\u00010$\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0011\u0012\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u0011\u0012\u0010\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0011\u0012\b\u0010,\u001a\u0004\u0018\u00010+\u0012\b\u0010-\u001a\u0004\u0018\u00010!\u0012\b\u00102\u001a\u0004\u0018\u000101¢\u0006\u0004\b.\u00103J'\u0010<\u001a\u0002092\u0006\u00104\u001a\u00020\u00002\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207H\u0001¢\u0006\u0004\b:\u0010;R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010=\u001a\u0004\b>\u0010?R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010@\u001a\u0004\bA\u0010BR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010C\u001a\u0004\bD\u0010ER\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010F\u001a\u0004\bG\u0010HR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010N\u001a\u0004\bO\u0010PR*\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR,\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010=\u001a\u0004\b[\u0010?\"\u0004\b\\\u0010]R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010=\u001a\u0004\b^\u0010?\"\u0004\b_\u0010]R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010=\u001a\u0004\bo\u0010?\"\u0004\bp\u0010]R6\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001e\u0010q\u0012\u0004\bv\u0010w\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR$\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R&\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\"\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R%\u0010#\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b#\u0010x\u001a\u0004\b#\u0010z\"\u0005\b\u0082\u0001\u0010|R)\u0010%\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b%\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R&\u0010&\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b&\u0010=\u001a\u0005\b\u0088\u0001\u0010?\"\u0005\b\u0089\u0001\u0010]R/\u0010'\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b'\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R/\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b)\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R.\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b*\u0010V\u001a\u0005\b\u0094\u0001\u0010X\"\u0005\b\u0095\u0001\u0010ZR)\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b,\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R'\u0010-\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b-\u0010}\u001a\u0005\b\u009b\u0001\u0010\u007f\"\u0006\b\u009c\u0001\u0010\u0081\u0001¨\u0006 \u0001"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Meta;", "Ljava/io/Serializable;", "", "editorialCard", "Lcom/apple/android/music/mediaapi/models/internals/Reason;", "reason", "Lcom/apple/android/music/mediaapi/models/internals/Subtitle;", "subtitle", "Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "metrics", "Lcom/apple/android/music/mediaapi/models/internals/Views;", "views", "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;", "inflectionPoints", "", "Lcom/apple/android/music/mediaapi/models/internals/Snippet;", "snippets", "", "formerIds", "redeliveryId", "account", "Lcom/apple/android/music/mediaapi/models/internals/Contributors;", "contributors", "Lcom/apple/android/music/mediaapi/models/internals/Results;", "results", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "container", "role", "", "Lcom/apple/android/music/mediaapi/models/internals/Association;", "associations", "", "hasPendingCollaborators", "", "latestYear", "isEndOfYear", "Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;", "highlightReel", "title", "months", "Lcom/apple/android/music/mediaapi/models/internals/Comparison;", "comparisonOrder", "catalogIds", "Lcom/apple/android/music/mediaapi/models/internals/Containers;", "containers", "count", "<init>", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Subtitle;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lcom/apple/android/music/mediaapi/models/internals/Views;Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Contributors;Lcom/apple/android/music/mediaapi/models/internals/Results;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;Ljava/lang/String;[Ljava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/internals/Comparison;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Containers;Ljava/lang/Integer;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Subtitle;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lcom/apple/android/music/mediaapi/models/internals/Views;Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Contributors;Lcom/apple/android/music/mediaapi/models/internals/Results;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;Ljava/lang/String;[Ljava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/internals/Comparison;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Containers;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/Meta;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getEditorialCard", "()Ljava/lang/String;", "Lcom/apple/android/music/mediaapi/models/internals/Reason;", "getReason", "()Lcom/apple/android/music/mediaapi/models/internals/Reason;", "Lcom/apple/android/music/mediaapi/models/internals/Subtitle;", "getSubtitle", "()Lcom/apple/android/music/mediaapi/models/internals/Subtitle;", "Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "getMetrics", "()Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "Lcom/apple/android/music/mediaapi/models/internals/Views;", "getViews", "()Lcom/apple/android/music/mediaapi/models/internals/Views;", "setViews", "(Lcom/apple/android/music/mediaapi/models/internals/Views;)V", "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;", "getInflectionPoints", "()Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;", "Ljava/util/List;", "getSnippets", "()Ljava/util/List;", "setSnippets", "(Ljava/util/List;)V", "[Ljava/lang/String;", "getFormerIds", "()[Ljava/lang/String;", "setFormerIds", "([Ljava/lang/String;)V", "getRedeliveryId", "setRedeliveryId", "(Ljava/lang/String;)V", "getAccount", "setAccount", "Lcom/apple/android/music/mediaapi/models/internals/Contributors;", "getContributors", "()Lcom/apple/android/music/mediaapi/models/internals/Contributors;", "setContributors", "(Lcom/apple/android/music/mediaapi/models/internals/Contributors;)V", "Lcom/apple/android/music/mediaapi/models/internals/Results;", "getResults", "()Lcom/apple/android/music/mediaapi/models/internals/Results;", "setResults", "(Lcom/apple/android/music/mediaapi/models/internals/Results;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getContainer", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setContainer", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "getRole", "setRole", "Ljava/util/Map;", "getAssociations", "()Ljava/util/Map;", "setAssociations", "(Ljava/util/Map;)V", "getAssociations$annotations", "()V", "Ljava/lang/Boolean;", "getHasPendingCollaborators", "()Ljava/lang/Boolean;", "setHasPendingCollaborators", "(Ljava/lang/Boolean;)V", "Ljava/lang/Integer;", "getLatestYear", "()Ljava/lang/Integer;", "setLatestYear", "(Ljava/lang/Integer;)V", "setEndOfYear", "Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;", "getHighlightReel", "()Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;", "setHighlightReel", "(Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;)V", "getTitle", "setTitle", "[Ljava/lang/Integer;", "getMonths", "()[Ljava/lang/Integer;", "setMonths", "([Ljava/lang/Integer;)V", "[Lcom/apple/android/music/mediaapi/models/internals/Comparison;", "getComparisonOrder", "()[Lcom/apple/android/music/mediaapi/models/internals/Comparison;", "setComparisonOrder", "([Lcom/apple/android/music/mediaapi/models/internals/Comparison;)V", "getCatalogIds", "setCatalogIds", "Lcom/apple/android/music/mediaapi/models/internals/Containers;", "getContainers", "()Lcom/apple/android/music/mediaapi/models/internals/Containers;", "setContainers", "(Lcom/apple/android/music/mediaapi/models/internals/Containers;)V", "getCount", "setCount", "Companion", "Account", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class Meta implements Serializable {
    private static final InterfaceC10091c<Object>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String account;
    private Map<String, Association> associations;
    private String[] catalogIds;
    private Comparison[] comparisonOrder;
    private MediaEntity container;
    private Containers containers;
    private Contributors contributors;
    private Integer count;
    private final String editorialCard;
    private String[] formerIds;
    private Boolean hasPendingCollaborators;
    private HighlightReel highlightReel;
    private final InflectionPoints inflectionPoints;
    private Boolean isEndOfYear;
    private Integer latestYear;
    private final Metrics metrics;
    private Integer[] months;
    private final Reason reason;
    private String redeliveryId;
    private Results results;
    private String role;
    private List<Snippet> snippets;
    private final Subtitle subtitle;
    private String title;
    private Views views;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Meta$Account;", "", "<init>", "()V", "ONBOARDING_REQUIRED", "", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Account {
        public static final Account INSTANCE = new Account();
        public static final String ONBOARDING_REQUIRED = "OnboardingRequired";

        private Account() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Meta$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<Meta> serializer() {
            return Meta$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    static {
        C18545e c18545e = new C18545e(Snippet$$serializer.INSTANCE);
        C19966H c19966h = C19965G.f64588a;
        InterfaceC23815d interfaceC23815dMo26494b = c19966h.mo26494b(String.class);
        C18566o0 c18566o0 = C18566o0.f59891a;
        $childSerializers = new InterfaceC10091c[]{null, null, null, null, null, null, c18545e, new C18554i0(interfaceC23815dMo26494b, C10375a.m14870b(c18566o0)), null, null, null, null, MediaEntity.INSTANCE.serializer(), null, new C18523L(c18566o0, Association$$serializer.INSTANCE), null, null, null, null, null, new C18554i0(c19966h.mo26494b(Integer.class), C18521J.f59822a), new C18554i0(c19966h.mo26494b(Comparison.class), Comparison$$serializer.INSTANCE), new C18554i0(c19966h.mo26494b(String.class), C10375a.m14870b(c18566o0)), null, null};
    }

    public Meta() {
        this((String) null, (Reason) null, (Subtitle) null, (Metrics) null, (Views) null, (InflectionPoints) null, (List) null, (String[]) null, (String) null, (String) null, (Contributors) null, (Results) null, (MediaEntity) null, (String) null, (Map) null, (Boolean) null, (Integer) null, (Boolean) null, (HighlightReel) null, (String) null, (Integer[]) null, (Comparison[]) null, (String[]) null, (Containers) null, (Integer) null, 33554431, (C19976g) null);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(Meta self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.editorialCard != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.editorialCard);
        }
        if (output.mo24452u0(serialDesc) || self.reason != null) {
            output.mo3434Z(serialDesc, 1, Reason$$serializer.INSTANCE, self.reason);
        }
        if (output.mo24452u0(serialDesc) || self.subtitle != null) {
            output.mo3434Z(serialDesc, 2, Subtitle$$serializer.INSTANCE, self.subtitle);
        }
        if (output.mo24452u0(serialDesc) || self.metrics != null) {
            output.mo3434Z(serialDesc, 3, Metrics$$serializer.INSTANCE, self.metrics);
        }
        if (output.mo24452u0(serialDesc) || self.views != null) {
            output.mo3434Z(serialDesc, 4, Views$$serializer.INSTANCE, self.views);
        }
        if (output.mo24452u0(serialDesc) || self.inflectionPoints != null) {
            output.mo3434Z(serialDesc, 5, InflectionPoints$$serializer.INSTANCE, self.inflectionPoints);
        }
        if (output.mo24452u0(serialDesc) || self.snippets != null) {
            output.mo3434Z(serialDesc, 6, interfaceC10091cArr[6], self.snippets);
        }
        if (output.mo24452u0(serialDesc) || self.formerIds != null) {
            output.mo3434Z(serialDesc, 7, interfaceC10091cArr[7], self.formerIds);
        }
        if (output.mo24452u0(serialDesc) || self.redeliveryId != null) {
            output.mo3434Z(serialDesc, 8, C18566o0.f59891a, self.redeliveryId);
        }
        if (output.mo24452u0(serialDesc) || self.account != null) {
            output.mo3434Z(serialDesc, 9, C18566o0.f59891a, self.account);
        }
        if (output.mo24452u0(serialDesc) || self.contributors != null) {
            output.mo3434Z(serialDesc, 10, Contributors$$serializer.INSTANCE, self.contributors);
        }
        if (output.mo24452u0(serialDesc) || self.results != null) {
            output.mo3434Z(serialDesc, 11, Results$$serializer.INSTANCE, self.results);
        }
        if (output.mo24452u0(serialDesc) || self.container != null) {
            output.mo3434Z(serialDesc, 12, interfaceC10091cArr[12], self.container);
        }
        if (output.mo24452u0(serialDesc) || self.role != null) {
            output.mo3434Z(serialDesc, 13, C18566o0.f59891a, self.role);
        }
        if (output.mo24452u0(serialDesc) || self.associations != null) {
            output.mo3434Z(serialDesc, 14, interfaceC10091cArr[14], self.associations);
        }
        if (output.mo24452u0(serialDesc) || self.hasPendingCollaborators != null) {
            output.mo3434Z(serialDesc, 15, C18551h.f59868a, self.hasPendingCollaborators);
        }
        if (output.mo24452u0(serialDesc) || self.latestYear != null) {
            output.mo3434Z(serialDesc, 16, C18521J.f59822a, self.latestYear);
        }
        if (output.mo24452u0(serialDesc) || self.isEndOfYear != null) {
            output.mo3434Z(serialDesc, 17, C18551h.f59868a, self.isEndOfYear);
        }
        if (output.mo24452u0(serialDesc) || self.highlightReel != null) {
            output.mo3434Z(serialDesc, 18, HighlightReel$$serializer.INSTANCE, self.highlightReel);
        }
        if (output.mo24452u0(serialDesc) || self.title != null) {
            output.mo3434Z(serialDesc, 19, C18566o0.f59891a, self.title);
        }
        if (output.mo24452u0(serialDesc) || self.months != null) {
            output.mo3434Z(serialDesc, 20, interfaceC10091cArr[20], self.months);
        }
        if (output.mo24452u0(serialDesc) || self.comparisonOrder != null) {
            output.mo3434Z(serialDesc, 21, interfaceC10091cArr[21], self.comparisonOrder);
        }
        if (output.mo24452u0(serialDesc) || self.catalogIds != null) {
            output.mo3434Z(serialDesc, 22, interfaceC10091cArr[22], self.catalogIds);
        }
        if (output.mo24452u0(serialDesc) || self.containers != null) {
            output.mo3434Z(serialDesc, 23, Containers$$serializer.INSTANCE, self.containers);
        }
        if (!output.mo24452u0(serialDesc) && self.count == null) {
            return;
        }
        output.mo3434Z(serialDesc, 24, C18521J.f59822a, self.count);
    }

    public final String getAccount() {
        return this.account;
    }

    public final Map<String, Association> getAssociations() {
        return this.associations;
    }

    public final String[] getCatalogIds() {
        return this.catalogIds;
    }

    public final Comparison[] getComparisonOrder() {
        return this.comparisonOrder;
    }

    public final MediaEntity getContainer() {
        return this.container;
    }

    public final Containers getContainers() {
        return this.containers;
    }

    public final Contributors getContributors() {
        return this.contributors;
    }

    public final Integer getCount() {
        return this.count;
    }

    public final String getEditorialCard() {
        return this.editorialCard;
    }

    public final String[] getFormerIds() {
        return this.formerIds;
    }

    public final Boolean getHasPendingCollaborators() {
        return this.hasPendingCollaborators;
    }

    public final HighlightReel getHighlightReel() {
        return this.highlightReel;
    }

    public final InflectionPoints getInflectionPoints() {
        return this.inflectionPoints;
    }

    public final Integer getLatestYear() {
        return this.latestYear;
    }

    public final Metrics getMetrics() {
        return this.metrics;
    }

    public final Integer[] getMonths() {
        return this.months;
    }

    public final Reason getReason() {
        return this.reason;
    }

    public final String getRedeliveryId() {
        return this.redeliveryId;
    }

    public final Results getResults() {
        return this.results;
    }

    public final String getRole() {
        return this.role;
    }

    public final List<Snippet> getSnippets() {
        return this.snippets;
    }

    public final Subtitle getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Views getViews() {
        return this.views;
    }

    /* JADX INFO: renamed from: isEndOfYear, reason: from getter */
    public final Boolean getIsEndOfYear() {
        return this.isEndOfYear;
    }

    public final void setAccount(String str) {
        this.account = str;
    }

    public final void setAssociations(Map<String, Association> map) {
        this.associations = map;
    }

    public final void setCatalogIds(String[] strArr) {
        this.catalogIds = strArr;
    }

    public final void setComparisonOrder(Comparison[] comparisonArr) {
        this.comparisonOrder = comparisonArr;
    }

    public final void setContainer(MediaEntity mediaEntity) {
        this.container = mediaEntity;
    }

    public final void setContainers(Containers containers) {
        this.containers = containers;
    }

    public final void setContributors(Contributors contributors) {
        this.contributors = contributors;
    }

    public final void setCount(Integer num) {
        this.count = num;
    }

    public final void setEndOfYear(Boolean bool) {
        this.isEndOfYear = bool;
    }

    public final void setFormerIds(String[] strArr) {
        this.formerIds = strArr;
    }

    public final void setHasPendingCollaborators(Boolean bool) {
        this.hasPendingCollaborators = bool;
    }

    public final void setHighlightReel(HighlightReel highlightReel) {
        this.highlightReel = highlightReel;
    }

    public final void setLatestYear(Integer num) {
        this.latestYear = num;
    }

    public final void setMonths(Integer[] numArr) {
        this.months = numArr;
    }

    public final void setRedeliveryId(String str) {
        this.redeliveryId = str;
    }

    public final void setResults(Results results) {
        this.results = results;
    }

    public final void setRole(String str) {
        this.role = str;
    }

    public final void setSnippets(List<Snippet> list) {
        this.snippets = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setViews(Views views) {
        this.views = views;
    }

    public /* synthetic */ Meta(int i10, String str, Reason reason, Subtitle subtitle, Metrics metrics, Views views, InflectionPoints inflectionPoints, List list, String[] strArr, String str2, String str3, Contributors contributors, Results results, MediaEntity mediaEntity, String str4, Map map, Boolean bool, Integer num, Boolean bool2, HighlightReel highlightReel, String str5, Integer[] numArr, Comparison[] comparisonArr, String[] strArr2, Containers containers, Integer num2, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.editorialCard = null;
        } else {
            this.editorialCard = str;
        }
        if ((i10 & 2) == 0) {
            this.reason = null;
        } else {
            this.reason = reason;
        }
        if ((i10 & 4) == 0) {
            this.subtitle = null;
        } else {
            this.subtitle = subtitle;
        }
        if ((i10 & 8) == 0) {
            this.metrics = null;
        } else {
            this.metrics = metrics;
        }
        if ((i10 & 16) == 0) {
            this.views = null;
        } else {
            this.views = views;
        }
        if ((i10 & 32) == 0) {
            this.inflectionPoints = null;
        } else {
            this.inflectionPoints = inflectionPoints;
        }
        if ((i10 & 64) == 0) {
            this.snippets = null;
        } else {
            this.snippets = list;
        }
        if ((i10 & 128) == 0) {
            this.formerIds = null;
        } else {
            this.formerIds = strArr;
        }
        if ((i10 & 256) == 0) {
            this.redeliveryId = null;
        } else {
            this.redeliveryId = str2;
        }
        if ((i10 & 512) == 0) {
            this.account = null;
        } else {
            this.account = str3;
        }
        if ((i10 & 1024) == 0) {
            this.contributors = null;
        } else {
            this.contributors = contributors;
        }
        if ((i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0) {
            this.results = null;
        } else {
            this.results = results;
        }
        if ((i10 & 4096) == 0) {
            this.container = null;
        } else {
            this.container = mediaEntity;
        }
        if ((i10 & C16311C.ROLE_FLAG_EASY_TO_READ) == 0) {
            this.role = null;
        } else {
            this.role = str4;
        }
        if ((i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
            this.associations = null;
        } else {
            this.associations = map;
        }
        if ((32768 & i10) == 0) {
            this.hasPendingCollaborators = null;
        } else {
            this.hasPendingCollaborators = bool;
        }
        if ((65536 & i10) == 0) {
            this.latestYear = null;
        } else {
            this.latestYear = num;
        }
        if ((131072 & i10) == 0) {
            this.isEndOfYear = null;
        } else {
            this.isEndOfYear = bool2;
        }
        if ((262144 & i10) == 0) {
            this.highlightReel = null;
        } else {
            this.highlightReel = highlightReel;
        }
        if ((524288 & i10) == 0) {
            this.title = null;
        } else {
            this.title = str5;
        }
        if ((1048576 & i10) == 0) {
            this.months = null;
        } else {
            this.months = numArr;
        }
        if ((2097152 & i10) == 0) {
            this.comparisonOrder = null;
        } else {
            this.comparisonOrder = comparisonArr;
        }
        if ((4194304 & i10) == 0) {
            this.catalogIds = null;
        } else {
            this.catalogIds = strArr2;
        }
        if ((8388608 & i10) == 0) {
            this.containers = null;
        } else {
            this.containers = containers;
        }
        if ((i10 & 16777216) == 0) {
            this.count = null;
        } else {
            this.count = num2;
        }
    }

    public Meta(String str, Reason reason, Subtitle subtitle, Metrics metrics, Views views, InflectionPoints inflectionPoints, List<Snippet> list, String[] strArr, String str2, String str3, Contributors contributors, Results results, MediaEntity mediaEntity, String str4, Map<String, Association> map, Boolean bool, Integer num, Boolean bool2, HighlightReel highlightReel, String str5, Integer[] numArr, Comparison[] comparisonArr, String[] strArr2, Containers containers, Integer num2) {
        this.editorialCard = str;
        this.reason = reason;
        this.subtitle = subtitle;
        this.metrics = metrics;
        this.views = views;
        this.inflectionPoints = inflectionPoints;
        this.snippets = list;
        this.formerIds = strArr;
        this.redeliveryId = str2;
        this.account = str3;
        this.contributors = contributors;
        this.results = results;
        this.container = mediaEntity;
        this.role = str4;
        this.associations = map;
        this.hasPendingCollaborators = bool;
        this.latestYear = num;
        this.isEndOfYear = bool2;
        this.highlightReel = highlightReel;
        this.title = str5;
        this.months = numArr;
        this.comparisonOrder = comparisonArr;
        this.catalogIds = strArr2;
        this.containers = containers;
        this.count = num2;
    }

    public static /* synthetic */ void getAssociations$annotations() {
    }

    public /* synthetic */ Meta(String str, Reason reason, Subtitle subtitle, Metrics metrics, Views views, InflectionPoints inflectionPoints, List list, String[] strArr, String str2, String str3, Contributors contributors, Results results, MediaEntity mediaEntity, String str4, Map map, Boolean bool, Integer num, Boolean bool2, HighlightReel highlightReel, String str5, Integer[] numArr, Comparison[] comparisonArr, String[] strArr2, Containers containers, Integer num2, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : reason, (i10 & 4) != 0 ? null : subtitle, (i10 & 8) != 0 ? null : metrics, (i10 & 16) != 0 ? null : views, (i10 & 32) != 0 ? null : inflectionPoints, (i10 & 64) != 0 ? null : list, (i10 & 128) != 0 ? null : strArr, (i10 & 256) != 0 ? null : str2, (i10 & 512) != 0 ? null : str3, (i10 & 1024) != 0 ? null : contributors, (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? null : results, (i10 & 4096) != 0 ? null : mediaEntity, (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? null : str4, (i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? null : map, (i10 & 32768) != 0 ? null : bool, (i10 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : num, (i10 & 131072) != 0 ? null : bool2, (i10 & 262144) != 0 ? null : highlightReel, (i10 & 524288) != 0 ? null : str5, (i10 & 1048576) != 0 ? null : numArr, (i10 & 2097152) != 0 ? null : comparisonArr, (i10 & 4194304) != 0 ? null : strArr2, (i10 & 8388608) != 0 ? null : containers, (i10 & 16777216) != 0 ? null : num2);
    }
}
